# 🔧 Fix Setup Issues

## Issues Found:
1. ❌ Gradle wrapper missing (`./gradlew` not found)
2. ❌ Android SDK not in PATH (`adb` not found)

## ✅ Solutions:

### 1. Gradle Wrapper (FIXED)
The `gradlew` script and wrapper files have been created. You can now run:
```bash
./gradlew assembleDebug
```

### 2. Android SDK Setup

**Option A: Install Android Studio (Recommended)**
1. Download: https://developer.android.com/studio
2. Install and open Android Studio
3. Go to: **Tools → SDK Manager**
4. Install:
   - Android SDK Platform 34
   - Android SDK Build-Tools
   - Android NDK (version 26.1.10909125)
   - CMake (version 3.22.1)
5. Note the SDK location (usually `~/Library/Android/sdk` on macOS)

**Option B: Install SDK Command-Line Tools Only**
```bash
# Download command-line tools from:
# https://developer.android.com/studio#command-tools

# Extract and run:
sdkmanager "platform-tools" "platforms;android-34" "ndk;26.1.10909125" "cmake;3.22.1"
```

### 3. Add Android SDK to PATH

**For macOS (zsh):**
```bash
# Edit ~/.zshrc
nano ~/.zshrc

# Add these lines:
export ANDROID_HOME=$HOME/Library/Android/sdk
export PATH=$PATH:$ANDROID_HOME/platform-tools
export PATH=$PATH:$ANDROID_HOME/tools

# Save (Ctrl+O, Enter, Ctrl+X)

# Reload shell:
source ~/.zshrc
```

**Verify:**
```bash
adb version
# Should show: Android Debug Bridge version 1.0.XX
```

### 4. Create local.properties

Android Studio will auto-create this, but if using VS Code only:

```bash
# Create local.properties in project root
echo "sdk.dir=$HOME/Library/Android/sdk" > local.properties
```

### 5. Test Everything

```bash
# 1. Check Gradle wrapper
./gradlew --version

# 2. Check adb
adb devices

# 3. Build project
./gradlew assembleDebug

# 4. If successful, install on device
./gradlew installDebug
```

## Quick Fix Commands:

```bash
# Set Android SDK path (if installed via Android Studio)
export ANDROID_HOME=$HOME/Library/Android/sdk
export PATH=$PATH:$ANDROID_HOME/platform-tools

# Verify
adb version

# Build
./gradlew assembleDebug
```

## If Android SDK Not Installed Yet:

**Easiest path:**
1. Install Android Studio
2. Open it once
3. Let it install SDK components
4. Add to PATH (see above)
5. Close Android Studio
6. Use VS Code for everything else

**No Android Studio path:**
- Use command-line tools (more complex)
- Or install Android Studio (recommended)

