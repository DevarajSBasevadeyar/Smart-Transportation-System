@echo off
REM Firebase Emulators Startup Script for Windows

echo 🔥 Starting Firebase Emulators
echo ===============================

REM Check if Firebase CLI is installed
firebase --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Firebase CLI is not installed. Installing...
    npm install -g firebase-tools
)

REM Check if firebase.json exists
if not exist "firebase.json" (
    echo ❌ firebase.json not found. Please run setup_windows.bat first.
    pause
    exit /b 1
)

echo 🚀 Starting Firebase Emulators...
echo.
echo This will start:
echo • Firestore Emulator (port 8080)
echo • Realtime Database Emulator (port 9000)
echo • Functions Emulator (port 5001)
echo • Authentication Emulator (port 9099)
echo.
echo 🌐 Emulator UI will be available at: http://localhost:4000
echo.
echo Press Ctrl+C to stop all emulators
echo.

REM Start emulators
firebase emulators:start

pause