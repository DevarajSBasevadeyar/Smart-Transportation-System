# 🚀 How to Run Smart College Transportation System

## Complete Step-by-Step Guide for Windows

### 📋 Prerequisites (Install These First)

#### 1. Install Node.js (5 minutes)
1. Go to https://nodejs.org/
2. Download **LTS version** (recommended for most users)
3. Run the installer
4. Check installation:
   ```cmd
   node --version
   npm --version
   ```
   You should see version numbers like `v18.x.x` and `9.x.x`

#### 2. Install Android Studio (15 minutes)
1. Go to https://developer.android.com/studio
2. Download Android Studio
3. Run installer and follow the setup wizard
4. Install Android SDK (API 30 or higher)
5. Create an Android Virtual Device (AVD) or connect a physical device

#### 3. Install Git (Optional but recommended)
1. Go to https://git-scm.com/download/win
2. Download and install Git for Windows
3. Use default settings during installation

---

## 🎯 Method 1: Quick Start (Recommended for Beginners)

### Step 1: Open the Project Folder
1. Navigate to where you saved `SmartCollegeTransport` folder
2. Right-click in the folder → **Open in Terminal** or **Open PowerShell window here**

### Step 2: Install Dependencies
```cmd
# Double-click this file or run in terminal:
install_dependencies.bat
```
**Wait for it to complete** (may take 2-3 minutes)

### Step 3: Setup Firebase Project

#### A. Create Firebase Project (5 minutes)
1. Go to https://console.firebase.google.com
2. Click **"Add project"**
3. Enter project name: `smart-college-transport`
4. Disable Google Analytics (optional)
5. Click **"Create project"**

#### B. Enable Required Services
1. In Firebase Console, go to **Authentication**
   - Click **"Get started"**
   - Enable **"Email/Password"** sign-in method

2. Go to **Firestore Database**
   - Click **"Create database"**
   - Start in **"Test mode"**
   - Choose location closest to you

3. Go to **Realtime Database**
   - Click **"Create database"**
   - Start in **"Test mode"**

4. Go to **Functions**
   - Click **"Get started"**
   - Upgrade to Blaze plan (pay-as-you-go, but free tier is generous)

#### C. Download Configuration File
1. In Firebase Console, click ⚙️ (Settings) → **Project settings**
2. Scroll down to **"Your apps"**
3. Click **Android icon** (</>) to add Android app
4. Enter package name: `com.college.smarttransport`
5. Click **"Register app"**
6. Download `google-services.json`
7. **Replace** the file at: `SmartCollegeTransport/app/google-services.json`

### Step 4: Get Google Maps API Key (3 minutes)

1. Go to https://console.cloud.google.com
2. Select your Firebase project
3. Go to **APIs & Services** → **Library**
4. Search for **"Maps SDK for Android"**
5. Click **"Enable"**
6. Go to **Credentials** → **Create Credentials** → **API Key**
7. Copy the API key
8. Open `SmartCollegeTransport/app/src/main/AndroidManifest.xml`
9. Find this line:
   ```xml
   <meta-data
       android:name="com.google.android.geo.API_KEY"
       android:value="YOUR_GOOGLE_MAPS_API_KEY" />
   ```
10. Replace `YOUR_GOOGLE_MAPS_API_KEY` with your actual key

### Step 5: Open in Android Studio

1. Open **Android Studio**
2. Click **"Open"** (or File → Open)
3. Navigate to `SmartCollegeTransport` folder
4. Click **"OK"**
5. Wait for **Gradle sync** to complete (may take 5-10 minutes first time)

### Step 6: Run the App

#### Option A: Using Android Emulator
1. In Android Studio, click **Device Manager** (phone icon)
2. Create a new virtual device if you don't have one:
   - Click **"Create device"**
   - Select **Pixel 4**
   - Select **API 30** or higher
   - Click **"Finish"**
3. Click **Run** button (green ▶️) or press `Shift + F10`
4. Select your emulator
5. Wait for app to install and launch

#### Option B: Using Physical Device
1. Enable **Developer Options** on your Android phone:
   - Go to Settings → About Phone
   - Tap **Build Number** 7 times
2. Enable **USB Debugging**:
   - Settings → Developer Options → USB Debugging
3. Connect phone via USB
4. Click **Run** button in Android Studio
5. Select your device

### Step 7: Test the App

#### Login as Student:
- Email: `student@college.edu`
- Password: `password123`

#### Login as Admin:
- Email: `admin@college.edu`
- Password: `password123`

**Note:** You need to create these users first! See Step 8.

### Step 8: Add Test Users (Important!)

#### Method A: Using Firebase Console (Easy)
1. Go to Firebase Console → **Authentication**
2. Click **"Add user"**
3. Add these users:
   - Email: `admin@college.edu`, Password: `password123`
   - Email: `student@college.edu`, Password: `password123`

4. Go to **Firestore Database**
5. Click **"Start collection"**
6. Collection ID: `users`
7. Add document with ID: (the UID from Authentication)
   ```
   email: admin@college.edu
   role: admin
   uid: (copy from Authentication)
   ```
8. Repeat for student user with `role: user`

