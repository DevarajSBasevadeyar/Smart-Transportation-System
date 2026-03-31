# PLANTUML DIAGRAM CODES
## Copy-Paste These Codes to Generate UML Diagrams Instantly

**Website**: https://www.plantuml.com/plantuml/uml/

**Instructions**: 
1. Copy the code below
2. Paste into PlantUML website
3. Click "Submit" or press Ctrl+Enter
4. Download PNG image

---

## Figure 4.10: Overall Use Case Diagram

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
  usecase "Manage Buses" as UC3
  usecase "Manage Routes" as UC4
  usecase "View Alerts" as UC5
  usecase "Generate Reports" as UC6
  usecase "Start Tracking" as UC7
  usecase "Stop Tracking" as UC8
  usecase "View Route" as UC9
  usecase "Track Bus" as UC10
  usecase "View ETA" as UC11
  usecase "View Schedule" as UC12
  usecase "Manage Users" as UC13
}

Admin --> UC1
Admin --> UC2
Admin --> UC3
Admin --> UC4
Admin --> UC5
Admin --> UC6
Admin --> UC13

Driver --> UC1
Driver --> UC2
Driver --> UC7
Driver --> UC8
Driver --> UC9

Student --> UC1
Student --> UC2
Student --> UC10
Student --> UC11
Student --> UC12

@enduml
```

---

## Figure 4.11: Admin Use Case Diagram

```plantuml
@startuml
left to right direction

actor Admin

rectangle "Admin Module" {
  usecase "Dashboard" as UC1
  usecase "Fleet Management" as UC2
  usecase "Add Bus" as UC2a
  usecase "Edit Bus" as UC2b
  usecase "Remove Bus" as UC2c
  usecase "User Management" as UC3
  usecase "Add User" as UC3a
  usecase "Edit User" as UC3b
  usecase "Deactivate User" as UC3c
  usecase "Alert Management" as UC4
  usecase "View Alerts" as UC4a
  usecase "Filter Alerts" as UC4b
  usecase "Resolve Alerts" as UC4c
  usecase "Reports & Analytics" as UC5
  usecase "Generate Report" as UC5a
  usecase "View Analytics" as UC5b
  usecase "Authenticate" as AUTH
}

Admin --> UC1
Admin --> UC2
Admin --> UC3
Admin --> UC4
Admin --> UC5

UC2 ..> UC2a : <<include>>
UC2 ..> UC2b : <<include>>
UC2 ..> UC2c : <<include>>

UC3 ..> UC3a : <<include>>
UC3 ..> UC3b : <<include>>
UC3 ..> UC3c : <<include>>

UC4 ..> UC4a : <<include>>
UC4 ..> UC4b : <<include>>
UC4 ..> UC4c : <<include>>

UC5 ..> UC5a : <<include>>
UC5 ..> UC5b : <<include>>

UC1 ..> AUTH : <<include>>
UC2 ..> AUTH : <<include>>
UC3 ..> AUTH : <<include>>
UC4 ..> AUTH : <<include>>
UC5 ..> AUTH : <<include>>

@enduml
```

---

## Figure 4.12: Driver Use Case Diagram

```plantuml
@startuml
left to right direction

actor Driver

rectangle "Driver Module" {
  usecase "Login" as UC1
  usecase "Start Trip" as UC2
  usecase "Enable Tracking" as UC2a
  usecase "Activate GPS" as UC2b
  usecase "Send Location" as UC3
  usecase "View Route" as UC4
  usecase "See Stops" as UC4a
  usecase "View Map" as UC4b
  usecase "Stop Trip" as UC5
  usecase "Disable Tracking" as UC5a
  usecase "Emergency Alert" as UC6
  usecase "View Trip History" as UC7
}

Driver --> UC1
Driver --> UC2
Driver --> UC4
Driver --> UC5
Driver --> UC6

UC2 ..> UC2a : <<include>>
UC2 ..> UC2b : <<include>>
UC2 ..> UC3 : <<include>>

UC4 ..> UC4a : <<include>>
UC4 ..> UC4b : <<include>>

UC5 ..> UC5a : <<include>>

UC7 ..> UC2 : <<extend>>

@enduml
```

---

## Figure 4.13: Student Use Case Diagram

```plantuml
@startuml
left to right direction

actor Student

rectangle "Student Module" {
  usecase "Login" as UC1
  usecase "Track My Bus" as UC2
  usecase "View Location" as UC2a
  usecase "See on Map" as UC2b
  usecase "Get Location Data" as UC3
  usecase "View ETA" as UC4
  usecase "Arrival Time" as UC4a
  usecase "Distance Left" as UC4b
  usecase "View Route" as UC5
  usecase "See All Stops" as UC5a
  usecase "Route Map" as UC5b
  usecase "View Schedule" as UC6
  usecase "Notifications" as UC7
  usecase "Set Preferences" as UC8
}

Student --> UC1
Student --> UC2
Student --> UC4
Student --> UC5
Student --> UC6
Student --> UC7

UC2 ..> UC2a : <<include>>
UC2 ..> UC2b : <<include>>
UC2 ..> UC3 : <<include>>

UC4 ..> UC4a : <<include>>
UC4 ..> UC4b : <<include>>

UC5 ..> UC5a : <<include>>
UC5 ..> UC5b : <<include>>

UC8 ..> UC7 : <<extend>>

@enduml
```

---

## Figure 4.14: Login Sequence Diagram

```plantuml
@startuml
actor User
participant "LoginActivity" as Login
participant "Firebase Auth" as Auth
participant "Database" as DB
participant "Dashboard" as Dash

User -> Login: Enter Credentials
activate Login

Login -> Auth: authenticateUser(email, password)
activate Auth

