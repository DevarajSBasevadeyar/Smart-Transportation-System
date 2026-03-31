@echo off
REM Smart College Transportation System Deployment Script for Windows

echo 🚌 Smart College Transportation System Deployment
echo =================================================

REM Check if Firebase CLI is installed
firebase --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Firebase CLI is not installed. Please install it first:
    echo npm install -g firebase-tools
    pause
    exit /b 1
)

REM Check if user is logged in to Firebase
firebase projects:list >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Please login to Firebase first:
    echo firebase login
    pause
    exit /b 1
)

echo 📋 Checking project setup...

REM Check if firebase.json exists
if not exist "firebase.json" (
    echo ⚠️  firebase.json not found. Initializing Firebase project...
    firebase init
)

echo 🔧 Building Cloud Functions...
cd functions
call npm install
call npm run build
cd ..

echo 🚀 Deploying to Firebase...

REM Deploy Firestore rules and indexes
echo 📄 Deploying Firestore rules and indexes...
firebase deploy --only firestore:rules,firestore:indexes

REM Deploy Cloud Functions
echo ⚡ Deploying Cloud Functions...
firebase deploy --only functions

REM Deploy Realtime Database rules (if they exist)
if exist "database.rules.json" (
    echo 🔒 Deploying Realtime Database rules...
    firebase deploy --only database
)

echo ✅ Deployment completed successfully!
echo.
echo 📱 Next steps:
echo 1. Update your google-services.json file with your Firebase project configuration
echo 2. Add your Google Maps API key to AndroidManifest.xml
echo 3. Import sample data using Firebase Console or Admin SDK
echo 4. Build and run the Android app
echo.
echo 🔗 Useful links:
echo - Firebase Console: https://console.firebase.google.com
echo - Google Cloud Console: https://console.cloud.google.com
echo.
echo Happy tracking! 🚌📍
pause