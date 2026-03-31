# CHAPTER 4: SYSTEM DESIGN

---

## 4.1 SYSTEM ARCHITECTURE

### 4.1.1 Overview
The Smart College Transport System follows a three-tier architecture consisting of:
- **Presentation Layer**: Android mobile application and web dashboard
- **Business Logic Layer**: Firebase Cloud Functions and application logic
- **Data Layer**: Firebase Realtime Database and Firestore

### 4.1.2 Architecture Components

**1. Hardware Layer**
- ESP32 microcontroller with GPS module (NEO-6M)
- Power supply (battery/vehicle power)
- WiFi connectivity module

**2. Communication Layer**
- HTTP/HTTPS protocols for data transmission
- Firebase Realtime Database for live location updates
- Cloud Firestore for structured data storage

**3. Application Layer**
- Android mobile application (Kotlin)
- Web dashboard (HTML/CSS/JavaScript)
- Google Maps API integration

**4. Security Layer**
- Firebase Authentication
- Role-based access control (Admin, Driver, Student)
- Secure data transmission with SSL/TLS


### 4.1.3 System Architecture Diagram

```
┌─────────────────────────────────────────────────────────────────┐
│                     PRESENTATION LAYER                          │
├──────────────────────────┬──────────────────────────────────────┤
│   Android Mobile App     │      Web Dashboard                   │
│   - Student Interface    │      - Admin Interface               │
│   - Driver Interface     │      - Real-time Monitoring          │
│   - Admin Interface      │      - Analytics & Reports           │
└──────────────┬───────────┴──────────────┬───────────────────────┘
               │                          │
               │    Google Maps API       │
               │    ↕                     │
┌──────────────┴──────────────────────────┴───────────────────────┐
│                   BUSINESS LOGIC LAYER                          │
├─────────────────────────────────────────────────────────────────┤
│  Firebase Cloud Functions                                       │
│  - Location Processing    - Alert Generation                    │
│  - Route Validation       - Notification Service                │
│  - Speed Monitoring       - Data Aggregation                    │
└──────────────┬──────────────────────────┬───────────────────────┘
               │                          │
┌──────────────┴──────────────────────────┴───────────────────────┐
│                      DATA LAYER                                 │
├──────────────────────────┬──────────────────────────────────────┤
│  Firebase Realtime DB    │    Cloud Firestore                   │
│  - Live GPS Locations    │    - User Profiles                   │
│  - Bus Status            │    - Bus Information                 │
│  - Real-time Updates     │    - Route Data                      │
│                          │    - Alert History                   │
└──────────────┬───────────┴──────────────┬───────────────────────┘
               │                          │
┌──────────────┴──────────────────────────┴───────────────────────┐
│                    HARDWARE LAYER                               │
├─────────────────────────────────────────────────────────────────┤
│  ESP32 + GPS Module (NEO-6M)                                    │
│  - GPS Signal Reception   - WiFi Connectivity                   │
│  - Location Calculation   - Data Transmission                   │
│  - Speed Computation      - Power Management                    │
└─────────────────────────────────────────────────────────────────┘
```

### 4.1.4 Technology Stack

| Layer | Technology | Purpose |
|-------|-----------|---------|
| Frontend | Android (Kotlin) | Mobile application development |
| Frontend | HTML/CSS/JavaScript | Web dashboard |
| Backend | Firebase | Cloud services and database |
| Maps | Google Maps API | Location visualization |
| Hardware | ESP32 | Microcontroller |
| GPS | NEO-6M | Location tracking |
| Authentication | Firebase Auth | User management |



---

## 4.2 DATABASE DESIGN

### 4.2.1 Database Schema Overview
The system uses two Firebase database services:
1. **Firebase Realtime Database**: For real-time location updates
2. **Cloud Firestore**: For structured data storage

### 4.2.2 Firebase Realtime Database Structure

```
smart-transport-db/
│
├── busLocations/
│   ├── bus01/
│   │   ├── lat: 15.3647
│   │   ├── lng: 75.1240
│   │   ├── speed: 45.5
│   │   ├── timestamp: 1700567890
│   │   └── status: "active"
│   │
│   ├── bus02/
│   │   ├── lat: 15.3700
│   │   ├── lng: 75.1300
│   │   ├── speed: 38.2
│   │   ├── timestamp: 1700567895
│   │   └── status: "active"
│   │
│   └── ...
│
└── tracking/
    └── [busId]/
        └── [timestamp]/
            ├── lat: double
            ├── lng: double
            └── speed: double
```

### 4.2.3 Cloud Firestore Collections

**1. Users Collection**
```
users/
├── [userId]/
│   ├── name: string
│   ├── email: string
│   ├── role: string (admin/driver/student)
│   ├── phone: string
│   ├── busAssigned: string (for drivers)
│   ├── routeId: string (for students)
│   ├── createdAt: timestamp
│   └── isActive: boolean
```

**2. Buses Collection**
```
buses/
├── [busId]/
│   ├── busNumber: string
│   ├── registrationNo: string
│   ├── capacity: number
│   ├── driverId: string
│   ├── routeId: string
│   ├── status: string (active/inactive/maintenance)
│   ├── lastMaintenance: timestamp
│   └── features: array
```

