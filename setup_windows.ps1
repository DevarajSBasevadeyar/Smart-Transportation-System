# Smart College Transportation System - Windows PowerShell Setup
# Run with: PowerShell -ExecutionPolicy Bypass -File setup_windows.ps1

Write-Host "🚌 Smart College Transport - Windows PowerShell Setup" -ForegroundColor Blue
Write-Host "====================================================" -ForegroundColor Blue

# Function to check if a command exists
function Test-Command($cmdname) {
    return [bool](Get-Command -Name $cmdname -ErrorAction SilentlyContinue)
}

# Check if Node.js is installed
if (-not (Test-Command "node")) {
    Write-Host "❌ Node.js is not installed. Please install Node.js first." -ForegroundColor Red
    Write-Host "Visit: https://nodejs.org/" -ForegroundColor Yellow
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host "✅ Node.js is installed: $(node --version)" -ForegroundColor Green

# Check if Firebase CLI is installed
if (-not (Test-Command "firebase")) {
    Write-Host "⚠️  Firebase CLI not found. Installing..." -ForegroundColor Yellow
    npm install -g firebase-tools
    if ($LASTEXITCODE -ne 0) {
        Write-Host "❌ Failed to install Firebase CLI" -ForegroundColor Red
        Read-Host "Press Enter to exit"
        exit 1
    }
}

Write-Host "✅ Firebase CLI is available: $(firebase --version)" -ForegroundColor Green

Write-Host "📋 Setting up project..." -ForegroundColor Cyan

# Install Cloud Functions dependencies
Write-Host "📦 Installing Cloud Functions dependencies..." -ForegroundColor Cyan
if (Test-Path "functions/package.json") {
    Push-Location functions
    npm install
    if ($LASTEXITCODE -ne 0) {
        Write-Host "❌ Failed to install Cloud Functions dependencies" -ForegroundColor Red
        Pop-Location
        Read-Host "Press Enter to exit"
        exit 1
    }
    Pop-Location
    Write-Host "✅ Cloud Functions dependencies installed" -ForegroundColor Green
} else {
    Write-Host "⚠️  functions/package.json not found" -ForegroundColor Yellow
}

# Create local configuration files
Write-Host "⚙️  Creating configuration files..." -ForegroundColor Cyan

# Create .env file for local development
$envContent = @"
# Local Development Configuration
FIREBASE_PROJECT_ID=your-project-id
GOOGLE_MAPS_API_KEY=your-maps-api-key
FIREBASE_WEB_API_KEY=your-web-api-key
"@

$envContent | Out-File -FilePath ".env" -Encoding UTF8
Write-Host "✅ Created .env file" -ForegroundColor Green

# Create local Firebase configuration
if (-not (Test-Path ".firebaserc")) {
    $firebaseRc = @"
{
  "projects": {
    "default": "your-project-id"
  }
}
"@
    $firebaseRc | Out-File -FilePath ".firebaserc" -Encoding UTF8
    Write-Host "✅ Created .firebaserc file" -ForegroundColor Green
}

# Check if Android Studio is installed
$androidStudioPaths = @(
    "${env:ProgramFiles}\Android\Android Studio\bin\studio64.exe",
    "${env:ProgramFiles(x86)}\Android\Android Studio\bin\studio64.exe",
    "${env:LOCALAPPDATA}\Programs\Android Studio\bin\studio64.exe"
)

$androidStudioFound = $false
foreach ($path in $androidStudioPaths) {
    if (Test-Path $path) {
        Write-Host "✅ Android Studio found at: $path" -ForegroundColor Green
        $androidStudioFound = $true
        break
    }
}

if (-not $androidStudioFound) {
    Write-Host "⚠️  Android Studio not found. Please install from: https://developer.android.com/studio" -ForegroundColor Yellow
}

# Check if ANDROID_HOME is set
if (-not $env:ANDROID_HOME) {
    $defaultAndroidHome = "$env:USERPROFILE\AppData\Local\Android\Sdk"
    if (Test-Path $defaultAndroidHome) {
        Write-Host "⚠️  ANDROID_HOME not set. Found SDK at: $defaultAndroidHome" -ForegroundColor Yellow
        Write-Host "Consider setting ANDROID_HOME environment variable" -ForegroundColor Yellow
    } else {
        Write-Host "⚠️  ANDROID_HOME not set and SDK not found at default location" -ForegroundColor Yellow
    }
} else {
    Write-Host "✅ ANDROID_HOME is set: $env:ANDROID_HOME" -ForegroundColor Green
}

Write-Host ""
Write-Host "✅ Development environment setup complete!" -ForegroundColor Green
Write-Host ""
Write-Host "📝 Next steps:" -ForegroundColor Yellow
Write-Host "1. Update .env file with your actual API keys"
Write-Host "2. Update .firebaserc with your Firebase project ID"
Write-Host "3. Update app/google-services.json with your Firebase config"
Write-Host "4. Run: firebase emulators:start (for local testing)"
Write-Host "5. Run: .\deploy_windows.ps1 (to deploy to Firebase)"
Write-Host ""
Write-Host "🔗 Useful commands:" -ForegroundColor Cyan
Write-Host "• firebase emulators:start    - Start local emulators"
Write-Host "• firebase deploy            - Deploy to production"
Write-Host "• npm test                   - Run tests"
Write-Host "• node test_system.js        - Run system tests"
Write-Host ""
Write-Host "Happy coding! 🚀" -ForegroundColor Green

Read-Host "Press Enter to continue"