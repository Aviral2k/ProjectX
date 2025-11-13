# Setup Instructions for EdgeViewer Project

## Prerequisites

1. **Android Studio** (Hedgehog | 2023.1.1 or later recommended)
   - Download from: https://developer.android.com/studio

2. **Android SDK** (will be installed via Android Studio)
   - SDK Platform 34 (Android 14)
   - Android SDK Build-Tools
   - Android NDK (version 26.1.10909125 or compatible)
   - CMake (version 3.22.1 or later)

3. **OpenCV Android SDK** (optional but recommended)
   - Download from: https://opencv.org/releases/
   - Extract to a location like: `~/opencv-android-sdk`

4. **Node.js** (for web viewer)
   - Version 18+ recommended
   - Install from: https://nodejs.org/

## Android Studio Setup Steps

### 1. Open the Project

1. Launch Android Studio
2. Click **File → Open**
3. Navigate to `/Users/aviralshukla/ProjectX`
4. Click **OK**

### 2. Install Required SDK Components

1. Go to **Tools → SDK Manager**
2. In the **SDK Platforms** tab:
   - Check **Android 14.0 (API 34)**
   - Check **Show Package Details** and ensure **Android SDK Platform 34** is installed
3. In the **SDK Tools** tab, ensure these are checked:
   - ✅ **Android SDK Build-Tools**
   - ✅ **Android NDK** (version 26.1.10909125 or compatible)
   - ✅ **CMake** (version 3.22.1 or later)
   - ✅ **NDK (Side by side)**
4. Click **Apply** and wait for installation

### 3. Configure OpenCV (Optional but Recommended)

1. Download OpenCV Android SDK from https://opencv.org/releases/
2. Extract it to a folder (e.g., `~/opencv-android-sdk`)
3. Set the environment variable:
   - **macOS/Linux**: Add to `~/.zshrc` or `~/.bashrc`:
     ```bash
     export OPENCV_ANDROID_SDK=~/opencv-android-sdk
     ```
   - **Windows**: Set in System Environment Variables
4. Restart Android Studio after setting the variable

**Note**: The project will build without OpenCV (using fallback grayscale processing), but edge detection requires OpenCV.

### 4. Sync Gradle

1. Android Studio should prompt to sync Gradle automatically
2. If not, click **File → Sync Project with Gradle Files**
3. Wait for sync to complete (may take a few minutes on first run)

### 5. Connect a Device or Start Emulator

**Physical Device:**
1. Enable **Developer Options** on your Android device
2. Enable **USB Debugging**
3. Connect via USB
4. Accept the debugging prompt on your device

**Emulator:**
1. Go to **Tools → Device Manager**
2. Click **Create Device**
3. Select a device (e.g., Pixel 5)
4. Select a system image (API 34 recommended)
5. Click **Finish** and start the emulator

### 6. Build and Run

1. Select your device/emulator from the device dropdown
2. Click the **Run** button (green play icon) or press `Shift+F10`
3. The app will build and install on your device

## Web Viewer Setup

1. Navigate to the web directory:
   ```bash
   cd web
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

3. Build TypeScript:
   ```bash
   npm run build
   ```

4. Serve the viewer:
   ```bash
   npm run serve
   ```

5. Open in browser: http://localhost:8080

Or use the root scripts:
```bash
npm run web:install
npm run web:build
npm run web:serve
```

## Project Structure

```
ProjectX/
├── app/                    # Android application
│   ├── src/main/
│   │   ├── java/          # Kotlin source code
│   │   ├── res/           # Resources (layouts, etc.)
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts   # App-level Gradle config
├── jni/                    # Native C++ code
│   ├── CMakeLists.txt     # CMake build configuration
│   └── native-lib.cpp     # OpenCV processing logic
├── web/                    # TypeScript web viewer
│   ├── src/index.ts       # TypeScript source
│   ├── index.html         # Web page
│   └── package.json       # Node dependencies
├── build.gradle.kts        # Root Gradle config
├── settings.gradle.kts     # Project settings
└── README.md              # Project documentation
```

## Troubleshooting

### Build Errors

**"NDK not found"**
- Install NDK via SDK Manager (Tools → SDK Manager → SDK Tools)

**"CMake not found"**
- Install CMake via SDK Manager

**"OpenCV not found"**
- Set `OPENCV_ANDROID_SDK` environment variable
- Or build without OpenCV (will use fallback processing)

**"SDK location not found"**
- Android Studio should auto-generate `local.properties`
- If not, create it manually with: `sdk.dir=/path/to/android/sdk`

### Runtime Issues

**Camera permission denied**
- Ensure `AndroidManifest.xml` includes camera permissions (already included)
- Grant camera permission when prompted on device

**App crashes on launch**
- Check Logcat for error messages
- Ensure device/emulator has camera support
- Verify NDK libraries are built correctly

## Next Steps

1. ✅ Open project in Android Studio
2. ✅ Install SDK components
3. ✅ Configure OpenCV (optional)
4. ✅ Build and run on device/emulator
5. ✅ Test camera feed and edge detection
6. ✅ Build and serve web viewer

## Git Repository

The project is already initialized with git. To push to GitHub/GitLab:

```bash
git remote add origin <your-repo-url>
git branch -M main
git push -u origin main
```

Make sure to commit changes regularly with meaningful messages!

