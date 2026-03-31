# 🧪 Testing Guide - Smart College Transportation System

## Overview
This guide covers how to test all features of the Smart College Transportation System.

## 🚀 Quick Test Setup

### 1. Start Firebase Emulators (Recommended for Testing)
```bash
firebase emulators:start
```

### 2. Run Test Data Script
```bash
node test_system.js
```

### 3. Build and Run Android App
```bash
# In Android Studio
./gradlew assembleDebug
./gradlew installDebug
```

## 📱 Feature Testing

### Authentication Testing

#### Test Cases:
1. **Valid Login (Student)**
   - Email: `student@college.edu`
   - Password: `password123`
   - Expected: Navigate to User Dashboard

2. **Valid Login (Admin)**
   - Email: `admin@college.edu`
   - Password: `password123`
   - Expected: Navigate to Admin Dashboard

3. **Invalid Credentials**
   - Email: `wrong@email.com`
   - Password: `wrongpass`
   - Expected: Show error message

4. **Auto-login**
   - Login once, close app, reopen
   - Expected: Automatically navigate to appropriate dashboard

### User Dashboard Testing

#### Test Cases:
1. **Route Search**
   - Select "Main Gate" as From
   - Select "Library" as To
   - Tap "Search Buses"
   - Expected: Show Bus 01 with 9:30 AM schedule

2. **Empty Search**
   - Leave dropdowns empty
   - Tap "Search Buses"
   - Expected: Show validation error

3. **Same Source/Destination**
   - Select "Main Gate" for both From and To
   - Expected: Show error message

4. **Live Tracking**
   - Search for buses
   - Tap on a bus from the list
   - Expected: Open map with bus marker

### Admin Dashboard Testing

#### Test Cases:
1. **View Routes**
   - Login as admin
   - Expected: See list of all routes

2. **Add Route**
   - Tap FAB (+) button
   - Fill: Bus No: "04", From: "Cafeteria", To: "Sports Complex", Time: "2:00 PM"
   - Tap "Add"
   - Expected: Route added to list

3. **Edit Route**
   - Tap "Edit" on any route
   - Modify the time
   - Tap "Update"
   - Expected: Route updated in list

4. **Delete Route**
   - Tap "Delete" on any route
   - Confirm deletion
   - Expected: Route removed from list

5. **Operations Alerts**
   - Tap "Operations Alerts" button
   - Expected: Navigate to alerts screen

### Live Tracking Testing

#### Test Cases:
1. **Map Loading**
   - Select a bus for tracking
   - Expected: Google Map loads with default location

2. **Bus Marker**
   - With test_system.js running
   - Expected: See bus marker on map

3. **Real-time Updates**
   - Watch for 30 seconds
   - Expected: Bus marker position updates

4. **Location Permissions**
   - Grant location permission
   - Expected: Show user's current location

### Operations Alerts Testing

#### Test Cases:
1. **View All Alerts**
   - Navigate to Operations Alerts
   - Expected: See list of safety alerts

2. **Filter by Bus**
   - Select "Bus 01" from dropdown
   - Tap "Apply Filters"
   - Expected: Show only Bus 01 alerts

3. **Filter by Alert Type**
   - Select "Overspeeding" from dropdown
   - Tap "Apply Filters"
   - Expected: Show only overspeeding alerts

4. **Alert Details**
   - Tap on any alert
   - Expected: Show alert location on map

## 🚨 Safety Monitoring Testing

### Overspeeding Alert
```javascript
// In Firebase Realtime Database Console or test script
firebase.database().ref('live_bus_locations/01').update({
  speed: 55, // Above 40 km/h limit
  timestamp: Date.now()
});
```
**Expected**: Alert appears in Operations Alerts

### Route Deviation Alert
```javascript
// Move bus far from designated route
firebase.database().ref('live_bus_locations/02').update({
  lat: 23.8200, // Far from normal route
  lng: 90.4200,
  timestamp: Date.now()
});
```
**Expected**: Route deviation alert generated

