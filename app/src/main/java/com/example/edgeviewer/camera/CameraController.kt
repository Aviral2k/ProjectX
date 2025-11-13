package com.example.edgeviewer.camera

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.ImageFormat
import android.graphics.SurfaceTexture
import android.hardware.camera2.*
import android.media.ImageReader
import android.os.Handler
import android.os.HandlerThread
import android.util.Size
import android.view.Surface
import android.view.TextureView
import androidx.core.content.getSystemService
import java.nio.ByteBuffer

/**
 * Minimal Camera2 pipeline:
 * - Uses TextureView to receive preview frames
 * - Converts via ImageReader to RGBA byte array for JNI
 * Note: For clarity, this uses CPU copies; for production, prefer GPU/OES textures.
 */
class CameraController(
    private val context: Context,
    private val textureView: TextureView,
    private val onFrameAvailable: (rgbaBytes: ByteArray, width: Int, height: Int) -> Unit
) {
    private val cameraManager: CameraManager = context.getSystemService()!!
    private var cameraDevice: CameraDevice? = null
    private var captureSession: CameraCaptureSession? = null
    private var backgroundThread: HandlerThread? = null
    private var backgroundHandler: Handler? = null
    private var imageReader: ImageReader? = null
    private var previewSize: Size = Size(1280, 720)

    fun start() {
        startBackgroundThread()
        if (textureView.isAvailable) {
            openCamera()
        } else {
            textureView.surfaceTextureListener = object : TextureView.SurfaceTextureListener {
                override fun onSurfaceTextureAvailable(surface: SurfaceTexture, width: Int, height: Int) {
                    openCamera()
                }
                override fun onSurfaceTextureSizeChanged(surface: SurfaceTexture, width: Int, height: Int) {}
                override fun onSurfaceTextureDestroyed(surface: SurfaceTexture): Boolean = true
                override fun onSurfaceTextureUpdated(surface: SurfaceTexture) {}
            }
        }
    }

    fun stop() {
        captureSession?.close()
        cameraDevice?.close()
        imageReader?.close()
        captureSession = null
        cameraDevice = null
        imageReader = null
        stopBackgroundThread()
    }

    @SuppressLint("MissingPermission")
    private fun openCamera() {
        val cameraId = cameraManager.cameraIdList.firstOrNull { id ->
            val characteristics = cameraManager.getCameraCharacteristics(id)
            val facing = characteristics.get(CameraCharacteristics.LENS_FACING)
            facing == CameraCharacteristics.LENS_FACING_BACK
        } ?: cameraManager.cameraIdList.first()

        val characteristics = cameraManager.getCameraCharacteristics(cameraId)
        val streamMap = characteristics.get(
            CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP
        )
        val outputSizes = streamMap?.getOutputSizes(ImageFormat.YUV_420_888)
        if (!outputSizes.isNullOrEmpty()) {
            previewSize = outputSizes.maxBy { it.width * it.height }
        }

        cameraManager.openCamera(cameraId, object : CameraDevice.StateCallback() {
            override fun onOpened(device: CameraDevice) {
                cameraDevice = device
                createSession()
            }
            override fun onDisconnected(device: CameraDevice) {
                device.close()
                cameraDevice = null
            }
            override fun onError(device: CameraDevice, error: Int) {
                device.close()
                cameraDevice = null
            }
        }, backgroundHandler)
    }

    private fun createSession() {
        val device = cameraDevice ?: return

        val texture = textureView.surfaceTexture!!
        texture.setDefaultBufferSize(previewSize.width, previewSize.height)
        val previewSurface = Surface(texture)

        imageReader = ImageReader.newInstance(previewSize.width, previewSize.height, ImageFormat.YUV_420_888, 2)
        imageReader?.setOnImageAvailableListener({ reader ->
            reader.acquireLatestImage()?.use { image ->
                // Convert YUV_420_888 to RGBA8888
                val rgba = yuv420ToRgba(image.planes[0].buffer, image.planes[1].buffer, image.planes[2].buffer,
                    image.width, image.height, image.planes[1].pixelStride, image.planes[0].rowStride, image.planes[2].rowStride)
                onFrameAvailable(rgba, image.width, image.height)
            }
        }, backgroundHandler)

        device.createCaptureSession(listOf(previewSurface, imageReader!!.surface), object : CameraCaptureSession.StateCallback() {
            override fun onConfigured(session: CameraCaptureSession) {
                captureSession = session
                val request = device.createCaptureRequest(CameraDevice.TEMPLATE_PREVIEW).apply {
                    addTarget(previewSurface)
                    addTarget(imageReader!!.surface)
                    set(CaptureRequest.CONTROL_AF_MODE, CaptureRequest.CONTROL_AF_MODE_CONTINUOUS_PICTURE)
                    set(CaptureRequest.CONTROL_AE_MODE, CaptureRequest.CONTROL_AE_MODE_ON_AUTO_FLASH)
                }
                session.setRepeatingRequest(request.build(), null, backgroundHandler)
            }
            override fun onConfigureFailed(session: CameraCaptureSession) {}
        }, backgroundHandler)
    }

    private fun startBackgroundThread() {
        backgroundThread = HandlerThread("CameraBackground").also { it.start() }
        backgroundHandler = Handler(backgroundThread!!.looper)
    }

    private fun stopBackgroundThread() {
        backgroundThread?.quitSafely()
        try {
            backgroundThread?.join()
        } catch (_: InterruptedException) {}
        backgroundThread = null
        backgroundHandler = null
    }

    private fun yuv420ToRgba(
        yBuffer: ByteBuffer,
        uBuffer: ByteBuffer,
        vBuffer: ByteBuffer,
        width: Int,
        height: Int,
        uvPixelStride: Int,
        yRowStride: Int,
        vRowStride: Int
    ): ByteArray {
        // Simple naive YUV420 to RGBA conversion (NV21-like). For brevity and clarity.
        val out = ByteArray(width * height * 4)
        val yArray = ByteArray(yBuffer.remaining())
        val uArray = ByteArray(uBuffer.remaining())
        val vArray = ByteArray(vBuffer.remaining())
        yBuffer.get(yArray)
        uBuffer.get(uArray)
        vBuffer.get(vArray)

        var o = 0
        for (j in 0 until height) {
            val pY = j * yRowStride
            val uvRow = (j / 2) * vRowStride
            for (i in 0 until width) {
                val y = (yArray[pY + i].toInt() and 0xFF)
                val uvIndex = uvRow + (i / 2) * uvPixelStride
                val u = (uArray.getOrNull(uvIndex)?.toInt() ?: 128) and 0xFF
                val v = (vArray.getOrNull(uvIndex)?.toInt() ?: 128) and 0xFF
                val c = y - 16
                val d = u - 128
                val e = v - 128
                var r = (298 * c + 409 * e + 128) shr 8
                var g = (298 * c - 100 * d - 208 * e + 128) shr 8
                var b = (298 * c + 516 * d + 128) shr 8
                if (r < 0) r = 0 else if (r > 255) r = 255
                if (g < 0) g = 0 else if (g > 255) g = 255
                if (b < 0) b = 0 else if (b > 255) b = 255
                out[o++] = r.toByte()
                out[o++] = g.toByte()
                out[o++] = b.toByte()
                out[o++] = 0xFF.toByte()
            }
        }
        return out
    }
}


