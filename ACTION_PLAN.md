# Complete Action Plan: EdgeViewer Project

## 🎯 Goal: Build, test, and push to Git with multiple meaningful commits

---

## 📋 Phase 1: Initial Setup (Choose Your Path)

### Option A: VS Code (Recommended for Development)
**Best for:** Editing, building, Git commits

**Setup Steps:**
1. **Install Android SDK/NDK** (one-time, via Android Studio or command line)
   - Download Android Studio (just for SDK installation)
   - Open Android Studio → SDK Manager
   - Install: Android SDK Platform 34, NDK, CMake
   - Note the SDK path (usually `~/Library/Android/sdk` on macOS)

2. **Install VS Code Extensions:**
   - Kotlin Language
   - C/C++ (Microsoft)
   - CMake Tools
   - Gradle for Java
   - GitLens (optional, for better Git workflow)

3. **Set Environment Variables:**
   ```bash
   # Add to ~/.zshrc or ~/.bashrc
   export ANDROID_HOME=~/Library/Android/sdk
   export PATH=$PATH:$ANDROID_HOME/tools:$ANDROID_HOME/platform-tools
   export OPENCV_ANDROID_SDK=/path/to/opencv-android-sdk  # if using OpenCV
   ```

### Option B: Android Studio (Recommended for First-Time Android Devs)
**Best for:** Complete Android development experience

**Setup Steps:**
1. Download and install Android Studio
2. Open project: File → Open → `/Users/aviralshukla/ProjectX`
3. Let Gradle sync automatically
4. Install SDK components via SDK Manager

---

## 📋 Phase 2: Build & Test (Incremental Development)

### Workflow: Make Small Changes → Test → Commit

### Task 1: Verify Project Structure ✅
**Tool:** VS Code or Android Studio
**Action:** 
- Open project in your chosen editor
- Verify all files are present
- Check for any obvious errors

**Commit:**
```bash
git add .
git commit -m "chore: verify project structure and initial files"
```

### Task 2: Build Android Project
**Tool:** VS Code Terminal or Android Studio
**Action:**
```bash
# In VS Code terminal or Android Studio terminal
./gradlew assembleDebug
```

**If successful:**
```bash
git add .
git commit -m "build: initial Gradle build successful"
```

**If errors occur:**
- Fix errors
- Commit fixes: `git commit -m "fix: resolve Gradle build errors"`

### Task 3: Test Native Library Build
**Tool:** VS Code Terminal or Android Studio
**Action:**
```bash
./gradlew :app:build
# Check if native library compiles
```

**Commit:**
```bash
git add .
git commit -m "build: verify native library compilation"
```

### Task 4: Install on Device/Emulator
**Tool:** VS Code Terminal (with adb) or Android Studio
**Action:**
```bash
# Connect device or start emulator
adb devices  # verify device connected

# Install app
./gradlew installDebug
```

**Commit:**
```bash
git add .
git commit -m "feat: initial app installation on device"
```

### Task 5: Test Camera Feed
**Tool:** Android Studio (easier) or VS Code + adb logcat
**Action:**
- Run app on device
- Grant camera permission
- Verify camera preview appears

**If working:**
```bash
git add .
git commit -m "feat: camera feed integration working"
```

**If issues:**
- Fix and commit: `git commit -m "fix: camera permission/initialization issues"`

### Task 6: Test OpenCV Processing
**Tool:** Android Studio or VS Code + logcat
**Action:**
- Verify edge detection/grayscale processing works
- Check logcat for OpenCV initialization

**Commit:**
```bash
git add .
git commit -m "feat: OpenCV edge detection processing functional"
```

### Task 7: Test OpenGL Rendering
**Tool:** Android Studio or VS Code
**Action:**
- Verify processed frames render in GLSurfaceView
- Check FPS (should be 10-15+)

**Commit:**
```bash
git add .
git commit -m "feat: OpenGL ES rendering of processed frames"
```

### Task 8: Build & Test Web Viewer
**Tool:** VS Code (best for this)
**Action:**
```bash
cd web
npm install
npm run build
npm run serve
# Open browser, verify it works
```

**Commit:**
```bash
git add web/
git commit -m "feat: web viewer build and serve working"
```

---

## 📋 Phase 3: Incremental Feature Commits

### Recommended Commit Strategy:

**Commit 1:** Basic structure
```bash
git commit -m "chore: initial project scaffold"
```

**Commit 2:** Gradle configuration
```bash
git commit -m "build: configure Gradle and dependencies"
```

**Commit 3:** Camera setup
```bash
git commit -m "feat: implement Camera2 integration"
```

**Commit 4:** JNI bridge
```bash
git commit -m "feat: add JNI bridge for native communication"
```