**3. Routes Collection**
```
routes/
├── [routeId]/
│   ├── routeName: string
│   ├── startPoint: string
│   ├── endPoint: string
│   ├── stops: array [
│   │   {
│   │     name: string,
│   │     lat: double,
│   │     lng: double,
│   │     sequence: number,
│   │     estimatedTime: string
│   │   }
│   │ ]
│   ├── distance: number (km)
│   ├── estimatedDuration: number (minutes)
│   └── isActive: boolean
```


**4. Alerts Collection**
```
alerts/
├── [alertId]/
│   ├── busNo: string
│   ├── type: string (overspeeding/route_deviation/prolonged_stop)
│   ├── timestamp: timestamp
│   ├── location: {
│   │   lat: double,
│   │   lng: double
│   │ }
│   ├── details: string
│   ├── severity: string (low/medium/high)
│   ├── isResolved: boolean
│   └── resolvedAt: timestamp
```

**5. Notifications Collection**
```
notifications/
├── [notificationId]/
│   ├── userId: string
│   ├── title: string
│   ├── message: string
│   ├── type: string
│   ├── timestamp: timestamp
│   ├── isRead: boolean
│   └── data: object
```

### 4.2.4 Entity-Relationship Diagram

```
┌─────────────┐         ┌─────────────┐         ┌─────────────┐
│    USER     │         │     BUS     │         │    ROUTE    │
├─────────────┤         ├─────────────┤         ├─────────────┤
│ userId (PK) │         │ busId (PK)  │         │ routeId(PK) │
│ name        │         │ busNumber   │         │ routeName   │
│ email       │         │ regNo       │         │ startPoint  │
│ role        │◄───────►│ driverId(FK)│◄───────►│ endPoint    │
│ phone       │         │ routeId(FK) │         │ stops[]     │
│ busAssigned │         │ capacity    │         │ distance    │
│ routeId     │         │ status      │         │ duration    │
└─────────────┘         └─────────────┘         └─────────────┘
       │                       │                        │
       │                       │                        │
       │                       ▼                        │
       │              ┌─────────────┐                   │
       │              │  LOCATION   │                   │
       │              ├─────────────┤                   │
       │              │ busId (FK)  │                   │
       │              │ latitude    │                   │
       │              │ longitude   │                   │
       │              │ speed       │                   │
       │              │ timestamp   │                   │
       │              └─────────────┘                   │
       │                       │                        │
       │                       │                        │
       ▼                       ▼                        ▼
┌─────────────┐         ┌─────────────┐         ┌─────────────┐
│NOTIFICATION │         │    ALERT    │         │   TRACKING  │
├─────────────┤         ├─────────────┤         ├─────────────┤
│ notifId(PK) │         │ alertId(PK) │         │ trackId(PK) │
│ userId (FK) │         │ busNo       │         │ busId (FK)  │
│ title       │         │ type        │         │ routeId(FK) │
│ message     │         │ location    │         │ timestamp   │
│ timestamp   │         │ severity    │         │ status      │
│ isRead      │         │ isResolved  │         │ eta         │
└─────────────┘         └─────────────┘         └─────────────┘
```

### 4.2.5 Database Indexes

For optimal query performance, the following indexes are created:

**Firestore Indexes:**
- `users`: Composite index on (role, isActive)
- `buses`: Composite index on (status, routeId)
- `alerts`: Composite index on (timestamp DESC, isResolved)
- `routes`: Single field index on (isActive)

**Realtime Database Rules:**
```json
{
  "rules": {
    "busLocations": {
      "$busId": {
        ".read": "auth != null",
        ".write": "auth != null && auth.token.role == 'driver'"
      }
    }
  }
}
```



---

## 4.3 MODULE DESIGN

### 4.3.1 System Modules Overview

The Smart College Transport System consists of the following major modules:

1. **Authentication Module**
2. **GPS Tracking Module**
3. **Live Tracking Module**
4. **Route Management Module**
5. **Alert & Notification Module**
6. **Admin Dashboard Module**
7. **Driver Module**
8. **Student Module**

### 4.3.2 Authentication Module

**Purpose**: Manages user authentication and authorization

**Components**:
- Login Activity
- Registration Activity
- Password Reset
- Role-based Access Control

**Functions**:
```kotlin
- authenticateUser(email, password): User
- registerUser(userData): Boolean
- resetPassword(email): Boolean
- validateRole(userId): Role
- logout(): Boolean
```

**Flow**:
```
User Input → Validate Credentials → Firebase Auth
    ↓
Check Role → Redirect to Dashboard
    ↓
Store Session → Enable Features
```

### 4.3.3 GPS Tracking Module

**Purpose**: Captures and transmits real-time location data

**Hardware Components**:
- ESP32 Microcontroller
- NEO-6M GPS Module
- WiFi Module

**Software Components**:
- GPS Data Parser
- Location Calculator
- Speed Computer
- Data Transmitter

**Functions**:
```cpp
- initGPS(): Boolean
- getGPSData(): GPSData
- calculateSpeed(lat1, lng1, lat2, lng2, time): Double
- sendToFirebase(location): Boolean
- validateGPSFix(): Boolean
```

