@echo off
REM Install all dependencies for Smart College Transport System

echo 📦 Installing Dependencies
echo =========================

echo 🔍 Checking Node.js...
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Node.js is not installed. Please install from: https://nodejs.org/
    pause
    exit /b 1
)
echo ✅ Node.js is installed

echo 🔍 Checking npm...
npm --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ npm is not available
    pause
    exit /b 1
)
echo ✅ npm is available

echo 📦 Installing Firebase CLI...
npm install -g firebase-tools

echo 📦 Installing Cloud Functions dependencies...
cd functions
if exist "package.json" (
    npm install
    echo ✅ Cloud Functions dependencies installed
) else (
    echo ⚠️  functions/package.json not found
)
cd ..

echo 📦 Installing additional tools...
npm install -g @angular/cli >nul 2>&1
npm install -g typescript >nul 2>&1

echo ✅ All dependencies installed successfully!
echo.
echo 🔗 Installed tools:
firebase --version
node --version
npm --version

echo.
echo 🚀 Ready to start development!
echo Run setup_windows.bat to configure the project.

pause