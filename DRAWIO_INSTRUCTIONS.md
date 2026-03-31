# DRAW.IO STEP-BY-STEP INSTRUCTIONS
## Create Architecture & Flow Diagrams

**Website**: https://app.diagrams.net/

---

## Figure 4.1: System Architecture Diagram

### Step 1: Start New Diagram
1. Go to https://app.diagrams.net/
2. Click "Create New Diagram"
3. Choose "Blank Diagram"
4. Name it: "System_Architecture"
5. Click "Create"

### Step 2: Create Layers
**Draw 4 horizontal rectangles (one for each layer):**

1. Click rectangle tool from left sidebar
2. Draw rectangle across top
3. Double-click to add text: "PRESENTATION LAYER"
4. Repeat for 3 more layers:
   - "BUSINESS LOGIC LAYER"
   - "DATA LAYER"
   - "HARDWARE LAYER"

### Step 3: Add Components
**In Presentation Layer:**
- Add 2 smaller rectangles: "Android Mobile App" and "Web Dashboard"

**In Business Logic Layer:**
- Add rectangle: "Firebase Cloud Functions"

**In Data Layer:**
- Add 2 rectangles: "Firebase Realtime Database" and "Cloud Firestore"

**In Hardware Layer:**
- Add rectangle: "ESP32 + GPS Module"

### Step 4: Add Arrows
1. Click arrow tool
2. Connect components with arrows showing data flow
3. Add labels on arrows (double-click arrow)

### Step 5: Style
1. Select all (Ctrl+A)
2. Right panel → Style → Choose colors
3. Make it look professional

### Step 6: Export
1. File → Export as → PNG
2. Resolution: 300 DPI
3. Download

**Time**: 10 minutes

---

## Figure 4.3: Database ER Diagram

### Step 1: Start New Diagram
1. Create New Diagram
2. Choose "Entity Relation" template
3. Name it: "ER_Diagram"

### Step 2: Add Entities
**Add these entities (rectangles):**
1. USER
2. BUS
3. ROUTE
4. LOCATION
5. ALERT

### Step 3: Add Attributes
For each entity, add attributes (ovals):

**USER:**
- userId (PK)
- name
- email
- role
- phone

**BUS:**
- busId (PK)
- busNumber
- registrationNo
- capacity
- status

**ROUTE:**
- routeId (PK)
- routeName
- startPoint
- endPoint
- distance

**LOCATION:**
- locationId (PK)
- busId (FK)
- lat
- lng
- speed
- timestamp

**ALERT:**
- alertId (PK)
- busNo
- type
- timestamp
- location

### Step 4: Add Relationships
Draw diamond shapes between entities:
- USER ←→ BUS (drives)
- BUS ←→ ROUTE (follows)
- BUS ←→ LOCATION (has)
- BUS ←→ ALERT (generates)

### Step 5: Export
File → Export as → PNG (300 DPI)

**Time**: 15 minutes

---

## Figure 4.7: Level 0 DFD (Context Diagram)

### Step 1: Start New Diagram
1. Create New Diagram
2. Choose "Flowchart" template
3. Name it: "DFD_Level0"

### Step 2: Add Central Process
1. Draw large circle in center
2. Label: "Smart College Transport System"

### Step 3: Add External Entities
Draw rectangles around the circle:
- ADMIN (top)
- DRIVER (left)
- STUDENT (right)
- FIREBASE DATABASE (bottom)

### Step 4: Add Data Flows
Draw arrows between entities and system:
- ADMIN → System: "Manage System"
- System → ADMIN: "Alerts & Reports"
- DRIVER → System: "Location Data"
- System → DRIVER: "Route Info"
- STUDENT → System: "Track Bus"
- System → STUDENT: "Bus Location"
- System ←→ FIREBASE: "Store/Retrieve Data"

### Step 5: Export
File → Export as → PNG (300 DPI)

**Time**: 10 minutes

---

## Figure 4.8: Level 1 DFD

### Step 1: Start New Diagram
1. Create New Diagram
2. Choose "Flowchart"
3. Name it: "DFD_Level1"

### Step 2: Add Processes (Circles)
1. **1.0 AUTHENTICATION**
2. **2.0 GPS TRACKING**
3. **3.0 LIVE TRACKING**
4. **4.0 ALERT GENERATION**

### Step 3: Add Data Stores (Parallel lines)
1. **D1: USER DB**
2. **D2: LOCATION DB**
3. **D3: ALERTS DB**

### Step 4: Add External Entities (Rectangles)
1. ADMIN
2. DRIVER
3. STUDENT

### Step 5: Connect with Arrows
- ADMIN/DRIVER/STUDENT → 1.0 Authentication
- 1.0 → D1 User DB
- DRIVER → 2.0 GPS Tracking
- 2.0 → D2 Location DB
- D2 → 3.0 Live Tracking
- 3.0 → STUDENT
- D2 → 4.0 Alert Generation
- 4.0 → D3 Alerts DB
- D3 → ADMIN

### Step 6: Export
File → Export as → PNG (300 DPI)

**Time**: 15 minutes

---

## Figure 4.19: Hardware Circuit Diagram

### Step 1: Start New Diagram
1. Create New Diagram
2. Choose "Electrical" or "Network" template
3. Name it: "Hardware_Circuit"

### Step 2: Add Components
**Draw 2 rectangles:**
1. ESP32 Dev Board (left)
2. NEO-6M GPS Module (right)

### Step 3: Add Pins
**On ESP32 rectangle, add labels:**
- GPIO 16 (RX2)
- GPIO 17 (TX2)
- 3.3V
- GND

**On GPS rectangle, add labels:**
- TX
- RX
- VCC
- GND

### Step 4: Add Connections
Draw lines connecting:
- ESP32 GPIO 16 → GPS TX
- ESP32 GPIO 17 → GPS RX
- ESP32 3.3V → GPS VCC
- ESP32 GND → GPS GND

### Step 5: Add Labels
Add text boxes explaining each connection

### Step 6: Add Power Supply
Draw USB cable connected to ESP32

### Step 7: Export
File → Export as → PNG (300 DPI)

**Time**: 10 minutes

---

## QUICK TIPS FOR DRAW.IO:

### Shortcuts:
- **Ctrl+C / Ctrl+V**: Copy/Paste
- **Ctrl+D**: Duplicate
- **Ctrl+Z**: Undo
- **Ctrl+A**: Select All
- **Delete**: Remove selected

### Alignment:
- Select multiple objects
- Right-click → Arrange → Align
- Choose alignment option

### Colors:
- Select object
- Right panel → Style
- Choose fill color and line color

### Text:
- Double-click any shape to add text
- Use Format panel to change font size

### Connectors:
- Hover over shape edge (blue X appears)
- Click and drag to another shape
- Arrow automatically connects

---

## SAVE YOUR WORK:

### Option 1: Save to Google Drive
- File → Save as
- Choose Google Drive
- Sign in
- Save

### Option 2: Download
- File → Save as
- Choose "Device"
- Save .drawio file

**Always save before exporting!**

---

## ALL DIAGRAMS YOU CAN CREATE:

✅ System Architecture (10 min)
✅ ER Diagram (15 min)
✅ DFD Level 0 (10 min)
✅ DFD Level 1 (15 min)
✅ DFD Level 2 (15 min)
✅ Hardware Circuit (10 min)
✅ Module Architecture (10 min)
✅ Technology Stack (5 min)
✅ Network Diagram (10 min)

**Total Time**: ~2 hours for all diagrams

**You're doing great! Keep going!** 🚀