**Data Flow**:
```
GPS Satellite → NEO-6M Module → ESP32 Processing
    ↓
Calculate Speed & Validate → Format Data
    ↓
WiFi Transmission → Firebase Realtime DB
```


### 4.3.4 Live Tracking Module

**Purpose**: Displays real-time bus locations on map

**Components**:
- Google Maps Integration
- Real-time Data Listener
- Marker Management
- ETA Calculator

**Functions**:
```kotlin
- initializeMap(): GoogleMap
- listenToLocationUpdates(busId): Flow<Location>
- updateBusMarker(busId, location): Unit
- calculateETA(currentLoc, destination): String
- showRoute(routeId): Unit
```

**Features**:
- Real-time bus position updates
- Multiple bus tracking
- Route visualization
- ETA calculation
- Bus status indicators

### 4.3.5 Route Management Module

**Purpose**: Manages bus routes and stops

**Components**:
- Route Creator
- Stop Manager
- Route Optimizer
- Geofencing

**Functions**:
```kotlin
- createRoute(routeData): String
- addStop(routeId, stopData): Boolean
- updateRoute(routeId, updates): Boolean
- deleteRoute(routeId): Boolean
- getRouteDetails(routeId): Route
- validateRouteDeviation(currentLoc, routeId): Boolean
```

**Data Structure**:
```kotlin
data class Route(
    val id: String,
    val name: String,
    val stops: List<Stop>,
    val distance: Double,
    val duration: Int
)

data class Stop(
    val name: String,
    val lat: Double,
    val lng: Double,
    val sequence: Int,
    val estimatedTime: String
)
```

### 4.3.6 Alert & Notification Module

**Purpose**: Generates and manages system alerts

**Alert Types**:
1. **Overspeeding Alert**: When bus exceeds speed limit
2. **Route Deviation Alert**: When bus goes off-route
3. **Prolonged Stop Alert**: When bus stops for too long
4. **Maintenance Alert**: Vehicle maintenance reminders

**Components**:
- Alert Generator
- Notification Service
- Alert History
- Priority Manager

**Functions**:
```kotlin
- generateAlert(type, busId, data): Alert
- sendNotification(userId, message): Boolean
- checkSpeedLimit(speed, limit): Boolean
- checkRouteDeviation(location, route): Boolean
- getAlertHistory(filters): List<Alert>
```

**Alert Processing Flow**:
```
Monitor Conditions → Detect Violation
    ↓
Generate Alert → Store in Database
    ↓
Send Notification → Update Dashboard
    ↓
Log History → Wait for Resolution
```


### 4.3.7 Admin Dashboard Module

**Purpose**: Provides administrative control and monitoring

**Features**:
- Bus fleet management
- Driver management
- Route management
- Real-time monitoring
- Alert management
- Analytics and reports
- User management

**Functions**:
```kotlin
- viewAllBuses(): List<Bus>
- manageBus(busId, action): Boolean
- viewAlerts(filters): List<Alert>
- generateReport(type, dateRange): Report
- manageUsers(action, userData): Boolean
- viewAnalytics(): Analytics
```

**Dashboard Sections**:
1. Overview (Statistics)
2. Live Map (All buses)
3. Fleet Management
4. Alerts & Notifications
5. Reports & Analytics
6. Settings

### 4.3.8 Driver Module

**Purpose**: Driver-specific features and controls

**Features**:
- Start/Stop tracking
- View assigned route
- Emergency alerts
- Trip history
- Navigation assistance

**Functions**:
```kotlin
- startTracking(): Boolean
- stopTracking(): Boolean
- viewRoute(): Route
- sendEmergencyAlert(): Boolean
- getTripHistory(): List<Trip>
```

### 4.3.9 Student Module

**Purpose**: Student interface for bus tracking

**Features**:
- Track assigned bus
- View bus ETA
- View route and stops
- Receive notifications
- Bus schedule

**Functions**:
```kotlin
- trackMyBus(): Location
- getETA(): String
- viewSchedule(): Schedule
- getNotifications(): List<Notification>
```



---

## 4.4 DATA FLOW DIAGRAMS

### 4.4.1 Level 0 DFD (Context Diagram)

```
                    ┌─────────────────┐
                    │                 │
        ┌──────────►│     ADMIN       │◄──────────┐
        │           │                 │           │
        │           └─────────────────┘           │
        │                                         │
        │  Alerts & Reports          Manage System│
        │                                         │
┌───────┴────────┐                       ┌────────┴────────┐
│                │                       │                 │
│   FIREBASE     │◄─────────────────────►│  SMART COLLEGE  │
│   DATABASE     │   Store/Retrieve Data │  TRANSPORT      │
│                │                       │    SYSTEM       │
└───────┬────────┘                       └────────┬────────┘
        │                                         │
        │  Location Data             Track Bus    │
        │                                         │
        │           ┌─────────────────┐           │
        └──────────►│     DRIVER      │◄──────────┘
        │           │                 │           │
        │           └─────────────────┘           │
        │                                         │
        │  Bus Location              View ETA     │
        │                                         │
        │           ┌─────────────────┐           │
        └──────────►│    STUDENT      │◄──────────┘
                    │                 │
                    └─────────────────┘
```

