# 🪟 Windows Setup Guide - Smart College Transportation System

## Prerequisites for Windows

### Required Software:
1. **Android Studio** (latest version)
   - Download from: https://developer.android.com/studio
   - Install with Android SDK

2. **Node.js** (v18 or higher)
   - Download from: https://nodejs.org/
   - Choose LTS version for Windows

3. **Git for Windows**
   - Download from: https://git-scm.com/download/win
   - Includes Git Bash terminal

4. **Java Development Kit (JDK 11 or higher)**
   - Download from: https://adoptium.net/
   - Required for Android development

## 🚀 Quick Windows Setup (10 minutes)

### Step 1: Clone and Setup
```cmd
# Open Command Prompt or PowerShell as Administrator
git clone <your-repo-url>
cd SmartCollegeTransport

# Run Windows setup script
setup_windows.bat
```

### Step 2: Firebase Configuration
1. Go to [Firebase Console](https://console.firebase.google.com)
2. Create new project or select existing
3. Enable these services:
   - Authentication (Email/Password)
   - Firestore Database
   - Realtime Database
   - Cloud Functions

4. Download `google-services.json`:
   - Go to Project Settings → General
   - Add Android app with package: `com.college.smarttransport`
   - Download and replace `app/google-services.json`

### Step 3: Google Maps Setup
1. Go to [Google Cloud Console](https://console.cloud.google.com)
2. Enable "Maps SDK for Android"
3. Create API key and restrict to Android apps
4. Update `app/src/main/AndroidManifest.xml`:
   ```xml
   <meta-data
       android:name="com.google.android.geo.API_KEY"
       android:value="YOUR_ACTUAL_API_KEY_HERE" />
   ```

### Step 4: Deploy Backend
```cmd
# Deploy to Firebase
deploy_windows.bat
```

### Step 5: Test the System
```cmd
# Start test simulation
run_tests_windows.bat
```

## 🔧 Windows-Specific Commands

### Firebase Commands
```cmd
# Login to Firebase
firebase login

# Start local emulators
firebase emulators:start

# Deploy to production
firebase deploy

# View logs
firebase functions:log
```

### Android Development
```cmd
# Build APK
cd app
gradlew.bat assembleDebug

# Install on device
gradlew.bat installDebug

# Run tests
gradlew.bat test
```

### Node.js Commands
```cmd
# Install dependencies
npm install

# Run test script
node test_system.js

# Check versions
node --version
npm --version
```

## 🛠️ Windows Development Environment

### Recommended IDE Setup:
1. **Android Studio** - Main development
2. **VS Code** - For Firebase Functions and documentation
3. **Firebase Console** - Database management
4. **Chrome DevTools** - Debugging

### Useful Windows Tools:
- **Windows Terminal** - Better command line experience
- **PowerShell 7** - Enhanced scripting capabilities
- **Git Bash** - Unix-like commands on Windows
- **Postman** - API testing

## 📱 Building the Android App on Windows

### Using Android Studio:
1. Open Android Studio
2. File → Open → Select `SmartCollegeTransport` folder
3. Wait for Gradle sync
4. Connect Android device or start emulator
5. Click Run button (green triangle)

### Using Command Line:
```cmd
# Navigate to project directory
cd SmartCollegeTransport

# Build debug APK
gradlew.bat assembleDebug

# Install on connected device
gradlew.bat installDebug

# Build release APK (for production)
gradlew.bat assembleRelease
```

## 🔍 Troubleshooting Windows Issues

### Common Windows Problems:

#### 1. PowerShell Execution Policy
```powershell
# If scripts won't run, execute as Administrator:
Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope CurrentUser
```

#### 2. Node.js Path Issues
```cmd
# Add Node.js to PATH if not working:
# Go to System Properties → Environment Variables
# Add C:\Program Files\nodejs to PATH
```

#### 3. Android SDK Issues
```cmd
# Set ANDROID_HOME environment variable:
# Add to System Environment Variables:
# ANDROID_HOME = C:\Users\YourName\AppData\Local\Android\Sdk
```

#### 4. Firebase CLI Issues
```cmd
# Reinstall Firebase CLI if having issues:
npm uninstall -g firebase-tools
npm install -g firebase-tools
```

#### 5. Gradle Issues
```cmd
# If Gradle wrapper fails:
# Download gradle-wrapper.jar manually
# Or use: gradlew.bat --refresh-dependencies
```

## 🚀 Windows Deployment Scripts

### Available Batch Files:
- `setup_windows.bat` - Initial project setup
- `deploy_windows.bat` - Deploy to Firebase
- `run_tests_windows.bat` - Run test simulation
- `build_android.bat` - Build Android APK

### PowerShell Alternative:
```powershell
# For advanced users, PowerShell versions available
.\setup_windows.ps1
.\deploy_windows.ps1
```

## 📊 Windows Performance Tips

### Optimize Development:
1. **Use SSD** for faster builds
2. **Increase RAM** allocation for Android Studio
3. **Use Windows Defender exclusions** for project folders
4. **Enable Hyper-V** for faster emulators

### Android Studio Settings:
```
File → Settings → Build → Compiler
- Parallel compilation: ✓
- Command-line Options: --parallel --daemon

File → Settings → Build → Gradle
- Offline work: ✓ (when stable)
- Gradle VM options: -Xmx4g
```

## 🔐 Windows Security Considerations

### Firewall Settings:
- Allow Android Studio through Windows Firewall
- Allow Node.js through Windows Firewall
- Allow Firebase CLI through Windows Firewall

### Antivirus Exclusions:
Add these folders to antivirus exclusions:
- `C:\Users\YourName\.gradle`
- `C:\Users\YourName\.android`
- Your project directory
- Android SDK directory

## 📱 Testing on Windows

### Device Testing:
1. **Enable Developer Options** on Android device
2. **Enable USB Debugging**
3. **Install USB drivers** for your device
4. **Connect via USB** and authorize computer

### Emulator Testing:
1. **Use Android Studio AVD Manager**
2. **Create virtual device** (Pixel 4, API 30+)
3. **Enable hardware acceleration** (Intel HAXM or Hyper-V)
4. **Allocate sufficient RAM** (4GB+)

## 🎯 Windows Success Checklist

Before starting development:
- [ ] Android Studio installed and configured
- [ ] Node.js and npm working
- [ ] Firebase CLI installed and logged in
- [ ] Google Maps API key obtained
- [ ] Firebase project created and configured
- [ ] Android device/emulator ready
- [ ] All batch scripts executable

## 📞 Windows Support

### If you encounter issues:
1. **Check Windows Event Viewer** for system errors
2. **Run Command Prompt as Administrator**
3. **Update Windows** to latest version
4. **Check antivirus logs** for blocked files
5. **Verify all environment variables** are set correctly

### Useful Windows Commands:
```cmd
# Check system info
systeminfo

# Check environment variables
echo %PATH%
echo %ANDROID_HOME%
echo %JAVA_HOME%

# Check running processes
tasklist | findstr "node"
tasklist | findstr "java"
```

## 🚀 Ready to Go!

Your Windows environment is now ready for Smart College Transportation System development!

**Next Steps:**
1. Run `setup_windows.bat`
2. Configure Firebase and Google Maps
3. Run `deploy_windows.bat`
4. Open Android Studio and build the app
5. Run `run_tests_windows.bat` to test

**Happy Windows Development! 🪟🚌📱**