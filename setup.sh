#!/bin/bash

# EdgeViewer Project Setup Script
# This script helps verify your setup and provides guidance

echo "🔍 EdgeViewer Project Setup Check"
echo "=================================="
echo ""

# Check Android Studio
if command -v studio &> /dev/null || [ -d "/Applications/Android Studio.app" ]; then
    echo "✅ Android Studio: Found"
else
    echo "❌ Android Studio: Not found"
    echo "   Download from: https://developer.android.com/studio"
fi

# Check Android SDK
if [ -n "$ANDROID_HOME" ]; then
    echo "✅ ANDROID_HOME: $ANDROID_HOME"
elif [ -n "$ANDROID_SDK_ROOT" ]; then
    echo "✅ ANDROID_SDK_ROOT: $ANDROID_SDK_ROOT"
elif [ -d "$HOME/Library/Android/sdk" ]; then
    echo "✅ Android SDK: Found at $HOME/Library/Android/sdk"
else
    echo "⚠️  Android SDK: Not found in default location"
    echo "   Android Studio will set this up automatically"
fi

# Check OpenCV
if [ -n "$OPENCV_ANDROID_SDK" ]; then
    if [ -d "$OPENCV_ANDROID_SDK" ]; then
        echo "✅ OPENCV_ANDROID_SDK: $OPENCV_ANDROID_SDK"
    else
        echo "⚠️  OPENCV_ANDROID_SDK: Set but directory doesn't exist"
    fi
else
    echo "⚠️  OPENCV_ANDROID_SDK: Not set (optional, but recommended)"
    echo "   Download from: https://opencv.org/releases/"
    echo "   Then set: export OPENCV_ANDROID_SDK=/path/to/opencv-android-sdk"
fi

# Check Node.js
if command -v node &> /dev/null; then
    NODE_VERSION=$(node --version)
    echo "✅ Node.js: $NODE_VERSION"
else
    echo "❌ Node.js: Not found"
    echo "   Install from: https://nodejs.org/"
fi

# Check npm
if command -v npm &> /dev/null; then
    NPM_VERSION=$(npm --version)
    echo "✅ npm: $NPM_VERSION"
else
    echo "❌ npm: Not found"
fi

# Check Java (for Android development)
if command -v java &> /dev/null; then
    JAVA_VERSION=$(java -version 2>&1 | head -n 1)
    echo "✅ Java: $JAVA_VERSION"
else
    echo "⚠️  Java: Not found (Android Studio includes its own JDK)"
fi

echo ""
echo "📋 Next Steps:"
echo "1. Open this project in Android Studio"
echo "2. Install SDK components via Tools → SDK Manager"
echo "3. (Optional) Set OPENCV_ANDROID_SDK environment variable"
echo "4. Sync Gradle (File → Sync Project with Gradle Files)"
echo "5. Connect device/emulator and run the app"
echo ""
echo "For detailed instructions, see SETUP.md"

