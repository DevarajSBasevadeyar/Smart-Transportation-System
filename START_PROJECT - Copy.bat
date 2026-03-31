@echo off
REM Smart College Transportation System - Quick Start Script
REM Double-click this file to start everything!

echo ================================================================================
echo           SMART COLLEGE TRANSPORTATION SYSTEM
echo                    Quick Start
echo ================================================================================
echo.

REM Check if Node.js is installed
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Node.js is not found in PATH
    echo Please restart your computer or open a new terminal
    pause
    exit /b 1
)

REM Check if Firebase CLI is installed
firebase --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Firebase CLI is not found in PATH
    echo Please restart your computer or open a new terminal
    pause
    exit /b 1
)

echo Node.js: FOUND
echo Firebase CLI: FOUND
echo.
echo ================================================================================
echo CHOOSE HOW TO RUN:
echo ================================================================================
echo.
echo 1. Start Firebase Emulators (Local Testing - RECOMMENDED)
echo 2. Open in Android Studio
echo 3. Build APK
echo 4. Exit
echo.
set /p choice="Enter your choice (1-4): "

if "%choice%"=="1" goto emulators
if "%choice%"=="2" goto android_studio
if "%choice%"=="3" goto build_apk
if "%choice%"=="4" goto end

:emulators
echo.
echo ================================================================================
echo STARTING FIREBASE EMULATORS
echo ================================================================================
echo.
echo This will start local Firebase services on your computer.
echo.
echo Emulator UI will open at: http://localhost:4000
echo.
echo Keep this window open while testing!
echo Press Ctrl+C to stop emulators
echo.
echo Starting in 3 seconds...
timeout /t 3 >nul
firebase emulators:start
goto end

:android_studio
echo.
echo ================================================================================
echo OPENING ANDROID STUDIO
echo ================================================================================
echo.
echo Opening Android Studio with the project...
echo.
start "" "C:\Program Files\Android\Android Studio\bin\studio64.exe" "%~dp0"
echo.
echo Android Studio is starting...
echo Wait for it to open, then:
echo 1. Wait for Gradle sync to complete
echo 2. Click the green Run button (play icon)
echo 3. Select a device
echo 4. App will install and launch!
echo.
pause
goto end

:build_apk
echo.
echo ================================================================================
echo BUILDING APK
echo ================================================================================
echo.
echo This will build an installable APK file.
echo This may take 5-10 minutes the first time...
echo.
pause
echo.
echo Building...
call gradlew.bat assembleDebug
if %errorlevel% equ 0 (
    echo.
    echo ================================================================================
    echo BUILD SUCCESSFUL!
    echo ================================================================================
    echo.
    echo APK Location: app\build\outputs\apk\debug\app-debug.apk
    echo.
    echo You can now:
    echo 1. Copy this APK to your phone and install it
    echo 2. Or run: gradlew.bat installDebug (with phone connected)
    echo.
) else (
    echo.
    echo ================================================================================
    echo BUILD FAILED!
    echo ================================================================================
    echo.
    echo Please check the error messages above.
    echo.
)
pause
goto end

:end
echo.
echo ================================================================================
echo.
echo For more help, read:
echo - EXECUTE_NOW.md - How to execute the project
echo - READY_TO_RUN.txt - Quick reference
echo - START_HERE.md - Complete guide
echo.
echo ================================================================================
pause