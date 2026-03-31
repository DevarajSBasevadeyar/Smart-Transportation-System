@echo off
REM Smart College Transportation System - Windows Setup
echo 🚌 Smart College Transport - Windows Setup
echo ==========================================

REM Check if Node.js is installed
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Node.js is not installed. Please install Node.js first.
    echo Visit: https://nodejs.org/
    pause
    exit /b 1
)

REM Check if Firebase CLI is installed
firebase --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ⚠️  Firebase CLI not found. Installing...
    npm install -g firebase-tools
)

echo 📋 Setting up project...

REM Install Cloud Functions dependencies
echo 📦 Installing Cloud Functions dependencies...
cd functions
call npm install
cd ..

REM Create local configuration files
echo ⚙️  Creating configuration files...

REM Create .env file for local development
(
echo # Local Development Configuration
echo FIREBASE_PROJECT_ID=your-project-id
echo GOOGLE_MAPS_API_KEY=your-maps-api-key
echo FIREBASE_WEB_API_KEY=your-web-api-key
) > .env

REM Create local Firebase configuration
if not exist ".firebaserc" (
    (
    echo {
    echo   "projects": {
    echo     "default": "your-project-id"
    echo   }
    echo }
    ) > .firebaserc
)

echo ✅ Development environment setup complete!
echo.
echo 📝 Next steps:
echo 1. Update .env file with your actual API keys
echo 2. Update .firebaserc with your Firebase project ID
echo 3. Update app/google-services.json with your Firebase config
echo 4. Run: firebase emulators:start (for local testing)
echo 5. Run: deploy_windows.bat (to deploy to Firebase)
echo.
echo 🔗 Useful commands:
echo • firebase emulators:start    - Start local emulators
echo • firebase deploy            - Deploy to production
echo • npm test                   - Run tests
echo • node test_system.js        - Run system tests
echo.
echo Happy coding! 🚀
pause