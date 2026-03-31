# 🎯 START HERE - Your First Steps

## Welcome to Smart College Transportation System!

Follow these steps in order. Check each box as you complete it.

---

## 📦 Phase 1: Install Required Software (20 minutes)

### □ Step 1: Install Node.js
1. Visit: https://nodejs.org/
2. Download the **LTS version** (green button)
3. Run installer → Click "Next" through all steps
4. **Test it works:**
   - Open Command Prompt (search "cmd" in Windows)
   - Type: `node --version`
   - You should see: `v18.x.x` or similar
   - Type: `npm --version`
   - You should see: `9.x.x` or similar

### □ Step 2: Install Android Studio
1. Visit: https://developer.android.com/studio
2. Download Android Studio
3. Run installer → Follow setup wizard
4. When asked, install:
   - Android SDK
   - Android SDK Platform
   - Android Virtual Device
5. **This takes 10-15 minutes**

### □ Step 3: Verify Installation
- [ ] Node.js installed and working
- [ ] Android Studio installed
- [ ] Android SDK installed

---

## 🔥 Phase 2: Setup Firebase (10 minutes)

### □ Step 4: Create Firebase Project
1. Go to: https://console.firebase.google.com
2. Click **"Add project"**
3. Name it: `smart-college-transport`
4. Disable Google Analytics (optional)
5. Click **"Create project"**
6. Wait for project to be created

### □ Step 5: Enable Authentication
1. In Firebase Console, click **"Authentication"** in left menu
2. Click **"Get started"**
3. Click **"Email/Password"**
4. Toggle **"Enable"**
5. Click **"Save"**

### □ Step 6: Create Firestore Database
1. Click **"Firestore Database"** in left menu
2. Click **"Create database"**
3. Select **"Start in test mode"**
4. Choose your location (closest to you)
5. Click **"Enable"**

### □ Step 7: Create Realtime Database
1. Click **"Realtime Database"** in left menu
2. Click **"Create database"**
3. Select **"Start in test mode"**
4. Click **"Enable"**

