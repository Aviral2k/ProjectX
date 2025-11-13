# ✅ Installation Guide - You're Almost There!

## 🎉 Current Status:

- ✅ **Build:** SUCCESSFUL
- ✅ **Emulator:** Connected (`emulator-5554   device`)
- ⏳ **Emulator:** Still booting (wait for it to finish)

---

## 📱 Step-by-Step Installation:

### 1. Wait for Emulator to Fully Boot

The emulator needs to finish booting before you can install apps. You'll know it's ready when:
- The Android home screen appears
- The lock screen is gone
- No "Android is starting..." message

**This usually takes 1-2 minutes after starting the emulator.**

### 2. Verify Emulator is Ready

```bash
# From project root:
adb devices
```

**Should show:**
```
List of devices attached
emulator-5554   device    ← Ready!
```

If it shows `offline` or `unauthorized`, wait a bit longer.

### 3. Install the App

```bash
./gradlew installDebug
```

**Expected output:**
```
> Task :app:installDebug
Installing APK 'app-debug.apk' on 'emulator-5554' for app:debug
Installed on 1 device.

BUILD SUCCESSFUL
```

### 4. Launch the App

- The app should appear on the emulator
- Or find "EdgeViewer" in the app drawer
- Tap to open it

### 5. Grant Permissions

- When prompted, **Allow** camera permission
- The camera preview should appear

---

## 🐛 Troubleshooting

### "device is still booting"

**Solution:** Wait 1-2 minutes for emulator to fully boot, then try again.

### "No connected devices"

**Solution:**
```bash
# Restart ADB
adb kill-server
adb start-server
adb devices
```

### "offline" device

**Solution:**
- Wait for emulator to finish booting
- Or restart the emulator in Android Studio

### "ADB not found"

**Solution:** Add to PATH (if not already done):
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

## ✅ Quick Commands

```bash
# 1. Check emulator status
adb devices

# 2. Build APK
./gradlew assembleDebug

# 3. Install on emulator (wait for it to boot first!)
./gradlew installDebug

# 4. View logs
adb logcat | grep EdgeViewer

# 5. Uninstall (if needed)
adb uninstall com.example.edgeviewer
```

---

## 🎯 After Successful Installation

1. **Test the app:**
   - Camera preview should work
   - Edge detection should process frames
   - OpenGL should render processed output

2. **Commit your success:**
   ```bash
   git add .
   git commit -m "feat: app successfully installed and running on emulator"
   git push origin main
   ```

3. **Continue development** with incremental commits!

---

## 💡 Tips

- **Emulator camera:** Some emulators have limited camera support. For full camera testing, use a physical device.
- **Performance:** Emulator may be slower than a physical device
- **Keep emulator running:** Don't close it while developing - saves boot time

---

**Your build works! Just wait for the emulator to finish booting, then install! 🚀**

