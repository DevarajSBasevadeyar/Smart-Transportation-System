@echo off
REM Android Build Script for Windows

echo 🤖 Building Smart College Transport Android App
echo ===============================================

REM Check if we're in the right directory
if not exist "app\build.gradle" (
    echo ❌ Error: app\build.gradle not found
    echo Please run this script from the project root directory
    pause
    exit /b 1
)

echo 📋 Checking Android environment...

REM Check if ANDROID_HOME is set
if "%ANDROID_HOME%"=="" (
    echo ⚠️  ANDROID_HOME not set. Trying default location...
    set ANDROID_HOME=%USERPROFILE%\AppData\Local\Android\Sdk
)

if not exist "%ANDROID_HOME%" (
    echo ❌ Android SDK not found. Please install Android Studio first.
    echo Expected location: %ANDROID_HOME%
    pause
    exit /b 1
)

echo ✅ Android SDK found at: %ANDROID_HOME%

REM Check if gradlew.bat exists
if not exist "gradlew.bat" (
    echo ❌ gradlew.bat not found. Please ensure this is an Android project.
    pause
    exit /b 1
)

echo 🔧 Building Android application...

REM Clean previous builds
echo 🧹 Cleaning previous builds...
call gradlew.bat clean

REM Build debug APK
echo 🔨 Building debug APK...
call gradlew.bat assembleDebug

if %errorlevel% neq 0 (
    echo ❌ Build failed! Please check the error messages above.
    pause
    exit /b 1
)

echo ✅ Build successful!

REM Check if APK was created
if exist "app\build\outputs\apk\debug\app-debug.apk" (
    echo 📱 APK created: app\build\outputs\apk\debug\app-debug.apk
    echo.
    echo 🚀 Next steps:
    echo 1. Connect your Android device via USB
    echo 2. Enable USB Debugging in Developer Options
    echo 3. Run: gradlew.bat installDebug
    echo    OR
    echo    Install the APK manually from the outputs folder
) else (
    echo ❌ APK not found in expected location
)

echo.
echo 🔗 Useful commands:
echo • gradlew.bat assembleDebug     - Build debug APK
echo • gradlew.bat assembleRelease  - Build release APK
echo • gradlew.bat installDebug     - Install debug APK on device
echo • gradlew.bat uninstallDebug   - Uninstall debug APK from device
echo • gradlew.bat test             - Run unit tests

pause