// Check authentication
if (!localStorage.getItem('loggedIn')) {
    window.location.href = 'login.html';
}

// Display user info
document.getElementById('userName').textContent = localStorage.getItem('username') || 'User';
document.getElementById('userRole').textContent = (localStorage.getItem('userRole') || 'user').toUpperCase();

// Logout function
function logout() {
    localStorage.clear();
    window.location.href = 'login.html';
}

// Navigation
function showPage(pageId) {
    // Hide all pages
    document.querySelectorAll('.page').forEach(page => {
        page.classList.remove('active');
    });
    
    // Remove active from all nav items
    document.querySelectorAll('.nav-item').forEach(item => {
        item.classList.remove('active');
    });
    
    // Show selected page
    document.getElementById(pageId).classList.add('active');
    
    // Add active to clicked nav item
    event.target.classList.add('active');
    
    // Load page-specific data
    if (pageId === 'tracking') {
        initMap();
    } else if (pageId === 'routes') {
        loadRoutes();
    } else if (pageId === 'buses') {
        loadBuses();
    }
}

// Routes data (matching Android app)
const routes = [
    { id: 1, from: "AGM College Varur", to: "Hubli BRTS Stand", distance: "28 km", duration: "45 min" },
    { id: 2, from: "AGM College Varur", to: "Dharwad Old Bus Stand", distance: "32 km", duration: "50 min" },
    { id: 3, from: "AGM College Varur", to: "Hubli Railway Station", distance: "30 km", duration: "48 min" },
    { id: 4, from: "AGM College Varur", to: "Dharwad Railway Station", distance: "35 km", duration: "55 min" },
    { id: 5, from: "AGM College Varur", to: "Unkal Lake", distance: "25 km", duration: "40 min" },
    { id: 6, from: "AGM College Varur", to: "Vidyanagar", distance: "33 km", duration: "52 min" },
    { id: 7, from: "AGM College Varur", to: "Navanagar", distance: "27 km", duration: "43 min" },
    { id: 8, from: "AGM College Varur", to: "Gokul Road", distance: "29 km", duration: "46 min" },
    { id: 9, from: "AGM College Varur", to: "Keshwapur", distance: "26 km", duration: "42 min" },
    { id: 10, from: "AGM College Varur", to: "Lingarajnagar", distance: "24 km", duration: "38 min" },
    { id: 11, from: "AGM College Varur", to: "Toll Naka", distance: "22 km", duration: "35 min" },
    { id: 12, from: "AGM College Varur", to: "Rani Chennamma Circle", distance: "31 km", duration: "49 min" },
    { id: 13, from: "AGM College Varur", to: "Sai Nagar", distance: "28 km", duration: "44 min" },
    { id: 14, from: "AGM College Varur", to: "Hosur Cross", distance: "20 km", duration: "32 min" },
    { id: 15, from: "AGM College Varur", to: "Amargol", distance: "18 km", duration: "28 min" },
    { id: 16, from: "AGM College Varur", to: "Deshpande Nagar", distance: "34 km", duration: "53 min" },
    { id: 17, from: "AGM College Varur", to: "Sattur", distance: "15 km", duration: "25 min" },
    { id: 18, from: "AGM College Varur", to: "Rayapur", distance: "12 km", duration: "20 min" },
    { id: 19, from: "AGM College Varur", to: "Gadag Road", distance: "10 km", duration: "18 min" },
    { id: 20, from: "AGM College Varur", to: "Alnavar Road", distance: "8 km", duration: "15 min" }
];

// Load routes table
function loadRoutes() {
    const tbody = document.querySelector('#routesTable tbody');
    tbody.innerHTML = routes.map(route => `
        <tr>
            <td>Route ${route.id}</td>
            <td>${route.from}</td>
            <td>${route.to}</td>
            <td>${route.distance}</td>
            <td>${route.duration}</td>
        </tr>
    `).join('');
}

// Load buses table
function loadBuses() {
    const tbody = document.querySelector('#busesTable tbody');
    const buses = [];
    
    for (let i = 1; i <= 20; i++) {
        buses.push({
            busNo: `KA-25-B${100 + i}`,
            route: routes[i - 1].to,
            driver: `Driver ${i}`,
            status: Math.random() > 0.7 ? 'active' : 'inactive',
            lastUpdate: Math.random() > 0.5 ? 'Just now' : `${Math.floor(Math.random() * 30) + 1}m ago`
        });
    }
    
    tbody.innerHTML = buses.map(bus => `
        <tr>
            <td><strong>${bus.busNo}</strong></td>
            <td>${bus.route}</td>
            <td>${bus.driver}</td>
            <td><span class="badge ${bus.status}">${bus.status.toUpperCase()}</span></td>
            <td>${bus.lastUpdate}</td>
        </tr>
    `).join('');
    
    // Update active buses count
    const activeCount = buses.filter(b => b.status === 'active').length;
    document.getElementById('activeBuses').textContent = activeCount;
}

