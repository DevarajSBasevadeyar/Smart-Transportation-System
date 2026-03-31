/**
 * GPS Tracker to Firebase Bridge
 * 
 * This script receives location data from hardware GPS trackers
 * and updates Firebase Realtime Database so students can track buses
 * 
 * Supports:
 * - Traccar API
 * - Direct HTTP webhooks
 * - Custom GPS protocols
 */

const admin = require('firebase-admin');
const express = require('express');
const axios = require('axios');

// Initialize Firebase Admin SDK
const serviceAccount = require('./serviceAccountKey.json');

admin.initializeApp({
  credential: admin.credential.cert(serviceAccount),
  databaseURL: 'https://smart-college-transport-default-rtdb.firebaseio.com'
});

const db = admin.database();
const app = express();
app.use(express.json());

// ============================================
// METHOD 1: Receive from Traccar
// ============================================

// Poll Traccar API every 5 seconds
function startTraccarPolling() {
  const TRACCAR_URL = 'http://localhost:8082/api/positions';
  const TRACCAR_USER = 'admin';
  const TRACCAR_PASS = 'admin';

  setInterval(async () => {
    try {
      const response = await axios.get(TRACCAR_URL, {
        auth: {
          username: TRACCAR_USER,
          password: TRACCAR_PASS
        }
      });

      const positions = response.data;
      
      for (const position of positions) {
        const busId = `KA-25-B${position.deviceId}`;
        
        await db.ref(`busLocations/${busId}`).set({
          busId: busId,
          lat: position.latitude,
          lng: position.longitude,
          speed: position.speed * 1.852, // knots to km/h
          timestamp: new Date(position.deviceTime).getTime()
        });
        
        console.log(`✅ Updated ${busId}: ${position.latitude}, ${position.longitude}`);
      }
    } catch (error) {
      console.error('❌ Traccar error:', error.message);
    }
  }, 5000);
}

// ============================================
// METHOD 2: Direct HTTP Webhook
// ============================================

// Endpoint for GPS trackers to POST location data
app.post('/api/location/update', async (req, res) => {
  try {
    const { deviceId, lat, lng, speed, timestamp } = req.body;
    
    if (!deviceId || !lat || !lng) {
      return res.status(400).json({ error: 'Missing required fields' });
    }
    
    const busId = `KA-25-B${deviceId}`;
    
    await db.ref(`busLocations/${busId}`).set({
      busId: busId,
      lat: parseFloat(lat),
      lng: parseFloat(lng),
      speed: parseFloat(speed) || 0,
      timestamp: timestamp || Date.now()
    });
    
    console.log(`✅ Updated ${busId}: ${lat}, ${lng}`);
    res.json({ success: true, busId: busId });
    
  } catch (error) {
    console.error('❌ Update error:', error.message);
    res.status(500).json({ error: error.message });
  }
});

// ============================================
// METHOD 3: GPS Protocol Parser (TCP)
// ============================================

const net = require('net');

function startGPSProtocolServer() {
  const GPS_PORT = 5001;
  
  const server = net.createServer((socket) => {
    console.log('📡 GPS tracker connected:', socket.remoteAddress);
    
    socket.on('data', async (data) => {
      try {
        // Parse GPS protocol (example for GT06 protocol)
        const parsed = parseGT06Protocol(data);
        
        if (parsed) {
          const busId = `KA-25-B${parsed.deviceId}`;
          
          await db.ref(`busLocations/${busId}`).set({
            busId: busId,
            lat: parsed.lat,
            lng: parsed.lng,
            speed: parsed.speed,
            timestamp: Date.now()
          });
          
          console.log(`✅ Updated ${busId}: ${parsed.lat}, ${parsed.lng}`);
        }
      } catch (error) {
        console.error('❌ Parse error:', error.message);
      }
    });
    
    socket.on('end', () => {
      console.log('📡 GPS tracker disconnected');
    });
  });
  
  server.listen(GPS_PORT, () => {
    console.log(`🚀 GPS Protocol Server listening on port ${GPS_PORT}`);
  });
}

// Simple GT06 protocol parser (customize for your tracker)
function parseGT06Protocol(buffer) {
  // This is a simplified example
  // Actual implementation depends on your GPS tracker protocol
  try {
    // Parse buffer according to your tracker's protocol
    // Return { deviceId, lat, lng, speed }
    return null; // Implement based on your tracker
  } catch (error) {
    return null;
  }
}

// ============================================
// Health Check Endpoint
// ============================================

app.get('/health', (req, res) => {
  res.json({ 
    status: 'ok', 
    timestamp: Date.now(),
    firebase: 'connected'
  });
});

// ============================================
// Test Endpoint (for development)
// ============================================

app.get('/test/:busId', async (req, res) => {
  try {
    const busId = req.params.busId;
    
    // Simulate GPS location (Dharwad, Karnataka)
    const testLocation = {
      busId: busId,
      lat: 15.3647 + (Math.random() * 0.01),
      lng: 75.1240 + (Math.random() * 0.01),
      speed: 30 + (Math.random() * 20),
      timestamp: Date.now()
    };
    
    await db.ref(`busLocations/${busId}`).set(testLocation);
    
    res.json({ success: true, location: testLocation });
  } catch (error) {
    res.status(500).json({ error: error.message });
  }
});

// ============================================
// Start Server
// ============================================

const PORT = process.env.PORT || 3000;

app.listen(PORT, () => {
  console.log(`🚀 GPS Bridge Server running on port ${PORT}`);
  console.log(`📡 Webhook endpoint: http://localhost:${PORT}/api/location/update`);
  console.log(`🏥 Health check: http://localhost:${PORT}/health`);
  console.log(`🧪 Test endpoint: http://localhost:${PORT}/test/KA-25-B101`);
  
  // Uncomment the method you want to use:
  
  // Method 1: Poll Traccar
  // startTraccarPolling();
  
  // Method 3: GPS Protocol Server
  // startGPSProtocolServer();
});

// ============================================
// Usage Examples
// ============================================

/*

METHOD 1: Using Traccar
-----------------------
1. Install Traccar: docker run -d -p 8082:8082 traccar/traccar
2. Configure GPS tracker to send to Traccar
3. Uncomment startTraccarPolling() above
4. Run: node gps-tracker-bridge.js


METHOD 2: Direct HTTP Webhook
------------------------------
1. Configure GPS tracker webhook:
   URL: http://your-server:3000/api/location/update
   Method: POST
   Body: {"deviceId": "101", "lat": 15.3647, "lng": 75.1240, "speed": 45}
2. Run: node gps-tracker-bridge.js


METHOD 3: GPS Protocol (TCP)
-----------------------------
1. Configure GPS tracker:
   Server: your-server-ip
   Port: 5001
   Protocol: GT06 (or your tracker's protocol)
2. Implement parseGT06Protocol() for your tracker
3. Uncomment startGPSProtocolServer() above
4. Run: node gps-tracker-bridge.js


TESTING:
--------
# Test with curl
curl -X POST http://localhost:3000/api/location/update \
  -H "Content-Type: application/json" \
  -d '{"deviceId": "101", "lat": 15.3647, "lng": 75.1240, "speed": 45}'

# Test with browser
http://localhost:3000/test/KA-25-B101

*/