### 4.4.2 Level 1 DFD (Main Processes)

```
┌─────────┐                                          ┌─────────┐
│  ADMIN  │                                          │ STUDENT │
└────┬────┘                                          └────┬────┘
     │                                                    │
     │ Login                                              │ Login
     │                                                    │
     ▼                                                    ▼
┌─────────────────────────────────────────────────────────────┐
│  1.0 AUTHENTICATION & AUTHORIZATION                         │
│  - Validate credentials                                     │
│  - Check user role                                          │
│  - Grant access                                             │
└────┬────────────────────────────────────────────────────┬───┘
     │                                                    │
     │ User Data                                          │
     ▼                                                    ▼
┌─────────────┐                                    ┌─────────────┐
│   USER DB   │                                    │   USER DB   │
└─────────────┘                                    └─────────────┘
     │                                                    │
     │ Authorized                                         │ Authorized
     ▼                                                    ▼
┌─────────────────────────────────────────────────────────────┐
│  2.0 GPS TRACKING                                           │
│  - Capture GPS data                                         │
│  - Calculate speed                                          │
│  - Transmit location                                        │
└────┬────────────────────────────────────────────────────────┘
     │
     │ Location Data
     ▼
┌─────────────┐
│ LOCATION DB │
└─────┬───────┘
      │
      │ Real-time Updates
      ▼
┌─────────────────────────────────────────────────────────────┐
│  3.0 LIVE TRACKING                                          │
│  - Display bus on map                                       │
│  - Calculate ETA                                            │
│  - Show route                                               │
└────┬────────────────────────────────────────────────────┬───┘
     │                                                    │
     │ Map View                                           │ Map View
     ▼                                                    ▼
┌─────────┐                                          ┌─────────┐
│  ADMIN  │                                          │ STUDENT │
└─────────┘                                          └─────────┘
```


### 4.4.3 Level 2 DFD (GPS Tracking Process)

```
┌──────────────┐
│  ESP32 + GPS │
└──────┬───────┘
       │
       │ Raw GPS Data
       ▼
┌─────────────────────────────────────────────────────────────┐
│  2.1 RECEIVE GPS SIGNAL                                     │
│  - Read NMEA sentences                                      │
│  - Parse GPS data                                           │
│  - Validate GPS fix                                         │
└────┬────────────────────────────────────────────────────────┘
     │
     │ Parsed Data (Lat, Lng, Satellites)
     ▼
┌─────────────────────────────────────────────────────────────┐
│  2.2 PROCESS LOCATION DATA                                  │
│  - Calculate speed                                          │
│  - Validate coordinates                                     │
│  - Add timestamp                                            │
└────┬────────────────────────────────────────────────────────┘
     │
     │ Processed Location
     ▼
┌─────────────────────────────────────────────────────────────┐
│  2.3 CHECK ALERTS                                           │
│  - Check speed limit                                        │
│  - Check route deviation                                    │
│  - Check stop duration                                      │
└────┬────────────────────────────────────────────────────┬───┘
     │                                                    │
     │ Location Data                                      │ Alert Data
     ▼                                                    ▼
┌─────────────┐                                    ┌─────────────┐
│ LOCATION DB │                                    │  ALERTS DB  │
└─────────────┘                                    └─────────────┘
     │                                                    │
     │                                                    │
     ▼                                                    ▼
┌─────────────────────────────────────────────────────────────┐
│  2.4 TRANSMIT TO FIREBASE                                   │
│  - Format JSON data                                         │
│  - Send HTTP request                                        │
│  - Confirm delivery                                         │
└─────────────────────────────────────────────────────────────┘
```

### 4.4.4 Level 2 DFD (Alert Management Process)

```
┌─────────────┐
│ LOCATION DB │
└──────┬──────┘
       │
       │ Real-time Location
       ▼
┌─────────────────────────────────────────────────────────────┐
│  5.1 MONITOR CONDITIONS                                     │
│  - Monitor speed                                            │
│  - Monitor route adherence                                  │
│  - Monitor stop duration                                    │
└────┬────────────────────────────────────────────────────────┘
     │
     │ Violation Detected
     ▼
┌─────────────────────────────────────────────────────────────┐
│  5.2 GENERATE ALERT                                         │
│  - Determine alert type                                     │
│  - Set severity level                                       │
│  - Create alert record                                      │
└────┬────────────────────────────────────────────────────────┘
     │
     │ Alert Data
     ▼
┌─────────────┐
│  ALERTS DB  │
└──────┬──────┘
       │
       │ Alert Info
       ▼
┌─────────────────────────────────────────────────────────────┐
│  5.3 SEND NOTIFICATION                                      │
│  - Identify recipients                                      │
│  - Format message                                           │
│  - Send push notification                                   │
└────┬────────────────────────────────────────────────────┬───┘
     │                                                    │
     │ Notification                                       │ Notification
     ▼                                                    ▼
┌─────────┐                                          ┌─────────┐
│  ADMIN  │                                          │ DRIVER  │
└─────────┘                                          └─────────┘
```



---

## 4.5 USE CASE DIAGRAMS

### 4.5.1 Overall System Use Case Diagram

