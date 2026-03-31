# 🚌 Track Your Phone's Live Location - Simple Guide

## What You'll Do:
Use TWO phones (or one phone + emulator) to test live GPS tracking as you move around.

---

## 📱 SETUP (One-Time Only)

### Step 1: Install the App on Your Phone
1. Open Android Studio
2. Connect your phone via USB cable
3. Enable USB Debugging on your phone:
   - Go to Settings → About Phone
   - Tap "Build Number" 7 times (Developer mode enabled)
   - Go back → Developer Options → Enable "USB Debugging"
4. In Android Studio, click the green ▶️ Run button
5. Select your phone from the device list
6. Wait for the app to install

### Step 2: Get Google Maps API Key
1. Go to: https://console.cloud.google.com/
2. Create a new project or select existing one
3. Enable "Maps SDK for Android"
4. Create API Key (Credentials → Create Credentials → API Key)
5. Copy the API key

### Step 3: Add API Key to App
1. Open: `SmartCollegeTransport/app/src/main/AndroidManifest.xml`
2. Find this line:
   ```xml
   android:value="YOUR_GOOGLE_MAPS_API_KEY_HERE"
   ```
3. Replace `YOUR_GOOGLE_MAPS_API_KEY_HERE` with your actual API key
4. Save the file
5. Rebuild and reinstall the app

---

## 🎯 HOW TO TEST LIVE TRACKING

### Option A: Using 2 Real Phones (BEST METHOD)

**Phone 1 - Driver (Bus)**
1. Open the app
2. Login with: `admin` / `admin123`
3. Click "Start Driver Tracking"
4. Select any bus route (e.g., "Route 1")
5. Click "Start Tracking"
6. **Walk around with this phone** - it will send your GPS location every 5 seconds

**Phone 2 - Student (Tracking)**
1. Open the app
2. Login with: `user` / `user123`
3. Click on any bus from the list
4. Click "Track Live"
5. **You'll see Phone 1's location on the map updating in real-time!**
6. The map will show the bus marker moving as Phone 1 moves

---

### Option B: Using 1 Phone + Emulator

**Your Phone - Driver (Bus)**
1. Open the app
2. Login with: `admin` / `admin123`
3. Click "Start Driver Tracking"
4. Select any route
5. Click "Start Tracking"
6. **Walk around with your phone**

**Laptop Emulator - Student (Tracking)**
1. In Android Studio, run the app on emulator
2. Login with: `user` / `user123`
3. Click on the bus
4. Click "Track Live"
5. Watch your phone's location appear on the emulator's map

---

## ✅ What You Should See:

### On Driver Phone:
- Map showing your current location
- Blue marker at your position
- Address updating as you move
- "Tracking Active" status

### On Student Phone/Emulator:
- Map showing the bus location
- Red bus marker
- Marker moves as driver moves
- Distance and ETA updating
- Address of bus location

---

## 🚶 Testing Tips:

1. **Walk Outside**: GPS works best outdoors with clear sky view
2. **Wait 10-15 seconds**: Initial GPS lock takes time
3. **Keep Driver App Open**: Don't minimize or close it
4. **Check Permissions**: Allow location access when prompted
5. **Internet Required**: Both devices need internet (WiFi or mobile data)

---

## 🔧 Troubleshooting:

**Map Not Loading?**
- Check if you added the Google Maps API key correctly
- Verify internet connection
- Restart the app

**Location Not Updating?**
- Grant location permissions (Settings → Apps → Smart Transport → Permissions)
- Enable GPS/Location services on your phone
- Go outside for better GPS signal

**Bus Not Showing on Student App?**
- Make sure Driver started tracking first
- Check both phones have internet
- Wait 5-10 seconds for first location update

---

## 🎉 Success Indicators:

✅ Driver phone shows your current address
✅ Student phone shows bus marker on map
✅ Bus marker moves when driver moves
✅ Distance/ETA updates automatically
✅ Map follows the bus location

---

## 📍 Current System Status:

- ✅ GPS tracking implemented
- ✅ Real-time location sharing via Firebase
- ✅ Google Maps integration
- ✅ 20 pre-loaded bus routes
- ✅ Driver and Student modes working
- ✅ Location updates every 5 seconds
- ❌ Web dashboard (not needed for phone tracking)

---

## Next Steps After Testing:

Once you confirm live tracking works:
1. Add more bus routes if needed
2. Customize update intervals
3. Add notifications for bus arrival
4. Implement route optimization
5. Add driver authentication

---

**Ready to test? Install the app on your phone and start walking! 🚶📱**
