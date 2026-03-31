# 🪟 Windows Quick Start - Smart College Transportation System

## ⚡ 5-Minute Setup for Windows

### Prerequisites (Install if not already available):
1. **Android Studio** - [Download](https://developer.android.com/studio)
2. **Node.js** - [Download](https://nodejs.org/) (LTS version)
3. **Git for Windows** - [Download](https://git-scm.com/download/win)

### Step 1: Get the Project (1 minute)
```cmd
# Open Command Prompt or PowerShell
git clone <your-repo-url>
cd SmartCollegeTransport
```

### Step 2: Install Dependencies (2 minutes)
```cmd
# Run the dependency installer
install_dependencies.bat
```

### Step 3: Setup Project (1 minute)
```cmd
# Run the setup script
setup_windows.bat
```

### Step 4: Configure Firebase (1 minute)
1. Go to [Firebase Console](https://console.firebase.google.com)
2. Create new project
3. Enable Authentication, Firestore, Realtime Database, Functions
4. Download `google-services.json` → replace in `app/` folder

### Step 5: Test Everything (30 seconds)
```cmd
# Start the test system
run_tests_windows.bat
```

## 🚀 Build & Run Android App

### Option A: Using Android Studio (Recommended)
1. Open Android Studio
2. File → Open → Select `SmartCollegeTransport` folder
3. Wait for Gradle sync
4. Click Run button (▶️)

### Option B: Using Command Line
```cmd
# Build the APK
build_android.bat

# Install on connected device
gradlew.bat installDebug
```

## 🧪 Test the System

### Login Credentials:
- **Admin**: `admin@college.edu` / `password123`
- **Student**: `student@college.edu` / `password123`

### What to Test:
1. **Student App**: Login → Search Routes → Track Bus
2. **Admin App**: Login → Manage Routes → View Alerts

## 🔧 Available Windows Scripts

| Script | Purpose |
|--------|---------|
| `setup_windows.bat` | Initial project setup |
| `install_dependencies.bat` | Install all required tools |
| `deploy_windows.bat` | Deploy to Firebase |
| `build_android.bat` | Build Android APK |
| `run_tests_windows.bat` | Start test simulation |
| `start_emulators.bat` | Start Firebase emulators |

## 🐛 Common Windows Issues & Fixes

### Issue: "Command not found"
**Fix**: Add to Windows PATH:
- Node.js: `C:\Program Files\nodejs`
- Android SDK: `%USERPROFILE%\AppData\Local\Android\Sdk`

### Issue: PowerShell execution policy
**Fix**: Run as Administrator:
```powershell
Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope CurrentUser
```

### Issue: Gradle build fails
**Fix**: Set environment variables:
```cmd
set ANDROID_HOME=%USERPROFILE%\AppData\Local\Android\Sdk
set JAVA_HOME=C:\Program Files\Java\jdk-11
```

### Issue: Firebase login fails
**Fix**: Try alternative login:
```cmd
firebase login --reauth
```

## 📱 Android Development on Windows

### Recommended Setup:
- **Android Studio**: Latest stable version
- **JDK**: Version 11 or higher
- **Android SDK**: API 30 or higher
- **Emulator**: Pixel 4 with API 30+

### Performance Tips:
1. **Enable Hyper-V** for faster emulators
2. **Use SSD** for Android Studio projects
3. **Allocate 8GB+ RAM** to Android Studio
4. **Add antivirus exclusions** for project folders

## 🔥 Firebase Development

### Local Development:
```cmd
# Start emulators for local testing
start_emulators.bat

# Access emulator UI
# Open: http://localhost:4000
```

### Production Deployment:
```cmd
# Deploy everything to Firebase
deploy_windows.bat
```

## 📊 Monitoring & Debugging

### View Logs:
```cmd
# Firebase Functions logs
firebase functions:log

# Android logs (with device connected)
adb logcat
```

### Firebase Console:
- **Authentication**: Manage users
- **Firestore**: View database
- **Functions**: Monitor performance
- **Realtime Database**: See live data

## 🎯 Success Checklist

Before you start:
- [ ] Android Studio installed and working
- [ ] Node.js and npm available
- [ ] Firebase CLI installed
- [ ] Project dependencies installed
- [ ] Firebase project configured
- [ ] Google Maps API key added
- [ ] Test system running successfully

## 🚀 Next Steps

Once everything is working:

1. **Customize for your college**:
   - Update route names and locations
   - Add your college's bus stops
   - Modify safety thresholds

2. **Deploy to production**:
   - Set up real GPS hardware
   - Configure production Firebase
   - Train staff on admin features

3. **Scale the system**:
   - Add more buses and routes
   - Implement push notifications
   - Add analytics and reporting

## 📞 Windows Support

### If you need help:
1. **Check the logs** in Command Prompt
2. **Run as Administrator** if permission issues
3. **Update Windows** to latest version
4. **Check antivirus** isn't blocking files
5. **Verify environment variables** are set

### Useful Windows Commands:
```cmd
# Check environment
echo %PATH%
echo %ANDROID_HOME%
echo %JAVA_HOME%

# Check running processes
tasklist | findstr node
tasklist | findstr java

# Network diagnostics
ping google.com
nslookup firebase.google.com
```

## 🎉 You're Ready!

Your Windows development environment is now set up for the Smart College Transportation System!

**Start developing with:**
- ✅ Complete Android app
- ✅ Firebase backend
- ✅ Real-time GPS tracking
- ✅ Safety monitoring
- ✅ Admin dashboard
- ✅ Windows-optimized scripts

**Happy Windows development! 🪟🚌📱**