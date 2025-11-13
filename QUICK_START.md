# 🚀 Quick Start Guide - Get Running in 10 Minutes

## Prerequisites Check
```bash
./setup.sh
```

## Step-by-Step Execution

### 1️⃣ Install Android SDK (One-Time Setup)
**Choose ONE:**

**Option A: Via Android Studio (Easiest)**
1. Download Android Studio: https://developer.android.com/studio
2. Install → Open → SDK Manager
3. Install: Android SDK Platform 34, NDK, CMake
4. Done! You can close Android Studio.

**Option B: Via Command Line**
```bash
# Install SDK command-line tools, then:
sdkmanager "platform-tools" "platforms;android-34" "ndk;26.1.10909125" "cmake;3.22.1"
```

### 2️⃣ Set Environment Variables
```bash
# Add to ~/.zshrc (macOS) or ~/.bashrc (Linux)
export ANDROID_HOME=~/Library/Android/sdk
export PATH=$PATH:$ANDROID_HOME/tools:$ANDROID_HOME/platform-tools

# Optional: OpenCV
export OPENCV_ANDROID_SDK=/path/to/opencv-android-sdk
```

Reload shell:
```bash
source ~/.zshrc  # or source ~/.bashrc
```

### 3️⃣ Build Project (VS Code Terminal)
```bash
cd /Users/aviralshukla/ProjectX
./gradlew assembleDebug
```

**First commit:**
```bash
git add .
git commit -m "build: initial Gradle build successful"
```

### 4️⃣ Connect Device or Start Emulator

**Physical Device:**
```bash
# Enable USB debugging on device
adb devices  # Should show your device
```

**Emulator (if using Android Studio):**
- Tools → Device Manager → Create Device → Start

### 5️⃣ Install & Run App
```bash
./gradlew installDebug
```

**Second commit:**
```bash
git add .
git commit -m "feat: app installs and launches on device"
```

### 6️⃣ Test Features Incrementally

**Test Camera:**
- Grant permission when prompted
- Verify preview appears

**Commit:**
```bash
git add .
git commit -m "feat: camera feed working"
```

**Test Processing:**
- Check if edge detection/grayscale works
- View logcat: `adb logcat | grep EdgeViewer`

**Commit:**
```bash
git add .
git commit -m "feat: OpenCV processing functional"
```

**Test OpenGL:**
- Verify processed frames render

**Commit:**
```bash
git add .
git commit -m "feat: OpenGL rendering working"
```

### 7️⃣ Build Web Viewer
```bash
cd web
npm install
npm run build
npm run serve
```

**Commit:**
```bash
cd ..
git add web/
git commit -m "feat: web viewer build and serve"
```

### 8️⃣ Push to Git

**Setup remote (one-time):**
```bash
# Create repo on GitHub/GitLab first, then:
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO.git
git branch -M main
```

**Push all commits:**
```bash
git push -u origin main
```

---

## 🎯 Recommended Workflow

**In VS Code:**
1. Make small changes
2. Test immediately
3. Commit via Source Control panel (Cmd+Shift+G)
4. Write meaningful commit message
5. Push when ready

**Commit Message Format:**
- `feat:` - New feature
- `fix:` - Bug fix
- `build:` - Build system changes
- `docs:` - Documentation
- `chore:` - Maintenance tasks

**Example Session:**
```bash
# Edit CameraController.kt
git add app/src/main/java/com/example/edgeviewer/camera/CameraController.kt
git commit -m "feat: add camera permission handling"

# Edit MainActivity.kt  
git add app/src/main/java/com/example/edgeviewer/MainActivity.kt
git commit -m "feat: integrate camera with MainActivity"

# Fix a bug
git add .
git commit -m "fix: resolve camera initialization race condition"

# Push when ready
git push origin main
```

---

## ⚡ VS Code Shortcuts

- **Open Terminal:** Ctrl+` (or Cmd+` on Mac)
- **Source Control:** Ctrl+Shift+G (or Cmd+Shift+G)
- **Command Palette:** Ctrl+Shift+P (or Cmd+Shift+P)
- **Build:** Run `./gradlew assembleDebug` in terminal

---

## 🐛 Troubleshooting

**Build fails?**
```bash
./gradlew clean
./gradlew assembleDebug --stacktrace
```

**Device not found?**
```bash
adb kill-server
adb start-server
adb devices
```

**Need to see logs?**
```bash
adb logcat | grep -i edgeviewer
```

---

## ✅ Success Checklist

- [ ] Android SDK installed
- [ ] Project builds (`./gradlew assembleDebug`)
- [ ] App installs (`./gradlew installDebug`)
- [ ] Camera works
- [ ] Processing works
- [ ] OpenGL renders
- [ ] Web viewer works
- [ ] Multiple commits made
- [ ] Pushed to remote

**You're done! 🎉**

