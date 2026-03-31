// Test Script for Smart College Transportation System - Windows Compatible
// Run with: node test_system_windows.js

const admin = require('firebase-admin');
const path = require('path');
const fs = require('fs');

console.log('🚌 Smart College Transport System - Windows Test Suite');
console.log('=====================================================');

// Check if service account key exists
const serviceAccountPaths = [
    './serviceAccountKey.json',
    './functions/serviceAccountKey.json',
    './config/serviceAccountKey.json'
];

let serviceAccountPath = null;
for (const path of serviceAccountPaths) {
    if (fs.existsSync(path)) {
        serviceAccountPath = path;
        break;
    }
}

if (!serviceAccountPath) {
    console.log('⚠️  Service account key not found. Using default credentials...');
    console.log('📝 To use a service account key:');
    console.log('   1. Download from Firebase Console → Project Settings → Service Accounts');
    console.log('   2. Save as serviceAccountKey.json in project root');
    console.log('   3. Restart this script');
    console.log('');
}

// Initialize Firebase Admin
try {
    if (serviceAccountPath) {
        const serviceAccount = require(serviceAccountPath);
        admin.initializeApp({
            credential: admin.credential.cert(serviceAccount),
            databaseURL: 'https://your-project-id-default-rtdb.firebaseio.com' // Update this
        });
        console.log('✅ Firebase initialized with service account');
    } else {
        // Try to initialize with default credentials (for emulator)
        admin.initializeApp({
            databaseURL: 'http://localhost:9000' // Emulator URL
        });
        console.log('✅ Firebase initialized with emulator');
    }
} catch (error) {
    console.log('❌ Firebase initialization failed:', error.message);
    console.log('');
    console.log('🔧 Troubleshooting:');
    console.log('1. Make sure Firebase emulators are running: firebase emulators:start');
    console.log('2. Or provide a valid service account key');
    console.log('3. Update the databaseURL in this script');
    process.exit(1);
}

const db = admin.firestore();
const rtdb = admin.database();

// Sample data for testing
const testData = {
    users: [
        { uid: 'admin123', email: 'admin@college.edu', role: 'admin' },
        { uid: 'student123', email: 'student@college.edu', role: 'user' },
        { uid: 'student456', email: 'student2@college.edu', role: 'user' }
    ],
    routes: [
        { busNo: '01', from: 'Main Gate', to: 'Library', time: '9:30 AM' },
        { busNo: '01', from: 'Library', to: 'Main Gate', time: '10:30 AM' },
        { busNo: '02', from: 'Main Gate', to: 'Engineering Block', time: '9:00 AM' },
        { busNo: '02', from: 'Engineering Block', to: 'Main Gate', time: '10:00 AM' },
        { busNo: '03', from: 'Hostel', to: 'Academic Block', time: '8:30 AM' },
        { busNo: '03', from: 'Academic Block', to: 'Hostel', time: '5:30 PM' }
    ],
    busStops: [
        { name: 'Main Gate', lat: 23.8103, lng: 90.4125 },
        { name: 'Library', lat: 23.8113, lng: 90.4135 },
        { name: 'Engineering Block', lat: 23.8093, lng: 90.4115 },
        { name: 'Academic Block', lat: 23.8123, lng: 90.4145 },
        { name: 'Hostel', lat: 23.8083, lng: 90.4105 },
        { name: 'Cafeteria', lat: 23.8073, lng: 90.4095 }
    ],
    routeGeofences: [
        {
            routeId: '01',
            name: 'Main Gate to Library Route',
            pathCoords: [
                { lat: 23.8103, lng: 90.4125 },
                { lat: 23.8108, lng: 90.4130 },
                { lat: 23.8113, lng: 90.4135 }
            ]
        },
        {
            routeId: '02',
            name: 'Main Gate to Engineering Block Route',
            pathCoords: [
                { lat: 23.8103, lng: 90.4125 },
                { lat: 23.8098, lng: 90.4120 },
                { lat: 23.8093, lng: 90.4115 }
            ]
        }
    ]
};

async function setupTestData() {
    console.log('🚀 Setting up test data...');
    
    try {
        // Add users
        console.log('👥 Adding users...');
        for (const user of testData.users) {
            await db.collection('users').doc(user.uid).set(user);
            console.log(`   ✅ Added user: ${user.email} (${user.role})`);
        }
        
        // Add routes
        console.log('🚌 Adding routes...');
        for (const route of testData.routes) {
            await db.collection('routes').add(route);
            console.log(`   ✅ Added route: Bus ${route.busNo} (${route.from} → ${route.to})`);
        }
        
        // Add bus stops
        console.log('🚏 Adding bus stops...');
        for (const stop of testData.busStops) {
            await db.collection('bus_stops').add(stop);
            console.log(`   ✅ Added bus stop: ${stop.name}`);
        }
        
        // Add route geofences
        console.log('🗺️  Adding route geofences...');
        for (const geofence of testData.routeGeofences) {
            await db.collection('route_geofences').add(geofence);
            console.log(`   ✅ Added geofence: ${geofence.name}`);
        }
        
        console.log('🎉 Test data setup complete!');
        return true;
    } catch (error) {
        console.error('❌ Error setting up test data:', error.message);
        return false;
    }
}

