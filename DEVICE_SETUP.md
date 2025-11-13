# 📱 Device Setup Guide

## ✅ Build Status: SUCCESSFUL

Your project builds successfully! Now you need to connect a device or start an emulator to install and test the app.

---

## 🔌 Option 1: Physical Android Device (Recommended)

### Step 1: Enable Developer Options

1. Go to **Settings** on your Android device
2. Scroll to **About phone**
3. Tap **Build number** 7 times
4. You'll see "You are now a developer!"

### Step 2: Enable USB Debugging

1. Go back to **Settings**
2. Find **Developer options** (usually under System)
3. Enable **USB debugging**
4. Enable **Install via USB** (if available)

### Step 3: Connect Device

1. Connect your device to your Mac via USB cable
2. On your device, you may see a prompt: **"Allow USB debugging?"**
3. Check **"Always allow from this computer"**
4. Tap **OK**

### Step 4: Verify Connection

```bash
# In VS Code terminal (from project root):
adb devices
```

**Expected output:**
```
List of devices attached
ABC123XYZ    device    ← Your device is connected!
```

If you see `unauthorized`, tap "Allow" on your device.

### Step 5: Install App

```bash
./gradlew installDebug
```

---

## 📱 Option 2: Android Emulator

### Step 1: Create Emulator (via Android Studio)

1. Open **Android Studio**
2. Go to **Tools → Device Manager**
3. Click **Create Device**
4. Select a device (e.g., **Pixel 5**)
5. Select system image: **Android 14.0 (API 34)** or later
6. Click **Finish**
7. Click **▶️ Play** button to start emulator

### Step 2: Verify Emulator is Running

```bash
adb devices
```

**Expected output:**
```
List of devices attached
emulator-5554    device    ← Emulator is running!
```

### Step 3: Install App

```bash
./gradlew installDebug
```

---

## 🐛 Troubleshooting

### "No connected devices!"

**Problem:** `adb devices` shows empty list

**Solutions:**
1. **Check USB connection:**
   - Try different USB cable
   - Try different USB port
   - Some cables are charge-only (need data cable)

2. **Restart ADB:**
   ```bash
   adb kill-server
   adb start-server
   adb devices
   ```

3. **Check device:**
   - Is USB debugging enabled?
   - Did you authorize the computer?
   - Try unplugging and replugging

4. **For emulator:**
   - Is emulator actually running?
   - Check Android Studio Device Manager
   - Try restarting emulator

### "Device unauthorized"

**Problem:** Device shows as `unauthorized` in `adb devices`

**Solution:**
1. On your device, look for **"Allow USB debugging?"** prompt
2. Check **"Always allow from this computer"**
3. Tap **OK**
4. Run `adb devices` again

### "ADB not found"

**Problem:** `adb: command not found`

**Solution:**
Add Android SDK to PATH:
```bash
# Edit ~/.zshrc
nano ~/.zshrc

# Add:
export ANDROID_HOME=$HOME/Library/Android/sdk
export PATH=$PATH:$ANDROID_HOME/platform-tools

# Reload:
source ~/.zshrc
```

---

## ✅ Quick Test Commands

```bash
# 1. Check devices
adb devices

# 2. Build APK
./gradlew assembleDebug

# 3. Install on device
./gradlew installDebug

# 4. View logs
adb logcat | grep EdgeViewer

# 5. Uninstall app (if needed)
adb uninstall com.example.edgeviewer
```

---

## 📝 After Installation

Once the app is installed:

1. **Open the app** on your device/emulator
2. **Grant camera permission** when prompted
3. **Test features:**
   - Camera preview should appear
   - Edge detection/processing should work
   - OpenGL rendering should display processed frames

4. **View logs** (if issues):
   ```bash
   adb logcat | grep -i edgeviewer
   ```

---

## 🎯 Next Steps After Successful Installation

1. **Test the app** thoroughly
2. **Commit your progress:**
   ```bash
   git add .
   git commit -m "feat: app installs and runs on device"
   git push origin main
   ```

3. **Continue development** with incremental commits!

---

## 💡 Tips

- **Keep device connected** while developing for faster testing
- **Use emulator** for testing different screen sizes
- **Use physical device** for testing camera (emulators may have limited camera support)
- **Check logs regularly** to catch issues early

---

**Your build is working! Just connect a device and you're ready to go! 🚀**