```
                    ┌─────────────────────────────────────┐
                    │  Smart College Transport System     │
                    │                                     │
    ┌───────┐       │  ┌──────────────────────┐          │
    │       │       │  │  User Authentication │          │
    │ Admin │───────┼─►│  - Login             │          │
    │       │       │  │  - Logout            │          │
    └───┬───┘       │  └──────────────────────┘          │
        │           │                                     │
        │           │  ┌──────────────────────┐          │
        │           │  │  Manage Buses        │          │
        ├───────────┼─►│  - Add Bus           │          │
        │           │  │  - Update Bus        │          │
        │           │  │  - Delete Bus        │          │
        │           │  └──────────────────────┘          │
        │           │                                     │
        │           │  ┌──────────────────────┐          │
        │           │  │  Manage Routes       │          │
        ├───────────┼─►│  - Create Route      │          │
        │           │  │  - Edit Route        │          │
        │           │  │  - Delete Route      │          │
        │           │  └──────────────────────┘          │
        │           │                                     │
        │           │  ┌──────────────────────┐          │
        │           │  │  View Alerts         │          │
        ├───────────┼─►│  - Speed Alerts      │          │
        │           │  │  - Route Deviation   │          │
        │           │  │  - Resolve Alerts    │          │
        │           │  └──────────────────────┘          │
        │           │                                     │
        │           │  ┌──────────────────────┐          │
        │           │  │  Generate Reports    │          │
        └───────────┼─►│  - Daily Reports     │          │
                    │  │  - Analytics         │          │
    ┌───────┐       │  └──────────────────────┘          │
    │       │       │                                     │
    │Driver │       │  ┌──────────────────────┐          │
    │       │───────┼─►│  Start Tracking      │          │
    └───┬───┘       │  │  - Enable GPS        │          │
        │           │  │  - Send Location     │          │
        │           │  └──────────────────────┘          │
        │           │                                     │
        │           │  ┌──────────────────────┐          │
        │           │  │  Stop Tracking       │          │
        ├───────────┼─►│  - Disable GPS       │          │
        │           │  │  - End Trip          │          │
        │           │  └──────────────────────┘          │
        │           │                                     │
        │           │  ┌──────────────────────┐          │
        │           │  │  View Route          │          │
        └───────────┼─►│  - See Stops         │          │
                    │  │  - Navigation        │          │
    ┌───────┐       │  └──────────────────────┘          │
    │       │       │                                     │
    │Student│       │  ┌──────────────────────┐          │
    │       │───────┼─►│  Track Bus           │          │
    └───┬───┘       │  │  - View Location     │          │
        │           │  │  - See on Map        │          │
        │           │  └──────────────────────┘          │
        │           │                                     │
        │           │  ┌──────────────────────┐          │
        │           │  │  View ETA            │          │
        ├───────────┼─►│  - Arrival Time      │          │
        │           │  │  - Distance          │          │
        │           │  └──────────────────────┘          │
        │           │                                     │
        │           │  ┌──────────────────────┐          │
        │           │  │  View Schedule       │          │
        └───────────┼─►│  - Bus Timings       │          │
                    │  │  - Route Info        │          │
                    │  └──────────────────────┘          │
                    │                                     │
                    └─────────────────────────────────────┘
```


### 4.5.2 Admin Use Case Diagram (Detailed)

```
                    ┌─────────────────────────────────────┐
                    │     Admin Module                    │
                    │                                     │
    ┌───────┐       │  ┌──────────────────────┐          │
    │       │       │  │  Dashboard           │          │
    │       │───────┼─►│  - View Statistics   │          │
    │       │       │  │  - Monitor Buses     │          │
    │       │       │  │  - View Map          │          │
    │       │       │  └──────────────────────┘          │
    │       │       │           │                         │
    │       │       │           │ <<include>>             │
    │       │       │           ▼                         │
    │       │       │  ┌──────────────────────┐          │
    │       │       │  │  Authenticate        │          │
    │       │       │  └──────────────────────┘          │
    │       │       │                                     │
    │ Admin │       │  ┌──────────────────────┐          │
    │       │───────┼─►│  Fleet Management    │          │
    │       │       │  │  - Add Bus           │◄─────────┼──┐
    │       │       │  │  - Edit Bus          │          │  │
    │       │       │  │  - Remove Bus        │          │  │
    │       │       │  │  - Assign Driver     │          │  │
    │       │       │  └──────────────────────┘          │  │
    │       │       │                                     │  │
    │       │       │  ┌──────────────────────┐          │  │
    │       │       │  │  User Management     │          │  │
    │       │───────┼─►│  - Add User          │          │  │
    │       │       │  │  - Edit User         │          │  │
    │       │       │  │  - Deactivate User   │          │  │
    │       │       │  └──────────────────────┘          │  │
    │       │       │                                     │  │
    │       │       │  ┌──────────────────────┐          │  │
    │       │       │  │  Alert Management    │          │  │
    │       │───────┼─►│  - View Alerts       │          │  │
    │       │       │  │  - Filter Alerts     │          │  │
    │       │       │  │  - Resolve Alerts    │          │  │
    │       │       │  │  - Export Alerts     │          │  │
    │       │       │  └──────────────────────┘          │  │
    │       │       │                                     │  │
    │       │       │  ┌──────────────────────┐          │  │
    │       │       │  │  Reports & Analytics │          │  │
    │       │───────┼─►│  - Generate Report   │          │  │
    │       │       │  │  - View Analytics    │          │  │
    │       │       │  │  - Export Data       │          │  │
    └───────┘       │  └──────────────────────┘          │  │
                    │           │                         │  │
                    │           │ <<extend>>              │  │
                    │           ▼                         │  │
                    │  ┌──────────────────────┐          │  │
                    │  │  Schedule Report     │          │  │
                    │  │  - Daily             │          │  │
                    │  │  - Weekly            │          │  │
                    │  │  - Monthly           │          │  │
                    │  └──────────────────────┘          │  │
                    │                                     │  │
                    └─────────────────────────────────────┘  │
                                                             │
    ┌──────────────┐                                        │
    │   Database   │◄───────────────────────────────────────┘
    │   System     │
    └──────────────┘
```