#### Method B: Using Test Script (Advanced)
```cmd
# Run this in terminal:
node test_system_windows.js
```
This will create test users and sample data automatically.

---

## 🎯 Method 2: Using Command Line (Advanced Users)

### Complete Setup in Terminal:

```cmd
# 1. Navigate to project
cd SmartCollegeTransport

# 2. Install dependencies
install_dependencies.bat

# 3. Setup project
setup_windows.bat

# 4. Build Android app
build_android.bat

# 5. Install on device (device must be connected)
gradlew.bat installDebug
```

---

## 🔥 Method 3: Using Firebase Emulators (For Testing Without Internet)

### Step 1: Install Firebase CLI
```cmd
npm install -g firebase-tools
```

### Step 2: Login to Firebase
```cmd
firebase login
```

### Step 3: Initialize Firebase
```cmd
cd SmartCollegeTransport
firebase init
```
Select:
- Firestore
- Functions
- Realtime Database
- Emulators

### Step 4: Start Emulators
```cmd
start_emulators.bat
```
Or:
```cmd
firebase emulators:start
```

### Step 5: Access Emulator UI
Open browser: http://localhost:4000

---

## 🐛 Troubleshooting Common Issues

### Issue 1: "Node is not recognized"
**Solution:**
1. Reinstall Node.js
2. Make sure to check "Add to PATH" during installation
3. Restart your computer
4. Try again

### Issue 2: "Android SDK not found"
**Solution:**
1. Open Android Studio
2. Go to File → Settings → Appearance & Behavior → System Settings → Android SDK
3. Note the SDK location
4. Set environment variable:
   ```cmd
   setx ANDROID_HOME "C:\Users\YourName\AppData\Local\Android\Sdk"
   ```
5. Restart terminal

### Issue 3: "Gradle sync failed"
**Solution:**
1. In Android Studio: File → Invalidate Caches → Invalidate and Restart
2. Or run:
   ```cmd
   gradlew.bat clean
   gradlew.bat build
   ```

### Issue 4: "Firebase authentication failed"
**Solution:**
1. Make sure you created users in Firebase Console
2. Check that `google-services.json` is correct
3. Verify internet connection
4. Check Firebase project is active

### Issue 5: "Maps not showing"
**Solution:**
1. Verify Google Maps API key is correct
2. Make sure Maps SDK for Android is enabled
3. Check API key restrictions (should allow your app package name)
4. Wait a few minutes for API key to activate

### Issue 6: "App crashes on startup"
**Solution:**
1. Check Android Studio Logcat for errors
2. Verify `google-services.json` is in correct location
3. Make sure Firebase project is properly configured
4. Try: Build → Clean Project → Rebuild Project

---

## 📱 Testing the Features

### As a Student User:
1. **Login** with `student@college.edu`
2. **Select Route**: Choose "From" and "To" locations
3. **Search Buses**: Click "Search Buses" button
4. **View Results**: See available buses with times
5. **Track Bus**: Click on any bus to see live location

### As an Admin User:
1. **Login** with `admin@college.edu`
2. **View Routes**: See all existing routes
3. **Add Route**: Click + button, fill details, save
4. **Edit Route**: Click Edit on any route
5. **Delete Route**: Click Delete on any route
6. **View Alerts**: Click "Operations Alerts" button
7. **Filter Alerts**: Use dropdowns to filter by bus or type

---

## 🎯 Quick Reference Commands

### Build Commands:
```cmd
# Clean build
gradlew.bat clean

# Build debug APK
gradlew.bat assembleDebug

# Build release APK
gradlew.bat assembleRelease

# Install on device
gradlew.bat installDebug

# Run tests
gradlew.bat test
```

### Firebase Commands:
```cmd
# Login
firebase login

# Deploy everything
firebase deploy

# Deploy only functions
firebase deploy --only functions

# Deploy only rules
firebase deploy --only firestore:rules

# View logs
firebase functions:log
```

### Useful Scripts:
```cmd
# Setup everything
setup_windows.bat

# Build Android app
build_android.bat

# Deploy to Firebase
deploy_windows.bat

# Run tests
run_tests_windows.bat

# Start emulators
start_emulators.bat
```

---

## ✅ Success Checklist

Before running the app, make sure:
- [ ] Node.js is installed (`node --version` works)
- [ ] Android Studio is installed and configured
- [ ] Firebase project is created
- [ ] Authentication is enabled in Firebase
- [ ] Firestore Database is created
- [ ] Realtime Database is created
- [ ] `google-services.json` is downloaded and placed correctly
- [ ] Google Maps API key is added to AndroidManifest.xml
- [ ] Test users are created in Firebase Authentication
- [ ] User documents are created in Firestore
- [ ] Gradle sync completed successfully
- [ ] App builds without errors

---

## 🚀 You're Ready!

Once everything is set up:
1. **Run the app** from Android Studio
2. **Login** with test credentials
3. **Explore** all features
4. **Customize** for your college

**Need help? Check:**
- `WINDOWS_QUICK_START.md` - Quick setup guide
- `WINDOWS_SETUP.md` - Detailed Windows guide
- `TESTING_GUIDE.md` - Testing instructions
- `README.md` - Full documentation

**Happy tracking! 🚌📱✨**