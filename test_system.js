// Test Script for Smart College Transportation System
// Run with: node test_system.js

const admin = require('firebase-admin');

// Initialize Firebase Admin (you'll need to add your service account key)
// Download from Firebase Console → Project Settings → Service Accounts
const serviceAccount = require('./path/to/serviceAccountKey.json');

admin.initializeApp({
  credential: admin.credential.cert(serviceAccount),
  databaseURL: 'https://your-project-id-default-rtdb.firebaseio.com'
});

const db = admin.firestore();
const rtdb = admin.database();

// Sample data for testing
const testData = {
  users: [
    { uid: 'admin123', email: 'admin@college.edu', role: 'admin' },
    { uid: 'student123', email: 'student@college.edu', role: 'user' }
  ],
  routes: [
    { busNo: '01', from: 'Main Gate', to: 'Library', time: '9:30 AM' },
    { busNo: '02', from: 'Main Gate', to: 'Engineering Block', time: '9:00 AM' },
    { busNo: '03', from: 'Hostel', to: 'Academic Block', time: '8:30 AM' }
  ],
  busStops: [
    { name: 'Main Gate', lat: 23.8103, lng: 90.4125 },
    { name: 'Library', lat: 23.8113, lng: 90.4135 },
    { name: 'Engineering Block', lat: 23.8093, lng: 90.4115 }
  ]
};

async function setupTestData() {
  console.log('🚀 Setting up test data...');
  
  try {
    // Add users
    for (const user of testData.users) {
      await db.collection('users').doc(user.uid).set(user);
      console.log(`✅ Added user: ${user.email}`);
    }
    
    // Add routes
    for (const route of testData.routes) {
      await db.collection('routes').add(route);
      console.log(`✅ Added route: Bus ${route.busNo} (${route.from} → ${route.to})`);
    }
    
    // Add bus stops
    for (const stop of testData.busStops) {
      await db.collection('bus_stops').add(stop);
      console.log(`✅ Added bus stop: ${stop.name}`);
    }
    
    console.log('🎉 Test data setup complete!');
  } catch (error) {
    console.error('❌ Error setting up test data:', error);
  }
}

function simulateBusMovement() {
  console.log('🚌 Starting bus movement simulation...');
  
  const buses = ['01', '02', '03'];
  const baseLocations = {
    '01': { lat: 23.8103, lng: 90.4125 },
    '02': { lat: 23.8093, lng: 90.4115 },
    '03': { lat: 23.8083, lng: 90.4105 }
  };
  
  setInterval(() => {
    buses.forEach(busId => {
      const base = baseLocations[busId];
      
      // Add some random movement
      const lat = base.lat + (Math.random() - 0.5) * 0.002;
      const lng = base.lng + (Math.random() - 0.5) * 0.002;
      const speed = Math.random() * 50; // 0-50 km/h
      
      const locationData = {
        busId,
        lat,
        lng,
        timestamp: Date.now(),
        speed
      };
      
      rtdb.ref(`live_bus_locations/${busId}`).set(locationData);
      console.log(`📍 Updated Bus ${busId}: ${lat.toFixed(4)}, ${lng.toFixed(4)} @ ${speed.toFixed(1)} km/h`);
    });
  }, 5000); // Update every 5 seconds
}

function simulateAlerts() {
  console.log('⚠️ Simulating safety alerts...');
  
  setTimeout(() => {
    // Simulate overspeeding
    rtdb.ref('live_bus_locations/01').update({
      speed: 55, // Over 40 km/h limit
      timestamp: Date.now()
    });
    console.log('🚨 Simulated overspeeding for Bus 01');
  }, 10000);
  
  setTimeout(() => {
    // Simulate route deviation
    rtdb.ref('live_bus_locations/02').update({
      lat: 23.8200, // Far from normal route
      lng: 90.4200,
      timestamp: Date.now()
    });
    console.log('🚨 Simulated route deviation for Bus 02');
  }, 20000);
}

async function runTests() {
  console.log('🧪 Starting Smart College Transport System Tests\n');
  
  // Setup test data
  await setupTestData();
  
  console.log('\n📱 You can now:');
  console.log('1. Open the Android app');
  console.log('2. Login with: admin@college.edu / password123 (admin)');
  console.log('3. Or login with: student@college.edu / password123 (student)');
  console.log('4. Test the features!\n');
  
  // Start simulations
  simulateBusMovement();
  simulateAlerts();
  
  console.log('🔄 Simulations running... Press Ctrl+C to stop');
}

// Handle graceful shutdown
process.on('SIGINT', () => {
  console.log('\n👋 Stopping simulations...');
  process.exit(0);
});

// Run the tests
runTests().catch(console.error);