### 4.5.3 Driver Use Case Diagram (Detailed)

```
                    ┌─────────────────────────────────────┐
                    │     Driver Module                   │
                    │                                     │
    ┌───────┐       │  ┌──────────────────────┐          │
    │       │       │  │  Login               │          │
    │       │───────┼─►│  - Enter Credentials │          │
    │       │       │  │  - Verify Identity   │          │
    │       │       │  └──────────────────────┘          │
    │       │       │           │                         │
    │       │       │           │ <<include>>             │
    │       │       │           ▼                         │
    │       │       │  ┌──────────────────────┐          │
    │       │       │  │  Authenticate        │          │
    │       │       │  └──────────────────────┘          │
    │       │       │                                     │
    │Driver │       │  ┌──────────────────────┐          │
    │       │───────┼─►│  Start Trip          │          │
    │       │       │  │  - Enable Tracking   │          │
    │       │       │  │  - Activate GPS      │          │
    │       │       │  └──────────────────────┘          │
    │       │       │           │                         │
    │       │       │           │ <<include>>             │
    │       │       │           ▼                         │
    │       │       │  ┌──────────────────────┐          │
    │       │       │  │  Send Location       │◄─────────┼──┐
    │       │       │  │  - Capture GPS       │          │  │
    │       │       │  │  - Transmit Data     │          │  │
    │       │       │  └──────────────────────┘          │  │
    │       │       │                                     │  │
    │       │       │  ┌──────────────────────┐          │  │
    │       │       │  │  View Route          │          │  │
    │       │───────┼─►│  - See Stops         │          │  │
    │       │       │  │  - View Map          │          │  │
    │       │       │  │  - Get Directions    │          │  │
    │       │       │  └──────────────────────┘          │  │
    │       │       │                                     │  │
    │       │       │  ┌──────────────────────┐          │  │
    │       │       │  │  Stop Trip           │          │  │
    │       │───────┼─►│  - Disable Tracking  │          │  │
    │       │       │  │  - End Session       │          │  │
    │       │       │  └──────────────────────┘          │  │
    │       │       │                                     │  │
    │       │       │  ┌──────────────────────┐          │  │
    │       │       │  │  Emergency Alert     │          │  │
    │       │───────┼─►│  - Send SOS          │          │  │
    │       │       │  │  - Notify Admin      │          │  │
    └───────┘       │  └──────────────────────┘          │  │
                    │           │                         │  │
                    │           │ <<extend>>              │  │
                    │           ▼                         │  │
                    │  ┌──────────────────────┐          │  │
                    │  │  View Trip History   │          │  │
                    │  │  - Past Trips        │          │  │
                    │  │  - Statistics        │          │  │
                    │  └──────────────────────┘          │  │
                    │                                     │  │
                    └─────────────────────────────────────┘  │
                                                             │
    ┌──────────────┐                                        │
    │  GPS Tracker │◄───────────────────────────────────────┘
    │   (ESP32)    │
    └──────────────┘
```


### 4.5.4 Student Use Case Diagram (Detailed)