### □ Step 8: Download Configuration
1. Click ⚙️ (gear icon) → **"Project settings"**
2. Scroll to **"Your apps"**
3. Click **Android icon** (</>)
4. Package name: `com.college.smarttransport`
5. App nickname: `Smart Transport`
6. Click **"Register app"**
7. **Download `google-services.json`**
8. Save it (you'll need it in Step 12)

### □ Step 9: Verify Firebase Setup
- [ ] Firebase project created
- [ ] Authentication enabled
- [ ] Firestore Database created
- [ ] Realtime Database created
- [ ] google-services.json downloaded

---

## 🗺️ Phase 3: Setup Google Maps (5 minutes)

### □ Step 10: Get Maps API Key
1. Go to: https://console.cloud.google.com
2. Select your Firebase project from dropdown
3. Click **"APIs & Services"** → **"Library"**
4. Search: `Maps SDK for Android`
5. Click on it → Click **"Enable"**
6. Go to **"Credentials"** (left menu)
7. Click **"Create Credentials"** → **"API Key"**
8. **Copy the API key** (save it somewhere)

### □ Step 11: Verify Maps Setup
- [ ] Maps SDK for Android enabled
- [ ] API Key created and copied

---

## 📱 Phase 4: Setup Android Project (10 minutes)

### □ Step 12: Open Project in Android Studio
1. Open **Android Studio**
2. Click **"Open"** (or File → Open)
3. Navigate to `SmartCollegeTransport` folder
4. Click **"OK"**
5. **Wait for Gradle sync** (bottom right corner)
   - This may take 5-10 minutes first time
   - You'll see "Gradle sync finished" when done

### □ Step 13: Add Firebase Configuration
1. In Android Studio, find `app` folder in left panel
2. Right-click `app` → Show in Explorer
3. **Copy** your downloaded `google-services.json` here
4. **Replace** the existing file

### □ Step 14: Add Google Maps API Key
1. In Android Studio, open: `app/src/main/AndroidManifest.xml`
2. Find line with: `YOUR_GOOGLE_MAPS_API_KEY`
3. Replace it with your actual API key from Step 10
4. Save file (Ctrl+S)

### □ Step 15: Verify Project Setup
- [ ] Project opened in Android Studio
- [ ] Gradle sync completed successfully
- [ ] google-services.json replaced
- [ ] Google Maps API key added

---

## 👥 Phase 5: Create Test Users (5 minutes)

### □ Step 16: Create Admin User
1. Go back to Firebase Console
2. Click **"Authentication"**
3. Click **"Add user"**
4. Email: `admin@college.edu`
5. Password: `password123`
6. Click **"Add user"**
7. **Copy the User UID** (long string like `abc123xyz...`)

### □ Step 17: Add Admin Role
1. Click **"Firestore Database"**
2. Click **"Start collection"**
3. Collection ID: `users`
4. Click **"Next"**
5. Document ID: **Paste the UID you copied**
6. Add fields:
   - Field: `email`, Type: string, Value: `admin@college.edu`
   - Field: `role`, Type: string, Value: `admin`
   - Field: `uid`, Type: string, Value: **paste UID again**
7. Click **"Save"**

### □ Step 18: Create Student User
1. Go to **"Authentication"** again
2. Click **"Add user"**
3. Email: `student@college.edu`
4. Password: `password123`
5. Click **"Add user"**
6. **Copy the User UID**

### □ Step 19: Add Student Role
1. Go to **"Firestore Database"**
2. Click on `users` collection
3. Click **"Add document"**
4. Document ID: **Paste student UID**
5. Add fields:
   - Field: `email`, Type: string, Value: `student@college.edu`
   - Field: `role`, Type: string, Value: `user`
   - Field: `uid`, Type: string, Value: **paste UID again**
6. Click **"Save"**

### □ Step 20: Verify Users Created
- [ ] Admin user created in Authentication
- [ ] Admin document created in Firestore
- [ ] Student user created in Authentication
- [ ] Student document created in Firestore

---

## 🚀 Phase 6: Run the App! (5 minutes)

### □ Step 21: Create Virtual Device (if needed)
1. In Android Studio, click **Device Manager** (phone icon on right)
2. If you have a device, skip to Step 22
3. Click **"Create device"**
4. Select **"Pixel 4"**
5. Click **"Next"**
6. Select **"R"** (API 30) or higher
7. Click **"Next"** → **"Finish"**

### □ Step 22: Run the App
1. Click green **Run** button (▶️) at top
2. Or press **Shift + F10**
3. Select your device/emulator
4. Click **"OK"**
5. **Wait for app to install** (1-2 minutes)

### □ Step 23: Test Login
1. App should open on your device/emulator
2. Try logging in:
   - Email: `student@college.edu`
   - Password: `password123`
3. You should see the User Dashboard!

### □ Step 24: Test Admin Login
1. Logout (if logged in)
2. Login with:
   - Email: `admin@college.edu`
   - Password: `password123`
3. You should see the Admin Dashboard!

---

## ✅ Success! You're Running!

### What You Can Do Now:

#### As Student:
- Search for bus routes
- View available buses
- Track buses in real-time

#### As Admin:
- Add new bus routes
- Edit existing routes
- Delete routes
- View safety alerts

---

## 🎯 Next Steps

### Add Sample Data:
```cmd
# Open Command Prompt in SmartCollegeTransport folder
node test_system_windows.js
```
This adds sample routes and simulates bus movement!

### Customize for Your College:
1. Add your actual bus routes
2. Add your bus stops
3. Update location coordinates
4. Customize colors and branding

---

## 🆘 Having Issues?

### App won't build?
- Check `HOW_TO_RUN.md` for detailed troubleshooting

### Can't login?
- Make sure you created users in Firebase Console
- Check that UIDs match in Authentication and Firestore

### Maps not showing?
- Verify API key is correct in AndroidManifest.xml
- Make sure Maps SDK is enabled in Google Cloud Console

### Need more help?
- Read `WINDOWS_QUICK_START.md`
- Check `WINDOWS_SETUP.md`
- Review `TESTING_GUIDE.md`

---

## 🎉 Congratulations!

You've successfully set up and run the Smart College Transportation System!

**Your app is now:**
- ✅ Connected to Firebase
- ✅ Using Google Maps
- ✅ Ready for real-time tracking
- ✅ Monitoring bus safety
- ✅ Managing routes

**Enjoy your smart transportation system! 🚌📱✨**