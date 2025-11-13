package com.example.edgeviewer

import android.Manifest
import android.content.pm.PackageManager
import android.opengl.GLSurfaceView
import android.os.Bundle
import android.view.TextureView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.edgeviewer.camera.CameraController
import com.example.edgeviewer.gl.GLRenderer
import com.example.edgeviewer.jni.NativeBridge

class MainActivity : AppCompatActivity() {

    private lateinit var textureView: TextureView
    private lateinit var glSurfaceView: GLSurfaceView
    private lateinit var cameraController: CameraController
    private lateinit var glRenderer: GLRenderer

    private val requestPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            startCamera()
        } else {
            finish()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Load native library
        NativeBridge.load()

        textureView = findViewById(R.id.textureView)
        glSurfaceView = findViewById(R.id.glSurface)

        glSurfaceView.setEGLContextClientVersion(2)
        glRenderer = GLRenderer()
        glSurfaceView.setRenderer(glRenderer)
        glSurfaceView.renderMode = GLSurfaceView.RENDERMODE_WHEN_DIRTY

        cameraController = CameraController(
            context = this,
            textureView = textureView,
            onFrameAvailable = { rgba, width, height ->
                val processed = NativeBridge.processFrame(rgba, width, height, NativeBridge.Mode.CANNY)
                glRenderer.updateFrame(processed, width, height)
                glSurfaceView.requestRender()
            }
        )
    }

    override fun onResume() {
        super.onResume()
        ensureCameraPermission()
    }

    override fun onPause() {
        super.onPause()
        cameraController.stop()
    }

    private fun ensureCameraPermission() {
        val granted = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED
        if (granted) {
            startCamera()
        } else {
            requestPermission.launch(Manifest.permission.CAMERA)
        }
    }

    private fun startCamera() {
        cameraController.start()
    }
}