```
                    ┌─────────────────────────────────────┐
                    │     Student Module                  │
                    │                                     │
    ┌───────┐       │  ┌──────────────────────┐          │
    │       │       │  │  Login               │          │
    │       │───────┼─►│  - Enter Credentials │          │
    │       │       │  │  - Access System     │          │
    │       │       │  └──────────────────────┘          │
    │       │       │                                     │
    │       │       │  ┌──────────────────────┐          │
    │       │       │  │  Track My Bus        │          │
    │       │───────┼─►│  - View Location     │◄─────────┼──┐
    │       │       │  │  - See on Map        │          │  │
    │       │       │  │  - Real-time Update  │          │  │
    │       │       │  └──────────────────────┘          │  │
    │       │       │           │                         │  │
    │       │       │           │ <<include>>             │  │
    │       │       │           ▼                         │  │
    │Student│       │  ┌──────────────────────┐          │  │
    │       │       │  │  Get Location Data   │          │  │
    │       │       │  └──────────────────────┘          │  │
    │       │       │                                     │  │
    │       │       │  ┌──────────────────────┐          │  │
    │       │       │  │  View ETA            │          │  │
    │       │───────┼─►│  - Arrival Time      │          │  │
    │       │       │  │  - Distance Left     │          │  │
    │       │       │  │  - Time Remaining    │          │  │
    │       │       │  └──────────────────────┘          │  │
    │       │       │                                     │  │
    │       │       │  ┌──────────────────────┐          │  │
    │       │       │  │  View Route          │          │  │
    │       │───────┼─►│  - See All Stops     │          │  │
    │       │       │  │  - Stop Sequence     │          │  │
    │       │       │  │  - Route Map         │          │  │
    │       │       │  └──────────────────────┘          │  │
    │       │       │                                     │  │
    │       │       │  ┌──────────────────────┐          │  │
    │       │       │  │  View Schedule       │          │  │
    │       │───────┼─►│  - Bus Timings       │          │  │
    │       │       │  │  - Frequency         │          │  │
    │       │       │  └──────────────────────┘          │  │
    │       │       │                                     │  │
    │       │       │  ┌──────────────────────┐          │  │
    │       │       │  │  Notifications       │          │  │
    │       │───────┼─►│  - Bus Alerts        │          │  │
    │       │       │  │  - Delay Notices     │          │  │
    └───────┘       │  │  - Announcements     │          │  │
                    │  └──────────────────────┘          │  │
                    │           │                         │  │
                    │           │ <<extend>>              │  │
                    │           ▼                         │  │
                    │  ┌──────────────────────┐          │  │
                    │  │  Set Preferences     │          │  │
                    │  │  - Notification      │          │  │
                    │  │  - Favorite Stop     │          │  │
                    │  └──────────────────────┘          │  │
                    │                                     │  │
                    └─────────────────────────────────────┘  │
                                                             │
    ┌──────────────┐                                        │
    │   Firebase   │◄───────────────────────────────────────┘
    │   Database   │
    └──────────────┘
```



---

## 4.6 SEQUENCE DIAGRAMS

### 4.6.1 User Login Sequence Diagram

```
User          LoginActivity    Firebase Auth    Database       Dashboard
 │                 │                 │              │               │
 │  Enter Creds   │                 │              │               │
 │───────────────►│                 │              │               │
 │                │                 │              │               │
 │                │  Authenticate   │              │               │
 │                │────────────────►│              │               │
 │                │                 │              │               │
 │                │                 │  Verify      │               │
 │                │                 │─────────────►│               │
 │                │                 │              │               │
 │                │                 │  User Data   │               │
 │                │                 │◄─────────────│               │
 │                │                 │              │               │
 │                │  Auth Token     │              │               │
 │                │◄────────────────│              │               │
 │                │                 │              │               │
 │                │  Get User Role  │              │               │
 │                │─────────────────────────────────►              │
 │                │                 │              │               │
 │                │  Role Info      │              │               │
 │                │◄─────────────────────────────────              │
 │                │                 │              │               │
 │                │  Navigate to Dashboard         │               │
 │                │────────────────────────────────────────────────►│
 │                │                 │              │               │
 │  Dashboard     │                 │              │               │
 │◄───────────────────────────────────────────────────────────────│
 │                │                 │              │               │
```

### 4.6.2 GPS Location Tracking Sequence Diagram

```
ESP32      GPS Module    WiFi      Firebase      Mobile App    Map Display
 │             │          │            │              │             │
 │  Request    │          │            │              │             │
 │  GPS Data   │          │            │              │             │
 │────────────►│          │            │              │             │
 │             │          │            │              │             │
 │             │  Receive │            │              │             │
 │             │  Satellite           │              │             │
 │             │  Signal  │            │              │             │
 │             │◄─────────            │              │             │
 │             │          │            │              │             │
 │  GPS Data   │          │            │              │             │
 │◄────────────│          │            │              │             │
 │             │          │            │              │             │
 │  Parse &    │          │            │              │             │
 │  Calculate  │          │            │              │             │
 │  Speed      │          │            │              │             │
 │             │          │            │              │             │
 │  Format     │          │            │              │             │
 │  JSON Data  │          │            │              │             │
 │             │          │            │              │             │
 │  Send HTTP  │          │            │              │             │
 │  Request    │          │            │              │             │
 │─────────────────────────►          │              │             │
 │             │          │            │              │             │
 │             │          │  Update    │              │             │
 │             │          │  Location  │              │             │
 │             │          │───────────►│              │             │
 │             │          │            │              │             │
 │             │          │  Success   │              │             │
 │             │          │◄───────────│              │             │
 │             │          │            │              │             │
 │  Response   │          │            │              │             │
 │◄─────────────────────────          │              │             │
 │             │          │            │              │             │
 │             │          │            │  Listen for  │             │
 │             │          │            │  Updates     │             │
 │             │          │            │◄─────────────│             │
 │             │          │            │              │             │
 │             │          │            │  Location    │             │
 │             │          │            │  Data        │             │
 │             │          │            │─────────────►│             │
 │             │          │            │              │             │
 │             │          │            │              │  Update     │
 │             │          │            │              │  Marker     │
 │             │          │            │              │────────────►│
 │             │          │            │              │             │
```


### 4.6.3 Alert Generation Sequence Diagram