function simulateBusMovement() {
    console.log('🚌 Starting bus movement simulation...');
    console.log('   📍 Updating bus locations every 5 seconds');
    
    const buses = ['01', '02', '03'];
    const baseLocations = {
        '01': { lat: 23.8103, lng: 90.4125, name: 'Main Gate' },
        '02': { lat: 23.8093, lng: 90.4115, name: 'Engineering Block' },
        '03': { lat: 23.8083, lng: 90.4105, name: 'Hostel' }
    };
    
    let updateCount = 0;
    
    const interval = setInterval(() => {
        buses.forEach(busId => {
            const base = baseLocations[busId];
            
            // Add some realistic movement patterns
            const time = Date.now() / 1000;
            const lat = base.lat + Math.sin(time / 100) * 0.001 + (Math.random() - 0.5) * 0.0005;
            const lng = base.lng + Math.cos(time / 100) * 0.001 + (Math.random() - 0.5) * 0.0005;
            const speed = 15 + Math.sin(time / 50) * 15 + Math.random() * 10; // 10-40 km/h normally
            
            const locationData = {
                busId,
                lat,
                lng,
                timestamp: Date.now(),
                speed: Math.max(0, speed)
            };
            
            rtdb.ref(`live_bus_locations/${busId}`).set(locationData);
            console.log(`   📍 Bus ${busId}: ${lat.toFixed(4)}, ${lng.toFixed(4)} @ ${speed.toFixed(1)} km/h`);
        });
        
        updateCount++;
        if (updateCount % 12 === 0) { // Every minute
            console.log(`   ⏰ ${updateCount} updates sent (${Math.floor(updateCount / 12)} minutes)`);
        }
    }, 5000); // Update every 5 seconds
    
    return interval;
}

function simulateAlerts() {
    console.log('⚠️  Setting up safety alert simulations...');
    
    const alerts = [
        {
            delay: 15000, // 15 seconds
            action: () => {
                rtdb.ref('live_bus_locations/01').update({
                    speed: 55, // Over 40 km/h limit
                    timestamp: Date.now()
                });
                console.log('   🚨 Simulated OVERSPEEDING for Bus 01 (55 km/h)');
            }
        },
        {
            delay: 30000, // 30 seconds
            action: () => {
                rtdb.ref('live_bus_locations/02').update({
                    lat: 23.8200, // Far from normal route
                    lng: 90.4200,
                    timestamp: Date.now()
                });
                console.log('   🚨 Simulated ROUTE DEVIATION for Bus 02');
            }
        },
        {
            delay: 45000, // 45 seconds
            action: () => {
                rtdb.ref('live_bus_locations/03').update({
                    speed: 0, // Stopped
                    timestamp: Date.now() - (16 * 60 * 1000) // 16 minutes ago
                });
                console.log('   🚨 Simulated PROLONGED STOP for Bus 03');
            }
        },
        {
            delay: 60000, // 1 minute
            action: () => {
                rtdb.ref('live_bus_locations/01').update({
                    speed: 65, // Very high speed
                    timestamp: Date.now()
                });
                console.log('   🚨 Simulated SEVERE OVERSPEEDING for Bus 01 (65 km/h)');
            }
        }
    ];
    
    alerts.forEach(alert => {
        setTimeout(alert.action, alert.delay);
    });
}

async function runTests() {
    console.log('🧪 Starting Smart College Transport System Tests');
    console.log('');
    
    // Setup test data
    const setupSuccess = await setupTestData();
    if (!setupSuccess) {
        console.log('❌ Test data setup failed. Exiting...');
        process.exit(1);
    }
    
    console.log('');
    console.log('📱 You can now test the Android app:');
    console.log('   👤 Admin Login:   admin@college.edu / password123');
    console.log('   👤 Student Login: student@college.edu / password123');
    console.log('');
    console.log('🔧 Available test features:');
    console.log('   • Route search and bus listing');
    console.log('   • Live GPS tracking');
    console.log('   • Admin route management');
    console.log('   • Safety alert monitoring');
    console.log('');
    
    // Start simulations
    const movementInterval = simulateBusMovement();
    simulateAlerts();
    
    console.log('🔄 Simulations running...');
    console.log('   Press Ctrl+C to stop');
    console.log('');
    
    // Handle graceful shutdown
    process.on('SIGINT', () => {
        console.log('');
        console.log('👋 Stopping simulations...');
        clearInterval(movementInterval);
        console.log('✅ Cleanup complete');
        process.exit(0);
    });
    
    // Keep the process running
    process.stdin.resume();
}

// Add some Windows-specific helpers
function checkWindowsEnvironment() {
    console.log('🪟 Windows Environment Check:');
    console.log(`   OS: ${process.platform}`);
    console.log(`   Node.js: ${process.version}`);
    console.log(`   Working Directory: ${process.cwd()}`);
    
    // Check for common Windows issues
    if (process.platform === 'win32') {
        console.log('   ✅ Running on Windows');
        
        // Check if running in PowerShell or CMD
        if (process.env.PSModulePath) {
            console.log('   ✅ Running in PowerShell');
        } else {
            console.log('   ✅ Running in Command Prompt');
        }
    }
    console.log('');
}

// Run environment check first
checkWindowsEnvironment();

// Run the tests
runTests().catch(error => {
    console.error('❌ Test execution failed:', error.message);
    console.log('');
    console.log('🔧 Troubleshooting tips:');
    console.log('1. Make sure Firebase emulators are running');
    console.log('2. Check your internet connection');
    console.log('3. Verify Firebase project configuration');
    console.log('4. Try running: npm install firebase-admin');
    process.exit(1);
});