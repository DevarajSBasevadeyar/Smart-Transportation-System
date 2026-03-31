# SOURCE CODE - Smart College Transport System

This folder contains all the main programming files for easy viewing and reference.

## 📁 Files Overview

### 🔧 ESP32/Arduino Code
- **`esp32_gps_tracker.ino`** - Main ESP32 GPS tracker firmware (C++)
  - Connects to WiFi and GPS
  - Sends location data to Firebase every 5 seconds
  - Uses TinyGPS++ library for GPS parsing

### 🌐 Web Dashboard
- **`dashboard.html`** - Admin web dashboard (HTML/CSS)
  - Real-time bus tracking interface
  - Route and fleet management
  - Responsive design with Material Design styling

- **`dashboard_app.js`** - Dashboard JavaScript functionality
  - Real-time location updates
  - API communication with location server
  - Dynamic content loading

### 🖥️ Location Server
- **`location_server.js`** - Node.js server (JavaScript)
  - Receives location data from Android app
  - Serves data to web dashboard
  - In-memory storage with automatic cleanup

### 📱 Android App
- **`LoginActivity.kt`** - Android login screen (Kotlin)
  - User authentication with Firebase
  - Role-based navigation (Student/Driver/Admin)
  - Input validation and error handling

### ⚙️ Configuration Files
- **`android_build.gradle`** - Android app dependencies and build config
  - Firebase integration
  - Google Maps API
  - Kotlin coroutines support

- **`firestore_rules.txt`** - Firebase security rules
  - Role-based access control
  - Data protection and validation

## 🚀 How to Use These Files

### ESP32 Code
1. Open `esp32_gps_tracker.ino` in Arduino IDE
2. Update WiFi credentials and Firebase URL
3. Upload to ESP32 board

### Web Dashboard
1. Open `dashboard.html` in web browser
2. Ensure `dashboard_app.js` is in same folder
3. Start location server first for live tracking

### Location Server
1. Install Node.js
2. Run: `node location_server.js`
3. Server starts on http://localhost:3000

### Android App
1. Import project in Android Studio
2. Add `google-services.json` file
3. Update Google Maps API key
4. Build and install APK

## 📊 File Statistics
- **Total Files**: 7 main code files
- **Languages**: C++, HTML/CSS, JavaScript, Kotlin, Gradle
- **Lines of Code**: ~1000+ lines total
- **Platforms**: ESP32, Web, Android, Node.js

## 🔗 File Dependencies
```
esp32_gps_tracker.ino → Firebase Realtime Database
dashboard.html → dashboard_app.js → location_server.js
LoginActivity.kt → Firebase Auth → android_build.gradle
firestore_rules.txt → Firebase Firestore
```

## 📝 Notes
- All files are production-ready
- Comments included for easy understanding
- Error handling implemented
- Security best practices followed
- Scalable architecture design

---
**Created for easy code review and documentation purposes**