**Commit 5:** OpenCV processing
```bash
git commit -m "feat: implement OpenCV edge detection in C++"
```

**Commit 6:** OpenGL renderer
```bash
git commit -m "feat: add OpenGL ES 2.0 renderer"
```

**Commit 7:** Web viewer
```bash
git commit -m "feat: add TypeScript web viewer"
```

**Commit 8:** Documentation
```bash
git commit -m "docs: add setup instructions and README"
```

**Commit 9:** Bug fixes (as needed)
```bash
git commit -m "fix: resolve [specific issue]"
```

---

## 📋 Phase 4: Git Workflow (Multiple Commits)

### Best Practice: Commit Frequently

**Workflow:**
1. Make a small change
2. Test it
3. Commit immediately
4. Repeat

**Example Session:**
```bash
# Start working
git checkout -b feature/camera-integration

# Make changes to CameraController.kt
# Test it
git add app/src/main/java/com/example/edgeviewer/camera/CameraController.kt
git commit -m "feat: implement Camera2 preview stream"

# Make changes to MainActivity.kt
# Test it
git add app/src/main/java/com/example/edgeviewer/MainActivity.kt
git commit -m "feat: wire up camera to MainActivity"

# Continue...
```

### VS Code Git Integration:
1. **Source Control Panel** (Ctrl+Shift+G / Cmd+Shift+G)
2. Stage files individually
3. Write commit message
4. Commit
5. Push when ready

### Android Studio Git Integration:
1. **VCS → Git → Commit**
2. Select files to commit
3. Write message
4. Commit
5. Push via VCS → Git → Push

---

## 📋 Phase 5: Push to Remote Repository

### Setup Remote (One-time):
```bash
# Create repo on GitHub/GitLab first, then:
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO.git
git branch -M main
```

### Push All Commits:
```bash
git push -u origin main
```

### Or Push Incrementally:
```bash
# After each commit (optional):
git push origin main
```

---

## 🛠️ Recommended Tools by Task

| Task | VS Code | Android Studio | Recommendation |
|------|---------|----------------|---------------|
| **Code Editing** | ✅ Excellent | ✅ Good | **VS Code** (faster, lighter) |
| **Gradle Builds** | ✅ Works | ✅ Excellent | **Either** (AS has better error messages) |
| **Native Debugging** | ⚠️ Limited | ✅ Excellent | **Android Studio** |
| **Git Commits** | ✅ Excellent | ✅ Good | **VS Code** (better UI) |
| **Layout Preview** | ❌ No | ✅ Yes | **Android Studio** |
| **Emulator** | ⚠️ Via CLI | ✅ Built-in | **Android Studio** |
| **Logcat** | ⚠️ Via CLI | ✅ Built-in | **Android Studio** |
| **Web Development** | ✅ Excellent | ⚠️ Limited | **VS Code** |
| **CMake Debugging** | ⚠️ Limited | ✅ Excellent | **Android Studio** |

---

## 🎯 Final Recommendation

### **Hybrid Approach (Best of Both Worlds):**

1. **Primary Editor: VS Code**
   - All code editing
   - Git commits
   - Web viewer development
   - Terminal builds

2. **Secondary: Android Studio**
   - Initial SDK setup (one-time)
   - Debugging native code
   - Testing on emulator
   - Layout preview
   - Complex Gradle issues

### **Quick Start Commands (VS Code Terminal):**

```bash
# 1. Verify setup
./setup.sh

# 2. Build project
./gradlew assembleDebug

# 3. Install on device (device must be connected)
./gradlew installDebug

# 4. View logs
adb logcat | grep EdgeViewer

# 5. Build web viewer
cd web && npm install && npm run build

# 6. Git workflow
git status
git add .
git commit -m "your message"
git push
```

---

## ✅ Checklist Before First Push

- [ ] Project builds successfully (`./gradlew assembleDebug`)
- [ ] App installs on device/emulator
- [ ] Camera permission granted
- [ ] Camera preview works
- [ ] OpenCV processing works (or fallback grayscale)
- [ ] OpenGL rendering works
- [ ] Web viewer builds and serves
- [ ] All code committed with meaningful messages
- [ ] README.md updated
- [ ] Remote repository created
- [ ] All commits pushed

---

## 🚀 Quick Start (Right Now)

**In VS Code Terminal:**

```bash
# 1. Check current status
git status

# 2. Build project (if Android SDK is set up)
./gradlew assembleDebug

# 3. Make a small test change, then:
git add .
git commit -m "test: verify build process"

# 4. Continue with incremental commits...
```

**Remember:** Commit early, commit often! Small, focused commits are better than one giant commit.