```
Location     Alert        Firebase      Admin App    Notification
Service      Monitor      Database                   Service
 │              │             │              │             │
 │  New         │             │              │             │
 │  Location    │             │              │             │
 │─────────────►│             │              │             │
 │              │             │              │             │
 │              │  Check      │              │             │
 │              │  Speed      │              │             │
 │              │  Limit      │              │             │
 │              │             │              │             │
 │              │  Speed      │              │             │
 │              │  Exceeded!  │              │             │
 │              │             │              │             │
 │              │  Create     │              │             │
 │              │  Alert      │              │             │
 │              │  Record     │              │             │
 │              │             │              │             │
 │              │  Save Alert │              │             │
 │              │────────────►│              │             │
 │              │             │              │             │
 │              │  Alert ID   │              │             │
 │              │◄────────────│              │             │
 │              │             │              │             │
 │              │  Get Admin  │              │             │
 │              │  Users      │              │             │
 │              │────────────►│              │             │
 │              │             │              │             │
 │              │  Admin List │              │             │
 │              │◄────────────│              │             │
 │              │             │              │             │
 │              │  Send Notification         │             │
 │              │────────────────────────────────────────►│
 │              │             │              │             │
 │              │             │              │  Push       │
 │              │             │              │  Notification│
 │              │             │              │◄────────────│
 │              │             │              │             │
 │              │             │  Real-time   │             │
 │              │             │  Update      │             │
 │              │             │─────────────►│             │
 │              │             │              │             │
 │              │             │              │  Display    │
 │              │             │              │  Alert      │
 │              │             │              │             │
 │              │  Log Event  │              │             │
 │              │────────────►│              │             │
 │              │             │              │             │
```

### 4.6.4 Live Bus Tracking Sequence Diagram

```
Student      Mobile App    Firebase      Location      Google Maps
 │               │            │           Service           │
 │  Open App    │            │              │              │
 │─────────────►│            │              │              │
 │              │            │              │              │
 │              │  Request   │              │              │
 │              │  My Bus    │              │              │
 │              │  Info      │              │              │
 │              │───────────►│              │              │
 │              │            │              │              │
 │              │  Bus Data  │              │              │
 │              │◄───────────│              │              │
 │              │            │              │              │
 │              │  Initialize│              │              │
 │              │  Map       │              │              │
 │              │────────────────────────────────────────►│
 │              │            │              │              │
 │              │  Map Ready │              │              │
 │              │◄────────────────────────────────────────│
 │              │            │              │              │
 │              │  Subscribe │              │              │
 │              │  to Bus    │              │              │
 │              │  Location  │              │              │
 │              │───────────►│              │              │
 │              │            │              │              │
 │              │            │  Listen      │              │
 │              │            │  Updates     │              │
 │              │            │─────────────►│              │
 │              │            │              │              │
 │              │            │  Location    │              │
 │              │            │  Changed     │              │
 │              │            │◄─────────────│              │
 │              │            │              │              │
 │              │  New       │              │              │
 │              │  Location  │              │              │
 │              │◄───────────│              │              │
 │              │            │              │              │
 │              │  Update    │              │              │
 │              │  Marker    │              │              │
 │              │────────────────────────────────────────►│
 │              │            │              │              │
 │              │  Calculate │              │              │
 │              │  ETA       │              │              │
 │              │            │              │              │
 │  View Bus    │            │              │              │
 │  on Map      │            │              │              │
 │◄─────────────│            │              │              │
 │              │            │              │              │
```


### 4.6.5 Route Management Sequence Diagram

```
Admin        Admin App     Firebase      Validation    Map Service
 │               │            │            Service          │
 │  Create      │            │               │             │
 │  New Route   │            │               │             │
 │─────────────►│            │               │             │
 │              │            │               │             │
 │              │  Enter     │               │             │
 │              │  Route     │               │             │
 │              │  Details   │               │             │
 │              │            │               │             │
 │              │  Add Stops │               │             │
 │              │  on Map    │               │             │
 │              │────────────────────────────────────────►│
 │              │            │               │             │
 │              │  Stop      │               │             │
 │              │  Coordinates│              │             │
 │              │◄────────────────────────────────────────│
 │              │            │               │             │
 │              │  Validate  │               │             │
 │              │  Route     │               │             │
 │              │───────────────────────────►│             │
 │              │            │               │             │
 │              │            │               │  Check      │
 │              │            │               │  Duplicates │
 │              │            │               │             │
 │              │            │               │  Validate   │
 │              │            │               │  Coordinates│
 │              │            │               │             │
 │              │  Validation│               │             │
 │              │  Result    │               │             │
 │              │◄───────────────────────────│             │
 │              │            │               │             │
 │              │  Save      │               │             │
 │              │  Route     │               │             │
 │              │───────────►│               │             │
 │              │            │               │             │
 │              │            │  Store        │             │
 │              │            │  Route Data   │             │
 │              │            │               │             │
 │              │  Route ID  │               │             │
 │              │◄───────────│               │             │
 │              │            │               │             │
 │  Success     │            │               │             │
 │  Message     │            │               │             │
 │◄─────────────│            │               │             │
 │              │            │               │             │
```

