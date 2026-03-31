# ⚡ Quick Setup Checklist - Multi-Phone Tracking

## 🎯 Goal: Track driver's phone location on unlimited student phones

---

## ✅ STEP-BY-STEP (15 minutes total):

### 1️⃣ Enable Firebase Realtime Database (5 min)

- [ ] Go to https://console.firebase.google.com/
- [ ] Select project: **smart-college-transport**
- [ ] Click **"Realtime Database"** in left sidebar
- [ ] Click **"Create Database"**
- [ ] Choose location (any)
- [ ] Select **"Start in test mode"**
- [ ] Click **"Enable"**
- [ ] Copy database URL (looks like: `https://xxxxx.firebaseio.com/`)

### 2️⃣ Update google-services.json (2 min)

- [ ] In Firebase Console → Project Settings (gear icon)
- [ ] Scroll to "Your apps" section
- [ ] Click Android app
- [ ] Click **"Download google-services.json"**
- [ ] Replace file at: `SmartCollegeTransport/app/google-services.json`

### 3️⃣ Add Google Maps API Key (3 min)

- [ ] Go to https://console.cloud.google.com/
- [ ] Enable **"Maps SDK for Android"**
- [ ] Create API Key
- [ ] Copy the key
- [ ] Open: `SmartCollegeTransport/app/src/main/AndroidManifest.xml`
- [ ] Find: `android:value="YOUR_GOOGLE_MAPS_API_KEY_HERE"`
- [ ] Replace with your actual API key
- [ ] Save file

### 4️⃣ Build & Install App (5 min)

**In Android Studio:**
- [ ] Click **"Sync Project with Gradle Files"** (elephant icon)
- [ ] Wait for sync to complete
- [ ] Connect phone via USB
- [ ] Enable USB Debugging on phone
- [ ] Click **Run ▶️** button
- [ ] Select your phone
- [ ] Wait for installation

---

## 🧪 TEST IT NOW:

### Driver Phone:
```
1. Open app
2. Login: admin / admin123
3. Click "Start Driver Tracking"
4. Select any route
5. Click "Start Tracking"
6. Walk around with phone
```

### Student Phone(s):
```
1. Open app
2. Login: user / user123
3. Click on bus
4. Click "Track Live"
5. Watch bus marker move as driver moves!
```

---

## ✨ What You'll See:

**Driver Phone:**
- Your current GPS location
- Latitude/Longitude updating
- "Tracking Active" status
- Location sent to Firebase every 5 seconds

**Student Phones:**
- Map with bus marker
- Marker moves as driver moves
- Address updates automatically
- Distance and speed shown

---

## 🎉 SUCCESS INDICATORS:

✅ Driver sees their location updating
✅ Student sees bus marker on map
✅ Bus marker moves when driver walks
✅ Multiple student phones all see same location
✅ Updates happen in real-time (within 5 seconds)

---

## 🚨 Common Issues:

**"Map not loading"**
→ Add Google Maps API key to AndroidManifest.xml

**"Location not updating"**
→ Grant location permission on driver phone
→ Ensure internet connection on both phones

**"Firebase error"**
→ Download new google-services.json
→ Enable Realtime Database in Firebase Console

---

## 📱 Install on Multiple Phones:

**Option 1: USB Install (Each phone)**
- Connect phone → Enable USB Debugging → Click Run

**Option 2: Build APK (Install on all phones)**
- Build → Build Bundle(s) / APK(s) → Build APK(s)
- Find APK at: `app/build/outputs/apk/debug/app-debug.apk`
- Share APK file to all phones
- Install on each phone

---

## 🔥 Current Status:

✅ Code updated to use Firebase Realtime Database
✅ Supports unlimited phones tracking simultaneously
✅ Real-time updates (5 second intervals)
✅ Works anywhere with internet connection
✅ No laptop/server needed

⏳ **Waiting for:**
- Firebase Realtime Database setup
- google-services.json update
- Google Maps API key

---

**Once you complete the 4 steps above, your multi-phone tracking will work! 🚀**
