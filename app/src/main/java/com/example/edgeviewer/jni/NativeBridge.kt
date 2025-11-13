package com.example.edgeviewer.jni

object NativeBridge {
    enum class Mode(val v: Int) { GRAYSCALE(0), CANNY(1) }

    fun load() {
        try {
            System.loadLibrary("edgeproc")
        } catch (ex: UnsatisfiedLinkError) {
            // In development, allow app to run without native lib
        }
    }

    external fun nativeProcessFrame(inputRgba: ByteArray, width: Int, height: Int, mode: Int): ByteArray

    fun processFrame(inputRgba: ByteArray, width: Int, height: Int, mode: Mode): ByteArray {
        return try {
            nativeProcessFrame(inputRgba, width, height, mode.v)
        } catch (_: UnsatisfiedLinkError) {
            // Pass-through if native lib missing
            inputRgba
        }
    }
}


