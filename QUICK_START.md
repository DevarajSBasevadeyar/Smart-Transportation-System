# 🚀 Quick Start Guide - Smart College Transportation System

## Prerequisites
- Android Studio (latest version)
- Node.js (v18 or higher)
- Firebase CLI
- Google Cloud account with Maps API enabled

## 1. Firebase Setup (5 minutes)

### Create Firebase Project
```bash
# Install Firebase CLI if not already installed
npm install -g firebase-tools

# Login to Firebase
firebase login

# Initialize Firebase in project directory
cd SmartCollegeTransport
firebase init
```

**Select these services:**
- ✅ Firestore
- ✅ Functions
- ✅ Realtime Database
- ✅ Authentication

### Enable Authentication
1. Go to Firebase Console → Authentication → Sign-in method
2. Enable **Email/Password** provider

## 2. Google Maps Setup (2 minutes)

### Get API Key
1. Go to [Google Cloud Console](https://console.cloud.google.com)
2. Enable **Maps SDK for Android**
3. Create API key and restrict it to Android apps

### Update AndroidManifest.xml
```xml
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="YOUR_ACTUAL_API_KEY_HERE" />
```

## 3. Deploy Backend (3 minutes)

```bash
# Deploy everything
./deploy.sh

# Or deploy manually:
firebase deploy --only firestore:rules,firestore:indexes
firebase deploy --only functions
firebase deploy --only database
```

## 4. Import Sample Data (2 minutes)

### Option A: Using Firebase Console
1. Go to Firestore Database
2. Import the collections from `sample_data.json`

### Option B: Using Admin SDK (Recommended)
```javascript
// Run this in Firebase Functions or Admin SDK
const admin = require('firebase-admin');
const sampleData = require('./sample_data.json');

// Import users
sampleData.users.forEach(user => {
  admin.firestore().collection('users').doc(user.uid).set(user);
});

// Import routes
sampleData.routes.forEach(route => {
  admin.firestore().collection('routes').add(route);
});
```

## 5. Test the App (5 minutes)

### Build and Run
1. Open project in Android Studio
2. Sync Gradle files
3. Run on device/emulator

### Test Credentials
- **Admin**: admin@college.edu / password123
- **Student**: student@college.edu / password123

## 6. Simulate Bus Movement (Optional)

Create a simple script to simulate bus GPS data:

```javascript
// simulate_bus.js
const admin = require('firebase-admin');
admin.initializeApp();

const db = admin.database();

function simulateBusMovement() {
  const buses = ['01', '02', '03'];
  
  buses.forEach(busId => {
    // Simulate random movement
    const lat = 23.8103 + (Math.random() - 0.5) * 0.01;
    const lng = 90.4125 + (Math.random() - 0.5) * 0.01;
    const speed = Math.random() * 60; // 0-60 km/h
    
    db.ref(`live_bus_locations/${busId}`).set({
      busId,
      lat,
      lng,
      timestamp: Date.now(),
      speed
    });
  });
}

// Update every 10 seconds
setInterval(simulateBusMovement, 10000);
```

## 🎯 What You Can Do Now

### As a Student:
1. **Login** with student credentials
2. **Search Routes** by selecting from/to locations
3. **View Available Buses** with schedules
4. **Track Live Location** on Google Maps

### As an Admin:
1. **Login** with admin credentials
2. **Manage Routes** (Add/Edit/Delete)
3. **Monitor Safety Alerts** in real-time
4. **View Alert Locations** on integrated map

## 🔧 Customization Options

### Add More Bus Routes
```kotlin
// In AdminDashboardActivity, add routes like:
Route(busNo = "04", from = "Cafeteria", to = "Sports Complex", time = "2:00 PM")
```

### Modify Safety Thresholds
```typescript
// In functions/src/index.ts
const SPEED_LIMIT = 50; // Change from 40 km/h
const ROUTE_DEVIATION_THRESHOLD = 150; // Change from 100m
const PROLONGED_STOP_THRESHOLD = 20; // Change from 15 minutes
```

### Add New Bus Stops
```json
{
  "name": "New Building",
  "lat": 23.8150,
  "lng": 90.4200
}
```

## 🐛 Troubleshooting

### Common Issues:

**1. Maps not loading**
- Check API key in AndroidManifest.xml
- Ensure Maps SDK is enabled in Google Cloud

**2. Authentication fails**
- Verify Firebase project configuration
- Check google-services.json is correct

**3. No bus data**
- Import sample data first
- Check Firestore security rules

**4. Cloud Functions not triggering**
- Verify functions are deployed
- Check Firebase Functions logs

## 📱 Testing Scenarios

### Test Safety Alerts:
1. **Overspeeding**: Set bus speed > 40 km/h in Realtime Database
2. **Route Deviation**: Move bus coordinates far from route path
3. **Prolonged Stop**: Keep bus at same location for >15 minutes

### Test User Flows:
1. **Student Journey**: Login → Search → Select Bus → Track
2. **Admin Journey**: Login → Manage Routes → Monitor Alerts

## 🚀 Production Deployment

### Before Going Live:
1. **Update Security Rules** for production
2. **Set up proper user management**
3. **Configure real GPS hardware**
4. **Set up monitoring and alerts**
5. **Test with real users**

## 📞 Support

If you encounter issues:
1. Check the logs in Firebase Console
2. Review the README.md for detailed documentation
3. Test with sample data first
4. Verify all API keys and configurations

**Happy tracking! 🚌📍**