Auth -> DB: Verify Credentials
activate DB

DB --> Auth: User Data
deactivate DB

Auth --> Login: Auth Token
deactivate Auth

Login -> DB: getUserRole(userId)
activate DB

DB --> Login: Role Info
deactivate DB

Login -> Dash: Navigate to Dashboard
activate Dash

Dash --> User: Dashboard View
deactivate Dash
deactivate Login

@enduml
```

---

## Figure 4.15: GPS Tracking Sequence Diagram

```plantuml
@startuml
participant "ESP32" as ESP
participant "GPS Module" as GPS
participant "WiFi" as WIFI
participant "Firebase" as FB
participant "Mobile App" as APP
participant "Map Display" as MAP

ESP -> GPS: Request GPS Data
activate GPS

GPS -> GPS: Receive Satellite Signal

GPS --> ESP: GPS Data (NMEA)
deactivate GPS

ESP -> ESP: Parse & Calculate Speed

ESP -> ESP: Format JSON Data

ESP -> WIFI: Send HTTP Request
activate WIFI

WIFI -> FB: Update Location
activate FB

FB --> WIFI: Success Response
deactivate FB

WIFI --> ESP: Response
deactivate WIFI

FB -> APP: Real-time Update
activate APP

APP -> MAP: Update Marker
activate MAP

MAP --> APP: Marker Updated
deactivate MAP

APP --> APP: Display Location
deactivate APP

@enduml
```

---

## Figure 4.16: Alert Generation Sequence Diagram

```plantuml
@startuml
participant "Location\nService" as LOC
participant "Alert\nMonitor" as MON
participant "Firebase\nDatabase" as DB
participant "Admin App" as ADMIN
participant "Notification\nService" as NOTIF

LOC -> MON: New Location Data
activate MON

MON -> MON: Check Speed Limit

MON -> MON: Speed Exceeded!

MON -> MON: Create Alert Record

MON -> DB: Save Alert
activate DB

DB --> MON: Alert ID
deactivate DB

MON -> DB: Get Admin Users
activate DB

DB --> MON: Admin List
deactivate DB

MON -> NOTIF: Send Notification
activate NOTIF

NOTIF -> ADMIN: Push Notification
activate ADMIN

ADMIN --> ADMIN: Display Alert
deactivate ADMIN

NOTIF --> MON: Notification Sent
deactivate NOTIF

MON -> DB: Log Event
activate DB

DB --> MON: Success
deactivate DB
deactivate MON

@enduml
```

---

## Figure 4.17: Live Tracking Sequence Diagram

```plantuml
@startuml
actor Student
participant "Mobile App" as APP
participant "Firebase" as FB
participant "Location\nService" as LOC
participant "Google Maps" as MAP

Student -> APP: Open App
activate APP

APP -> APP: Request My Bus Info

APP -> FB: Get Bus Data
activate FB

FB --> APP: Bus Data
deactivate FB

APP -> MAP: Initialize Map
activate MAP

MAP --> APP: Map Ready
deactivate MAP

APP -> FB: Subscribe to Bus Location
activate FB

FB -> LOC: Listen for Updates
activate LOC

LOC --> FB: Location Changed
deactivate LOC

FB --> APP: New Location
deactivate FB

APP -> MAP: Update Marker
activate MAP

MAP --> APP: Marker Updated
deactivate MAP

APP -> APP: Calculate ETA

APP --> Student: View Bus on Map
deactivate APP

@enduml
```

---

## Figure 4.18: Class Diagram

```plantuml
@startuml
class User {
  - userId: String
  - name: String
  - email: String
  - phone: String
  - role: UserRole
  - busAssigned: String
  - routeId: String
  - isActive: Boolean
  + login()
  + logout()
  + updateProfile()
}

class Bus {
  - busId: String
  - busNumber: String
  - registrationNo: String
  - capacity: Int
  - driverId: String
  - routeId: String
  - status: BusStatus
  + assignDriver()
  + assignRoute()
  + updateStatus()
}

class Route {
  - routeId: String
  - routeName: String
  - startPoint: String
  - endPoint: String
  - stops: List<Stop>
  - distance: Double
  - duration: Int
  + addStop()
  + removeStop()
  + calculateDistance()
}

class BusLocation {
  - busId: String
  - lat: Double
  - lng: Double
  - speed: Double
  - timestamp: Long
  - status: String
  + updateLocation()
  + calculateSpeed()
}

class Alert {
  - alertId: String
  - busNo: String
  - type: AlertType
  - timestamp: Long
  - location: LatLng
  - details: String
  - severity: AlertSeverity
  - isResolved: Boolean
  + generateAlert()
  + resolveAlert()
}

class Stop {
  - name: String
  - lat: Double
  - lng: Double
  - sequence: Int
  - estimatedTime: String
}

enum UserRole {
  ADMIN
  DRIVER
  STUDENT
}

enum BusStatus {
  ACTIVE
  INACTIVE
  MAINTENANCE
}

enum AlertType {
  OVERSPEEDING
  ROUTE_DEVIATION
  PROLONGED_STOP
}

User "1" -- "0..1" Bus : drives
Bus "1" -- "1" Route : follows
Route "1" -- "*" Stop : contains
Bus "1" -- "*" BusLocation : has
Bus "1" -- "*" Alert : generates

@enduml
```

---

## HOW TO USE THESE CODES:

1. **Go to**: https://www.plantuml.com/plantuml/uml/
2. **Copy** any code block above
3. **Paste** into the text area
4. **Click** "Submit" or press Ctrl+Enter
5. **Download** PNG image (click PNG button)
6. **Save** with proper name (e.g., Figure_4_10_UseCase.png)

**Done!** You now have professional UML diagrams for your report! 🎉