// Map functionality
let map;
let markers = {};

function initMap() {
    const mapContainer = document.getElementById('mapContainer');
    
    // Simple text-based tracking (no Google Maps API needed)
    mapContainer.innerHTML = `
        <div style="padding: 20px; background: #f5f5f5; height: 100%; overflow-y: auto;">
            <h3 style="margin-bottom: 20px; color: #333;">Active Bus Locations</h3>
            <div id="busLocations"></div>
        </div>
    `;
    
    updateBusLocations();
    setInterval(updateBusLocations, 5000);
}

async function updateBusLocations() {
    const container = document.getElementById('busLocations');
    if (!container) return;
    
    try {
        // Fetch real GPS data from server
        const response = await fetch('http://localhost:3000/api/location/all');
        const data = await response.json();
        
        if (data.buses && data.buses.length > 0) {
            // Display real GPS tracked buses
            container.innerHTML = data.buses.map(bus => `
                <div style="background: white; padding: 20px; margin-bottom: 15px; border-radius: 8px; border-left: 4px solid #4CAF50;">
                    <div style="display: flex; justify-content: space-between; align-items: start;">
                        <div>
                            <h4 style="color: #4CAF50; margin-bottom: 10px;">🚌 ${bus.busId}</h4>
                            <p style="margin: 5px 0; color: #666;"><strong>GPS:</strong> ${bus.lat.toFixed(6)}, ${bus.lng.toFixed(6)}</p>
                            <p style="margin: 5px 0; color: #666;"><strong>Speed:</strong> ${bus.speed.toFixed(1)} km/h</p>
                            <p style="margin: 5px 0; color: #666;"><strong>Last Update:</strong> ${getTimeAgo(bus.timestamp)}</p>
                        </div>
                        <span class="badge active">LIVE GPS</span>
                    </div>
                    <p style="margin-top: 10px; font-size: 12px; color: #4CAF50;">✅ Real-time tracking active</p>
                </div>
            `).join('');
            
            // Update active buses count
            document.getElementById('activeBuses').textContent = data.buses.length;
        } else {
            // No real GPS data, show waiting message
            container.innerHTML = `
                <div style="background: #fff3cd; padding: 20px; border-radius: 8px; text-align: center;">
                    <h4 style="color: #856404; margin-bottom: 10px;">📡 Waiting for GPS Data</h4>
                    <p style="color: #856404; margin: 5px 0;">No buses are currently tracking.</p>
                    <p style="color: #856404; font-size: 13px; margin-top: 10px;">
                        Make sure:<br>
                        1. Location server is running<br>
                        2. Android app is tracking<br>
                        3. Phone and laptop are on same WiFi
                    </p>
                </div>
            `;
        }
    } catch (error) {
        // Server not reachable, show error
        container.innerHTML = `
            <div style="background: #f8d7da; padding: 20px; border-radius: 8px; text-align: center;">
                <h4 style="color: #721c24; margin-bottom: 10px;">⚠️ Server Not Connected</h4>
                <p style="color: #721c24; margin: 5px 0;">Cannot connect to location server.</p>
                <p style="color: #721c24; font-size: 13px; margin-top: 10px;">
                    Please start the server:<br>
                    Run START_SERVER.bat in location-server folder
                </p>
            </div>
        `;
    }
}

function getTimeAgo(timestamp) {
    const seconds = Math.floor((Date.now() - timestamp) / 1000);
    if (seconds < 10) return 'Just now';
    if (seconds < 60) return `${seconds}s ago`;
    if (seconds < 3600) return `${Math.floor(seconds / 60)}m ago`;
    return `${Math.floor(seconds / 3600)}h ago`;
}

function getRandomLocation() {
    const locations = [
        "Near Hubli BRTS Stand",
        "Approaching Dharwad",
        "Lingarajnagar Junction",
        "Unkal Lake Road",
        "Vidyanagar Circle",
        "Navanagar Main Road",
        "Gokul Road Junction",
        "Keshwapur Cross",
        "Toll Naka Area",
        "Rani Chennamma Circle"
    ];
    return locations[Math.floor(Math.random() * locations.length)];
}

// Initialize on load
loadBuses();