### Prolonged Stop Alert
```javascript
// Keep bus at same location for >15 minutes
// This requires waiting or manipulating timestamps
firebase.database().ref('live_bus_locations/03').update({
  lat: 23.8083,
  lng: 90.4105,
  timestamp: Date.now() - (16 * 60 * 1000) // 16 minutes ago
});
```
**Expected**: Prolonged stop alert generated

## 🔧 Automated Testing Scripts

### Unit Tests
```bash
# Run Android unit tests
./gradlew test

# Run instrumented tests
./gradlew connectedAndroidTest
```

### Integration Tests
```bash
# Test Firebase Functions locally
cd functions
npm test
```

### End-to-End Tests
```bash
# Run full system test
node test_system.js
```

## 📊 Performance Testing

### Load Testing
1. **Multiple Users**: Test with 10+ concurrent users
2. **Data Volume**: Test with 100+ routes and alerts
3. **Real-time Updates**: Test with frequent location updates

### Memory Testing
1. **Long Sessions**: Keep app open for 1+ hours
2. **Map Usage**: Pan/zoom extensively on maps
3. **Background**: Test app behavior when backgrounded

## 🐛 Common Issues & Solutions

### Issue: Maps not loading
**Solution**: 
- Check Google Maps API key
- Verify API is enabled in Google Cloud Console
- Check network connectivity

### Issue: Authentication fails
**Solution**:
- Verify Firebase project configuration
- Check google-services.json file
- Ensure Authentication is enabled in Firebase Console

### Issue: No real-time updates
**Solution**:
- Check Firebase Realtime Database rules
- Verify internet connection
- Check if test_system.js is running

### Issue: Cloud Functions not triggering
**Solution**:
- Check Functions deployment status
- Verify database triggers are set up correctly
- Check Firebase Functions logs

## 📱 Device Testing

### Test on Multiple Devices
- **Android 8.0+**: Minimum supported version
- **Different Screen Sizes**: Phone and tablet
- **Different Manufacturers**: Samsung, Google, etc.

### Network Conditions
- **WiFi**: Test on stable WiFi
- **Mobile Data**: Test on 3G/4G/5G
- **Poor Connection**: Test with weak signal
- **Offline**: Test offline behavior

## 🎯 Test Scenarios

### Student Journey
1. Open app → Login as student
2. Search for route → Select bus
3. Track live location → Navigate back
4. Search different route → Logout

### Admin Journey
1. Open app → Login as admin
2. View routes → Add new route
3. Edit existing route → Delete route
4. Check operations alerts → View alert on map
5. Apply filters → Logout

### Safety Monitoring
1. Start bus simulation
2. Trigger overspeeding
3. Verify alert appears
4. Trigger route deviation
5. Verify alert appears
6. Check alert details on map

## 📈 Success Criteria

### Functional Requirements
- ✅ All user authentication works
- ✅ Route search returns correct results
- ✅ Live tracking shows real-time updates
- ✅ Admin can manage routes (CRUD)
- ✅ Safety alerts are generated correctly

### Performance Requirements
- ✅ App loads within 3 seconds
- ✅ Maps load within 5 seconds
- ✅ Real-time updates within 10 seconds
- ✅ No memory leaks during extended use

### Usability Requirements
- ✅ Intuitive navigation
- ✅ Clear error messages
- ✅ Responsive UI on all screen sizes
- ✅ Accessible to users with disabilities

## 📝 Test Reports

Document your test results:
- **Pass/Fail** for each test case
- **Screenshots** of issues
- **Performance metrics**
- **User feedback**

## 🚀 Ready for Production?

Before deploying to production:
- [ ] All tests pass
- [ ] Performance meets requirements
- [ ] Security review completed
- [ ] User acceptance testing done
- [ ] Documentation updated

**Happy Testing! 🧪✅**