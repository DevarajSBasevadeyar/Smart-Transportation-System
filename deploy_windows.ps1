# Smart College Transportation System Deployment Script for Windows PowerShell
# Run with: PowerShell -ExecutionPolicy Bypass -File deploy_windows.ps1

Write-Host "🚌 Smart College Transportation System Deployment" -ForegroundColor Blue
Write-Host "=================================================" -ForegroundColor Blue

# Function to check if a command exists
function Test-Command($cmdname) {
    return [bool](Get-Command -Name $cmdname -ErrorAction SilentlyContinue)
}

# Check if Firebase CLI is installed
if (-not (Test-Command "firebase")) {
    Write-Host "❌ Firebase CLI is not installed. Please install it first:" -ForegroundColor Red
    Write-Host "npm install -g firebase-tools" -ForegroundColor Yellow
    Read-Host "Press Enter to exit"
    exit 1
}

# Check if user is logged in to Firebase
try {
    $projects = firebase projects:list --json 2>$null | ConvertFrom-Json
    if (-not $projects) {
        throw "Not logged in"
    }
    Write-Host "✅ Firebase authentication verified" -ForegroundColor Green
} catch {
    Write-Host "❌ Please login to Firebase first:" -ForegroundColor Red
    Write-Host "firebase login" -ForegroundColor Yellow
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host "📋 Checking project setup..." -ForegroundColor Cyan

# Check if firebase.json exists
if (-not (Test-Path "firebase.json")) {
    Write-Host "⚠️  firebase.json not found. Initializing Firebase project..." -ForegroundColor Yellow
    firebase init
    if ($LASTEXITCODE -ne 0) {
        Write-Host "❌ Firebase initialization failed" -ForegroundColor Red
        Read-Host "Press Enter to exit"
        exit 1
    }
}

Write-Host "🔧 Building Cloud Functions..." -ForegroundColor Cyan
if (Test-Path "functions") {
    Push-Location functions
    npm install
    if ($LASTEXITCODE -eq 0) {
        npm run build
        if ($LASTEXITCODE -ne 0) {
            Write-Host "⚠️  Build failed, but continuing..." -ForegroundColor Yellow
        }
    } else {
        Write-Host "⚠️  npm install failed, but continuing..." -ForegroundColor Yellow
    }
    Pop-Location
}

Write-Host "🚀 Deploying to Firebase..." -ForegroundColor Cyan

# Deploy Firestore rules and indexes
Write-Host "📄 Deploying Firestore rules and indexes..." -ForegroundColor Cyan
firebase deploy --only firestore:rules,firestore:indexes
if ($LASTEXITCODE -ne 0) {
    Write-Host "❌ Firestore deployment failed" -ForegroundColor Red
    Read-Host "Press Enter to continue anyway"
}

# Deploy Cloud Functions
Write-Host "⚡ Deploying Cloud Functions..." -ForegroundColor Cyan
firebase deploy --only functions
if ($LASTEXITCODE -ne 0) {
    Write-Host "❌ Functions deployment failed" -ForegroundColor Red
    Read-Host "Press Enter to continue anyway"
}

# Deploy Realtime Database rules (if they exist)
if (Test-Path "database.rules.json") {
    Write-Host "🔒 Deploying Realtime Database rules..." -ForegroundColor Cyan
    firebase deploy --only database
    if ($LASTEXITCODE -ne 0) {
        Write-Host "❌ Database rules deployment failed" -ForegroundColor Red
    }
}

Write-Host ""
Write-Host "✅ Deployment completed!" -ForegroundColor Green
Write-Host ""
Write-Host "📱 Next steps:" -ForegroundColor Yellow
Write-Host "1. Update your google-services.json file with your Firebase project configuration"
Write-Host "2. Add your Google Maps API key to AndroidManifest.xml"
Write-Host "3. Import sample data using Firebase Console or Admin SDK"
Write-Host "4. Build and run the Android app"
Write-Host ""
Write-Host "🔗 Useful links:" -ForegroundColor Cyan
Write-Host "- Firebase Console: https://console.firebase.google.com"
Write-Host "- Google Cloud Console: https://console.cloud.google.com"
Write-Host ""
Write-Host "Happy tracking! 🚌📍" -ForegroundColor Green

Read-Host "Press Enter to exit"