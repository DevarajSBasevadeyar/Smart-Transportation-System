const express = require('express');
const cors = require('cors');
const app = express();
const PORT = 3000;

// Store bus locations in memory
const busLocations = new Map();

// Middleware
app.use(cors());
app.use(express.json());

// API endpoint for Android app to send location
app.post('/api/location/update', (req, res) => {
    const { busId, lat, lng, speed, timestamp } = req.body;
    
    if (!busId || !lat || !lng) {
        return res.status(400).json({ error: 'Missing required fields' });
    }
    
    busLocations.set(busId, {
        busId,
        lat: parseFloat(lat),
        lng: parseFloat(lng),
        speed: parseFloat(speed) || 0,
        timestamp: timestamp || Date.now(),
        lastUpdate: new Date().toISOString()
    });
    
    console.log(`📍 Location updated for ${busId}: ${lat}, ${lng} @ ${speed} km/h`);
    res.json({ success: true, message: 'Location updated' });
});

// API endpoint for web dashboard to get all locations
app.get('/api/location/all', (req, res) => {
    const locations = Array.from(busLocations.values());
    res.json({ buses: locations });
});

// API endpoint to get specific bus location
app.get('/api/location/:busId', (req, res) => {
    const { busId } = req.params;
    const location = busLocations.get(busId);
    
    if (location) {
        res.json(location);
    } else {
        res.status(404).json({ error: 'Bus not found' });
    }
});

// Health check
app.get('/api/health', (req, res) => {
    res.json({ 
        status: 'running', 
        activeBuses: busLocations.size,
        timestamp: new Date().toISOString()
    });
});

// Clean up old locations (older than 5 minutes)
setInterval(() => {
    const now = Date.now();
    for (const [busId, location] of busLocations.entries()) {
        if (now - location.timestamp > 5 * 60 * 1000) {
            console.log(`🗑️ Removing stale location for ${busId}`);
            busLocations.delete(busId);
        }
    }
}, 60000); // Check every minute

app.listen(PORT, () => {
    console.log('╔════════════════════════════════════════════════════╗');
    console.log('║  Smart College Transport - Location Server        ║');
    console.log('╚════════════════════════════════════════════════════╝');
    console.log(`\n🚀 Server running on http://localhost:${PORT}`);
    console.log(`\n📱 Android app should send location to:`);
    console.log(`   POST http://localhost:${PORT}/api/location/update`);
    console.log(`\n💻 Web dashboard should fetch from:`);
    console.log(`   GET http://localhost:${PORT}/api/location/all`);
    console.log(`\n✅ Ready to track buses!\n`);
});
