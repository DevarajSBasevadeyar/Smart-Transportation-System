# 🗺️ Setting Up Google Maps API Key for Tracking

## What This Does
The Google Maps API key enables:
- ✅ Live bus tracking on maps
- ✅ Real-time GPS location display
- ✅ Route visualization
- ✅ Interactive map features

---

## 🚀 Quick Setup (10 minutes)

### Step 1: Get Google Maps API Key

1. **Go to Google Cloud Console:**
   - Open: https://console.cloud.google.com

2. **Create or Select Project:**
   - If you have a Firebase project, select it
   - Or click "New Project" to create one

3. **Enable Maps SDK:**
   - Click "APIs & Services" → "Library"
   - Search for: **"Maps SDK for Android"**
   - Click on it
   - Click **"Enable"** button

4. **Create API Key:**
   - Go to "APIs & Services" → "Credentials"
   - Click "Create Credentials" → "API Key"
   - Copy the API key (looks like: `AIzaSyABCDEFGHIJKLMNOPQRSTUVWXYZ1234567`)

5. **Restrict API Key (Important for Security):**
   - Click "Edit API key" (pencil icon)
   - Under "Application restrictions":
     - Select "Android apps"
     - Click "Add an item"
     - Package name: `com.college.smarttransport`
     - SHA-1 certificate fingerprint: (optional for now)
   - Under "API restrictions":
     - Select "Restrict key"
     - Check "Maps SDK for Android"
   - Click "Save"

---

### Step 2: Add API Key to Your Project

I'll add it to the AndroidManifest.xml file for you.

**Your API Key:** (You need to provide this)

Once you have the key, I'll update the file automatically.

---

## 📱 For Phone GPS Tracking

If you want to use your phone as a GPS tracker for buses:

### Option A: Use the App Itself
The app already has GPS tracking built-in! When you run the app:
1. It requests location permissions
2. Gets GPS coordinates from the phone
3. Sends them to Firebase Realtime Database
4. Other users can see the bus location in real-time

### Option B: Create a Separate Tracker App
I can create a simple GPS tracker app that:
1. Runs in the background
2. Continuously sends GPS coordinates
3. Updates bus location in Firebase
4. Works even when screen is off

---

## 🔧 What I Need From You

To set up tracking, please provide:

1. **Google Maps API Key** (from Step 1 above)
   - Format: `AIzaSy...` (long string)
   - I'll add it to the project automatically

2. **What type of tracking do you want?**
   - [ ] Just enable maps in the app (Google Maps API)
   - [ ] Use phone as GPS tracker for buses
   - [ ] Both

---

## ⚡ Quick Action

**If you already have a Google Maps API Key:**

Just tell me the key, and I'll add it to your project right now!

Example: "My API key is AIzaSyABCDEFGHIJKLMNOPQRSTUVWXYZ1234567"

**If you don't have one yet:**

Follow Step 1 above to get one (takes 5 minutes), then give it to me.

---

## 🎯 After Adding the API Key

Once I add your API key:
1. ✅ Maps will work in the app
2. ✅ Live tracking will be enabled
3. ✅ GPS coordinates will display
4. ✅ Bus locations will show on map

---

## 🆘 Need Help Getting the API Key?

I can guide you step-by-step:
1. Tell me if you have a Google account
2. I'll walk you through creating the API key
3. You copy and paste it here
4. I'll add it to your project

---

**Ready to add your API key? Just provide it and I'll set it up immediately!** 🗺️📱✨