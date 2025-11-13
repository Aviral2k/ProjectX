# Real-Time Edge Detection Viewer (Android + OpenCV C++ + OpenGL ES + Web/TypeScript)

This repository contains a time-boxed implementation scaffold of the assignment:

- Android app that:
  - Captures camera frames (Camera2 + TextureView/SurfaceTexture)
  - Sends frames to native C++ via JNI for OpenCV processing (Canny/Grayscale)
  - Renders processed frames via OpenGL ES 2.0
- Minimal TypeScript web viewer that displays a sample processed frame and basic stats.

The focus is integration and rendering. UI is intentionally minimal and code is structured for clarity.

## Tech Stack
- Android SDK (Kotlin), NDK
- OpenGL ES 2.0
- OpenCV (C++)
- JNI (Java/Kotlin ↔ C++)
- TypeScript (web viewer)

## Project Structure

```
/app                         # Android module (Kotlin)
  /src/main/java/com/example/edgeviewer
    /camera                  # Camera2 capture glue
    /gl                      # OpenGL ES renderer
    /jni                     # Kotlin JNI bridge
/jni                         # C++ OpenCV + JNI implementation and CMake
/web                         # TypeScript web viewer
```

## Android: Build and Run

1) Prerequisites:
- Android Studio Ladybug or newer
- NDK + CMake installed from SDK Manager
- OpenCV Android SDK downloaded (https://opencv.org/releases/) and unzipped

2) Configure OpenCV path:
- Set environment variable `OPENCV_ANDROID_SDK` to the absolute path of the unzipped OpenCV Android SDK, e.g.:
  - macOS/Linux:
    - `export OPENCV_ANDROID_SDK=/absolute/path/to/OpenCV-android-sdk`
  - Windows:
    - Set it in System Environment Variables to something like `C:\OpenCV-android-sdk`

3) Open the project in Android Studio:
- File → Open → choose this project folder
- Let Gradle sync and CMake configure

4) Run on a device:
- Connect a physical Android device (recommended) or use an emulator that supports camera passthrough
- Build/Run the `app` module

Notes:
- If CMake cannot find OpenCV, update `jni/CMakeLists.txt` to point directly to your `OpenCVConfig.cmake` or link libs from `sdk/native/libs` and include headers from `sdk/native/jni/include`.
- The code is structured to gracefully compile without OpenCV by defining `NO_OPENCV` (see `jni/CMakeLists.txt` option); processing will then pass-through.

## Web Viewer

The `web/` folder includes a minimal TypeScript project that:
- Displays a sample processed frame (PNG/Base64)
- Shows basic stats text (resolution/FPS numbers are mocked)

Commands:
- `cd web`
- `npm install`
- `npm run build` → outputs to `dist/`
- Open `web/index.html` in a browser (or use a static server)

## Features Implemented
- Camera2 + TextureView setup (preview stream to `SurfaceTexture`)
- JNI bridge for frame processing
- C++ OpenCV Canny/Grayscale pipeline (expects RGBA input, returns RGBA)
- OpenGL ES 2.0 renderer (texturing a quad)
- Minimal web viewer with TypeScript and DOM updates

## Architecture Overview
- Kotlin `CameraController` sets up Camera2 repeating requests that write into a `SurfaceTexture`.
- The `SurfaceTexture` is bound to an OpenGL external texture; frames are read and optionally copied to a CPU buffer for JNI transfer to C++.
- JNI (`NativeBridge`) sends frame bytes to native code.
- C++ uses OpenCV (if available) to apply Canny or Grayscale. The processed RGBA is returned.
- OpenGL ES renderer (`GLRenderer`) uploads the processed frame as a texture and renders it.
- The web viewer displays a saved sample image and updates text with mock stats.

## Notes and Limitations
- Real-time zero-copy pipelines on Android often use `OES` textures and shaders; for clarity, this scaffold optionally uses CPU roundtrip to make JNI processing explicit. For production, keep data on GPU or use efficient pixel buffers.
- FPS target is 10–15+; actual performance depends on device, copying strategy, and optimization level.
- The app includes placeholders for:
  - Toggle raw vs processed
  - FPS display

## License
This code is provided for assessment/demonstration purposes.


