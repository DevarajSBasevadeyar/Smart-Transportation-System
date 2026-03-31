# PLANTUML DIAGRAM CODES
## Smart College Transport System - VTU Project Report

**How to Use:**
1. Go to https://www.plantuml.com/plantuml/uml/
2. Copy the code for any diagram below
3. Paste it in the online editor
4. Click "Submit" to generate
5. Download as PNG (right-click on image)

---

## CHAPTER 4: SYSTEM DESIGN DIAGRAMS

### Figure 4.10: Overall Use Case Diagram

```plantuml
@startuml
left to right direction
skinparam packageStyle rectangle

actor Admin
actor Driver
actor Student

rectangle "Smart College Transport System" {
  usecase "Login" as UC1
  usecase "Logout" as UC2
  
  package "Admin Features" {
    usecase "Manage Buses" as UC3
    usecase "Manage Routes" as UC4
    usecase "Manage Users" as UC5
    usecase "View Alerts" as UC6
    usecase "Generate Reports" as UC7
    usecase "Monitor Fleet" as UC8
  }
  
  package "Driver Features" {
    usecase "Start Tracking" as UC9
    usecase "Stop Tracking" as UC10
    usecase "View Route" as UC11
    usecase "Send Emergency Alert" as UC12
  }
  
  package "Student Features" {
    usecase "Track Bus" as UC13
    usecase "View ETA" as UC14
    usecase "View Schedule" as UC15
    usecase "View Notifications" as UC16
  }
}

Admin --> UC1
Admin --> UC2
Admin --> UC3
Admin --> UC4
Admin --> UC5
Admin --> UC6
Admin --> UC7
Admin --> UC8

Driver --> UC1
Driver --> UC2
Driver --> UC9
Driver --> UC10
Driver --> UC11
Driver --> UC12

Student --> UC1
Student --> UC2
Student --> UC13
Student --> UC14
Student --> UC15
Student --> UC16

@enduml
```

---

### Figure 4.11: Admin Use Case Diagram (Detailed)

```plantuml
@startuml
left to right direction

actor Admin

rectangle "Admin Module" {
  usecase "Login" as UC1
  usecase "Dashboard Overview" as UC2
  usecase "Fleet Management" as UC3
  usecase "Add Bus" as UC3a
  usecase "Edit Bus" as UC3b
  usecase "Remove Bus" as UC3c
  usecase "Assign Driver" as UC3d
  
  usecase "User Management" as UC4
  usecase "Add User" as UC4a
  usecase "Edit User" as UC4b
  usecase "Deactivate User" as UC4c
  
  usecase "Route Management" as UC5
  usecase "Create Route" as UC5a
  usecase "Edit Route" as UC5b
  usecase "Delete Route" as UC5c
  
  usecase "Alert Management" as UC6
  usecase "View Alerts" as UC6a
  usecase "Filter Alerts" as UC6b
  usecase "Resolve Alert" as UC6c
  
  usecase "Generate Reports" as UC7
  usecase "Authenticate" as UC8
}

Admin --> UC1
Admin --> UC2
Admin --> UC3
Admin --> UC4
Admin --> UC5
Admin --> UC6
Admin --> UC7

UC3 ..> UC3a : <<include>>
UC3 ..> UC3b : <<include>>
UC3 ..> UC3c : <<include>>
UC3 ..> UC3d : <<include>>

UC4 ..> UC4a : <<include>>
UC4 ..> UC4b : <<include>>
UC4 ..> UC4c : <<include>>

UC5 ..> UC5a : <<include>>
UC5 ..> UC5b : <<include>>
UC5 ..> UC5c : <<include>>

UC6 ..> UC6a : <<include>>
UC6 ..> UC6b : <<include>>
UC6 ..> UC6c : <<include>>

UC1 ..> UC8 : <<include>>

@enduml
```

---

### Figure 4.12: Driver Use Case Diagram (Detailed)

```plantuml
@startuml
left to right direction

actor Driver

rectangle "Driver Module" {
  usecase "Login" as UC1
  usecase "Start Trip" as UC2
  usecase "Enable Tracking" as UC2a
  usecase "Activate GPS" as UC2b
  usecase "Send Location" as UC2c
  
  usecase "Stop Trip" as UC3
  usecase "Disable Tracking" as UC3a
  usecase "End Session" as UC3b
  
  usecase "View Route" as UC4
  usecase "See Stops" as UC4a
  usecase "Get Directions" as UC4b
  
  usecase "Emergency Alert" as UC5
  usecase "Send SOS" as UC5a
  usecase "Notify Admin" as UC5b
  
  usecase "View Trip History" as UC6
  usecase "Authenticate" as UC7
}

Driver --> UC1
Driver --> UC2
Driver --> UC3
Driver --> UC4
Driver --> UC5

UC2 ..> UC2a : <<include>>
UC2 ..> UC2b : <<include>>
UC2a ..> UC2c : <<include>>

UC3 ..> UC3a : <<include>>
UC3 ..> UC3b : <<include>>

UC4 ..> UC4a : <<include>>
UC4 ..> UC4b : <<include>>

UC5 ..> UC5a : <<include>>
UC5 ..> UC5b : <<include>>

UC2 ..> UC6 : <<extend>>

UC1 ..> UC7 : <<include>>

@enduml
```

---

### Figure 4.13: Student Use Case Diagram (Detailed)

