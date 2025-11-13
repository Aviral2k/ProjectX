# 🎯 VS Code Workflow - Step by Step

## 📍 Important: Always Start from Project Root

The project root is: `/Users/aviralshukla/ProjectX`

**In VS Code Terminal:**
```bash
# If you're in web/ directory, go back to root:
cd /Users/aviralshukla/ProjectX

# Or use relative path:
cd ..
```

---

## ✅ Step-by-Step Commands (Run from Project Root)

### 1. Navigate to Project Root
```bash
cd /Users/aviralshukla/ProjectX
```

### 2. Run Setup Check
```bash
./setup.sh
```

### 3. Check Current Directory
```bash
pwd
# Should show: /Users/aviralshukla/ProjectX
```

### 4. Build Android Project
```bash
# Make sure you're in project root
./gradlew assembleDebug
```

### 5. Build Web Viewer
```bash
# From project root, navigate to web:
cd web
npm run build

# Then go back to root:
cd ..
```

---

## 🗂️ Project Structure

```
ProjectX/                    ← START HERE (project root)
├── setup.sh                 ← Run from here
├── gradlew                  ← Run from here
├── app/                     ← Android app code
├── jni/                     ← Native C++ code
└── web/                     ← Web viewer (cd into this)
    ├── package.json
    └── src/
```

---

## 💡 Quick Reference

**Always in Project Root:**
- `./setup.sh`
- `./gradlew assembleDebug`
- `./gradlew installDebug`
- `adb logcat`
- `git add .`
- `git commit`

**Navigate to web/ for:**
- `npm install`
- `npm run build`
- `npm run serve`

**Then go back:**
- `cd ..` (from web/)
- Or: `cd /Users/aviralshukla/ProjectX`

---

## 🎯 VS Code Terminal Tips

1. **Open Terminal:** `Ctrl+`` (backtick) or `Cmd+``
2. **Split Terminal:** `Ctrl+Shift+`` (for multiple terminals)
3. **Check Current Directory:** `pwd`
4. **Quick Navigation:** 
   - `cd ~/ProjectX` (absolute path)
   - `cd ..` (go up one level)

---

## ✅ Quick Test

```bash
# 1. Go to root
cd /Users/aviralshukla/ProjectX

# 2. Verify you're in the right place
pwd
ls setup.sh gradlew

# 3. Run setup
./setup.sh

# 4. Build
./gradlew assembleDebug
```

---

## 🚨 Common Mistakes

❌ **Wrong:** Running `./setup.sh` from `web/` directory  
✅ **Right:** `cd ..` then `./setup.sh`

❌ **Wrong:** `./gradlew` from `web/` directory  
✅ **Right:** `cd /Users/aviralshukla/ProjectX` then `./gradlew`

❌ **Wrong:** `npm run build` from project root  
✅ **Right:** `cd web` then `npm run build`

