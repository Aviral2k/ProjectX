# 🚀 Push to Git via VS Code - Complete Guide

## ✅ Prerequisites Check

Before pushing, make sure:
- [ ] All your changes are committed
- [ ] You have a GitHub/GitLab account
- [ ] You've created a remote repository (or have the URL)

---

## 📋 Method 1: VS Code GUI (Easiest)

### Step 1: Open Source Control Panel

1. **Click the Source Control icon** in the left sidebar (looks like a branch/fork icon)
   - Or press: `Ctrl+Shift+G` (Windows/Linux) or `Cmd+Shift+G` (Mac)

2. You'll see:
   - **Changes** - files you've modified
   - **Staged Changes** - files ready to commit
   - **Source Control** panel at the top

### Step 2: Stage Your Changes

1. **Review your changes:**
   - Click on files to see diffs
   - Make sure everything looks good

2. **Stage files:**
   - Click the **+** icon next to files you want to commit
   - Or click **+** next to "Changes" to stage all files
   - Staged files move to "Staged Changes"

### Step 3: Commit Your Changes

1. **Write a commit message** in the text box at the top:
   ```
   feat: complete project setup with working build and emulator
   ```

2. **Click the checkmark** (✓) or press `Ctrl+Enter` / `Cmd+Enter`

3. **Verify commit:**
   - You should see "X commits ahead of origin/main" (or master)

### Step 4: Push to Remote

**Option A: First Time (Set Up Remote)**

1. **Click the "..." menu** (three dots) in Source Control panel
2. Select **"Remote" → "Add Remote..."**
3. Enter your repository URL:
   ```
   https://github.com/YOUR_USERNAME/YOUR_REPO.git
   ```
   Or for GitLab:
   ```
   https://gitlab.com/YOUR_USERNAME/YOUR_REPO.git
   ```
4. Name it `origin` (default)

**Option B: Remote Already Exists**

1. **Click the "..." menu** in Source Control panel
2. Select **"Push"** or **"Push to..."**
3. Choose your remote (usually `origin`)
4. Choose your branch (usually `main` or `master`)

**Or use the sync button:**
- Look for the **circular arrow icon** (↻) in the bottom status bar
- Click it to push/pull

### Step 5: Authenticate (If Needed)

- **GitHub:** You may need to authenticate
  - VS Code will prompt you
  - Use Personal Access Token (not password)
  - Generate token: GitHub → Settings → Developer settings → Personal access tokens

- **GitLab:** Similar process

---

## 📋 Method 2: VS Code Terminal (Command Line)

### Step 1: Open Terminal in VS Code

- Press: `Ctrl+`` (backtick) or `Cmd+``
- Or: **Terminal → New Terminal**

### Step 2: Check Status

```bash
# Make sure you're in project root
cd /Users/aviralshukla/ProjectX

# Check git status
git status
```

### Step 3: Add Remote (First Time Only)

```bash
# If you haven't set up remote yet:
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO.git

# Verify:
git remote -v
```

### Step 4: Stage and Commit (If Needed)

```bash
# Stage all changes
git add .

# Commit
git commit -m "feat: complete project setup with working build"

# Or commit specific files:
git add file1.kt file2.kt
git commit -m "feat: add camera controller"
```

### Step 5: Push

```bash
# Push to remote (first time)
git push -u origin main

# Or if your branch is named 'master':
git push -u origin master

# Subsequent pushes (after first time):
git push
```

---

## 🎯 Quick Workflow for Multiple Commits

### Best Practice: Make Incremental Commits

**In VS Code Source Control:**

1. **Make a small change** (e.g., fix a bug)
2. **Stage the file** (click +)
3. **Commit** with message: `fix: resolve camera initialization issue`
4. **Push** (click sync button or use menu)

**Repeat for each feature/fix!**

**Example commit history:**
```
feat: initial project scaffold
build: configure Gradle and dependencies
feat: implement Camera2 integration
feat: add JNI bridge for native communication
feat: implement OpenCV edge detection in C++
feat: add OpenGL ES 2.0 renderer
feat: add TypeScript web viewer
docs: add setup instructions and README
fix: resolve camera permission issues
feat: app installs and runs on emulator
```

---

## 🔐 Authentication Setup

### GitHub Personal Access Token

1. Go to: https://github.com/settings/tokens
2. Click **"Generate new token (classic)"**
3. Give it a name: "VS Code"
4. Select scopes: **repo** (full control)
5. Click **"Generate token"**
6. **Copy the token** (you won't see it again!)
7. When VS Code prompts for password, paste the token

### GitLab Personal Access Token

1. Go to: GitLab → Preferences → Access Tokens
2. Create token with **write_repository** scope
3. Use token as password when prompted

---

## ✅ Verify Your Push

### Check on GitHub/GitLab

1. Go to your repository on GitHub/GitLab
2. You should see:
   - All your files
   - Commit history
   - README.md displayed

### Check in VS Code

- Bottom status bar should show: **"✓ Synced"** or **"X commits ahead"**
- Source Control panel shows: **"X commits ahead of origin/main"**

---

## 🐛 Troubleshooting

### "Remote origin already exists"

**Solution:**
```bash
# Check existing remote
git remote -v

# If wrong URL, update it:
git remote set-url origin https://github.com/YOUR_USERNAME/YOUR_REPO.git
```

### "Authentication failed"

**Solution:**
- Use Personal Access Token (not password)
- For GitHub: Generate token at https://github.com/settings/tokens
- For GitLab: Generate token in Preferences → Access Tokens

### "Branch name mismatch"

**Solution:**
```bash
# Check current branch
git branch

# Rename branch if needed
git branch -M main

# Then push
git push -u origin main
```

### "Nothing to commit"

**Solution:**
- All changes are already committed
- Just push: `git push`

---

## 📝 Recommended Commit Messages

**Format:** `type: description`

**Types:**
- `feat:` - New feature
- `fix:` - Bug fix
- `docs:` - Documentation
- `build:` - Build system changes
- `chore:` - Maintenance tasks
- `refactor:` - Code refactoring

**Examples:**
```bash
git commit -m "feat: implement camera preview"
git commit -m "fix: resolve NDK build error"
git commit -m "docs: add setup instructions"
git commit -m "build: update Gradle to 8.7"
```

---

## 🎯 Quick Reference

**VS Code Shortcuts:**
- `Ctrl+Shift+G` / `Cmd+Shift+G` - Open Source Control
- `Ctrl+`` / `Cmd+`` - Open Terminal
- `Ctrl+Enter` / `Cmd+Enter` - Commit (when in Source Control)

**Git Commands:**
```bash
git status              # Check status
git add .              # Stage all
git commit -m "msg"    # Commit
git push               # Push to remote
git log                # View commit history
```

---

## ✅ Success Checklist

- [ ] All changes committed
- [ ] Remote repository created
- [ ] Remote added to local repo
- [ ] Authenticated with GitHub/GitLab
- [ ] Pushed successfully
- [ ] Verified on GitHub/GitLab website

---

**You're ready to push! Use VS Code's Source Control panel for the easiest experience! 🚀**