```plantuml
@startuml
left to right direction

actor Student

rectangle "Student Module" {
  usecase "Login" as UC1
  usecase "Track My Bus" as UC2
  usecase "View Location" as UC2a
  usecase "See on Map" as UC2b
  usecase "Real-time Update" as UC2c
  
  usecase "View ETA" as UC3
  usecase "Arrival Time" as UC3a
  usecase "Distance Left" as UC3b
  
  usecase "View Route" as UC4
  usecase "See All Stops" as UC4a
  usecase "Stop Sequence" as UC4b
  
  usecase "View Schedule" as UC5
  usecase "Bus Timings" as UC5a
  usecase "Frequency" as UC5b
  
  usecase "Notifications" as UC6
  usecase "Bus Alerts" as UC6a
  usecase "Delay Notices" as UC6b
  
  usecase "Set Preferences" as UC7
  usecase "Authenticate" as UC8
}

Student --> UC1
Student --> UC2
Student --> UC3
Student --> UC4
Student --> UC5
Student --> UC6

UC2 ..> UC2a : <<include>>
UC2 ..> UC2b : <<include>>
UC2 ..> UC2c : <<include>>

UC3 ..> UC3a : <<include>>
UC3 ..> UC3b : <<include>>

UC4 ..> UC4a : <<include>>
UC4 ..> UC4b : <<include>>

UC5 ..> UC5a : <<include>>
UC5 ..> UC5b : <<include>>

UC6 ..> UC6a : <<include>>
UC6 ..> UC6b : <<include>>

UC2 ..> UC7 : <<extend>>

UC1 ..> UC8 : <<include>>

@enduml
```

---

### Figure 4.14: Login Sequence Diagram

```plantuml
@startuml
actor User
participant "LoginActivity" as Login
participant "Firebase Auth" as Auth
participant "Firestore" as DB
participant "Dashboard" as Dash

User -> Login: Enter credentials
activate Login
Login -> Auth: authenticateUser(email, password)
activate Auth
Auth -> DB: Verify credentials
activate DB
DB --> Auth: User data
deactivate DB
Auth --> Login: Auth token
deactivate Auth

Login -> DB: getUserRole(userId)
activate DB
DB --> Login: Role info
deactivate DB

Login -> Dash: Navigate to Dashboard
activate Dash
Dash --> User: Display Dashboard
deactivate Dash
deactivate Login

@enduml
```

---

### Figure 4.15: GPS Tracking Sequence Diagram

```plantuml
@startuml
participant "ESP32" as ESP
participant "GPS Module" as GPS
participant "WiFi" as WIFI
participant "Firebase RTDB" as FB
participant "Mobile App" as APP
participant "Google Maps" as MAP

ESP -> GPS: Request GPS data
activate GPS
GPS -> GPS: Receive satellite signal
GPS --> ESP: GPS data (NMEA)
deactivate GPS

ESP -> ESP: Parse & calculate speed
ESP -> ESP: Format JSON data

ESP -> WIFI: Send HTTP request
activate WIFI
WIFI -> FB: Update location
activate FB
FB --> WIFI: Success response
deactivate FB
WIFI --> ESP: Confirmation
deactivate WIFI

FB -> APP: Real-time update
activate APP
APP -> APP: Process location data
APP -> MAP: Update marker
activate MAP
MAP --> APP: Marker updated
deactivate MAP
APP --> APP: Display on screen
deactivate APP

@enduml
```

---

### Figure 4.16: Alert Generation Sequence Diagram

```plantuml
@startuml
participant "Location Service" as LOC
participant "Alert Monitor" as MON
participant "Firebase" as FB
participant "Admin App" as ADMIN
participant "Notification Service" as NOTIF

LOC -> MON: New location update
activate MON
MON -> MON: Check speed limit
MON -> MON: Speed exceeded!

MON -> MON: Create alert record
MON -> FB: Save alert
activate FB
FB --> MON: Alert ID
deactivate FB

MON -> FB: Get admin users
activate FB
FB --> MON: Admin list
deactivate FB

MON -> NOTIF: Send notification
activate NOTIF
NOTIF -> ADMIN: Push notification
activate ADMIN
ADMIN --> ADMIN: Display alert
deactivate ADMIN
deactivate NOTIF

MON -> FB: Log event
activate FB
FB --> MON: Logged
deactivate FB
deactivate MON

@enduml
```

---

### Figure 4.17: Live Tracking Sequence Diagram

```plantuml
@startuml
actor Student
participant "Mobile App" as APP
participant "Firebase" as FB
participant "Location Service" as LOC
participant "Google Maps" as MAP

Student -> APP: Open app
activate APP
APP -> FB: Request bus info
activate FB
FB --> APP: Bus data
deactivate FB

APP -> MAP: Initialize map
activate MAP
MAP --> APP: Map ready
deactivate MAP

APP -> FB: Subscribe to bus location
activate FB
FB -> LOC: Listen for updates
activate LOC
LOC --> FB: Location changed
deactivate LOC
FB --> APP: New location
deactivate FB

APP -> APP: Calculate ETA
APP -> MAP: Update marker
activate MAP
MAP --> APP: Marker updated
deactivate MAP

APP --> Student: View bus on map
deactivate APP

@enduml
```

---

I'll continue with more diagrams in the next file...

@enduml
```

