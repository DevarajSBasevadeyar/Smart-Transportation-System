# 🛰️ DIY GPS Tracker - Arduino Version

## 📦 Complete Shopping List (Arduino)

### **Required Components:**

| Component | Quantity | Price (₹) | Where to Buy |
|-----------|----------|-----------|--------------|
| **Arduino Uno R3** | 1 | 400-600 | Amazon/Robu.in |
| **NEO-6M GPS Module** | 1 | 400-600 | Amazon/Robu.in |
| **SIM800L GSM Module** | 1 | 300-500 | Amazon/Robu.in |
| **Breadboard (830 points)** | 1 | 50-100 | Local electronics |
| **Jumper Wires Pack (40pcs)** | 1 | 50-100 | Local electronics |
| **9V Battery + Connector** | 1 | 100-150 | Local electronics |
| **USB Cable (A to B)** | 1 | 50-100 | Local electronics |
| **SIM Card (Jio/Airtel)** | 1 | 400/year | Jio/Airtel store |

**Total Cost:** ₹1,750-2,650 per tracker

---

## 🔌 Jumper Wire Usage Explained

### **What You'll Actually Use:**

For GPS Tracker, you need **only 12 wires:**

```
GPS Module:    4 wires (VCC, GND, TX, RX)
GSM Module:    6 wires (VCC, GND, TX, RX, RST, Power)
Power Supply:  2 wires (VCC, GND)
Total:         12 wires
```

### **Why Buy 40 Pieces?**

- ✅ Different lengths (short, medium, long)
- ✅ Different colors (organize by function)
- ✅ Spares for mistakes
- ✅ Future projects
- ✅ Usually sold as 40-pack

### **Color Coding (Recommended):**

```
Red    → Power (VCC, 5V, 3.3V)
Black  → Ground (GND)
Yellow → TX (Transmit)
Green  → RX (Receive)
Blue   → Other signals
White  → Other signals
```

---

## 🔌 Circuit Connections (Arduino)

### **NEO-6M GPS → Arduino:**
```
GPS VCC  → Arduino 5V
GPS GND  → Arduino GND
GPS TX   → Arduino Pin 4 (Software Serial RX)
GPS RX   → Arduino Pin 3 (Software Serial TX)
```

### **SIM800L GSM → Arduino:**
```
SIM VCC  → External 5V (NOT Arduino 5V!)
SIM GND  → Arduino GND + External GND
SIM TX   → Arduino Pin 8
SIM RX   → Arduino Pin 7
SIM RST  → Arduino Pin 9
```

**⚠️ IMPORTANT:** SIM800L needs separate 5V 2A power supply!

### **Power:**
```
Arduino: 9V battery or USB
SIM800L: Separate 5V 2A adapter
```

---

## 💻 Arduino Code

```cpp
#include <SoftwareSerial.h>
#include <TinyGPS++.h>

// GPS Setup
SoftwareSerial GPS_Serial(4, 3); // RX=4, TX=3
TinyGPSPlus gps;

// GSM Setup
SoftwareSerial GSM_Serial(8, 7); // RX=8, TX=7

// Configuration
String busId = "KA-25-B101";
String serverUrl = "smart-college-transport-default-rtdb.firebaseio.com";
String firebasePath = "/busLocations/KA-25-B101.json";

void setup() {
  Serial.begin(9600);
  GPS_Serial.begin(9600);
  GSM_Serial.begin(9600);
  
  Serial.println("GPS Tracker Starting...");
  
  // Initialize GSM
  delay(1000);
  initGSM();
}

void loop() {
  // Read GPS data
  while (GPS_Serial.available() > 0) {
    gps.encode(GPS_Serial.read());
  }
  
  // If GPS has valid location
  if (gps.location.isValid()) {
    double lat = gps.location.lat();
    double lng = gps.location.lng();
    double speed = gps.speed.kmph();
    
    Serial.print("Lat: "); Serial.print(lat, 6);
    Serial.print(" Lng: "); Serial.print(lng, 6);
    Serial.print(" Speed: "); Serial.println(speed);
    
    // Send to Firebase via GPRS
    sendToFirebase(lat, lng, speed);
    
    delay(5000); // Update every 5 seconds
  } else {
    Serial.println("Waiting for GPS fix...");
    delay(1000);
  }
}

void initGSM() {
  Serial.println("Initializing GSM...");
  
  // Test AT command
  sendATCommand("AT", 1000);
  
  // Set SMS mode
  sendATCommand("AT+CMGF=1", 1000);
  
  // Connect to GPRS
  sendATCommand("AT+SAPBR=3,1,\"CONTYPE\",\"GPRS\"", 2000);
  sendATCommand("AT+SAPBR=3,1,\"APN\",\"jionet\"", 2000); // Change for your carrier
  sendATCommand("AT+SAPBR=1,1", 3000);
  sendATCommand("AT+SAPBR=2,1", 2000);
  
  // Initialize HTTP
  sendATCommand("AT+HTTPINIT", 2000);
  sendATCommand("AT+HTTPPARA=\"CID\",1", 1000);
  
  Serial.println("GSM Ready!");
}

void sendToFirebase(double lat, double lng, double speed) {
  // Prepare JSON data
  String jsonData = "{";
  jsonData += "\"busId\":\"" + busId + "\",";
  jsonData += "\"lat\":" + String(lat, 6) + ",";
  jsonData += "\"lng\":" + String(lng, 6) + ",";
  jsonData += "\"speed\":" + String(speed, 2) + ",";
  jsonData += "\"timestamp\":" + String(millis());
  jsonData += "}";
  
  // Set URL
  String url = "https://" + serverUrl + firebasePath;
  sendATCommand("AT+HTTPPARA=\"URL\",\"" + url + "\"", 1000);
  
  // Set content type
  sendATCommand("AT+HTTPPARA=\"CONTENT\",\"application/json\"", 1000);
  
  // Set data
  sendATCommand("AT+HTTPDATA=" + String(jsonData.length()) + ",10000", 2000);
  GSM_Serial.print(jsonData);
  delay(2000);
  
  // Send HTTP PUT request
  sendATCommand("AT+HTTPACTION=1", 5000); // 1 = PUT
  
  // Read response
  sendATCommand("AT+HTTPREAD", 2000);
  
  Serial.println("Data sent to Firebase!");
}

void sendATCommand(String command, int timeout) {
  GSM_Serial.println(command);
  long int time = millis();
  
  while ((time + timeout) > millis()) {
    while (GSM_Serial.available()) {
      char c = GSM_Serial.read();
      Serial.print(c);
    }
  }
  Serial.println();
}
```

---

## 📝 Step-by-Step Assembly

### **Step 1: Install Arduino IDE**
```
1. Download from: https://www.arduino.cc/en/software
2. Install Arduino IDE
3. Open Arduino IDE
```

### **Step 2: Install Libraries**
```
1. Sketch → Include Library → Manage Libraries
2. Search and install:
   - TinyGPS++ by Mikal Hart
   - SoftwareSerial (built-in)
```

### **Step 3: Prepare Breadboard**
```
1. Place breadboard on flat surface
2. Understand breadboard layout:
   - Top/bottom rows: Power rails (+ and -)
   - Middle rows: Connected horizontally
```

### **Step 4: Connect GPS Module**

**Using Jumper Wires:**
```
1. Take RED wire: GPS VCC → Arduino 5V
2. Take BLACK wire: GPS GND → Arduino GND
3. Take YELLOW wire: GPS TX → Arduino Pin 4
4. Take GREEN wire: GPS RX → Arduino Pin 3
```

**Total: 4 wires used**

### **Step 5: Connect GSM Module**

**Using Jumper Wires:**
```
1. Take RED wire: SIM VCC → External 5V power
2. Take BLACK wire: SIM GND → Arduino GND
3. Take YELLOW wire: SIM TX → Arduino Pin 8
4. Take GREEN wire: SIM RX → Arduino Pin 7
5. Take BLUE wire: SIM RST → Arduino Pin 9
6. Take BLACK wire: External GND → Arduino GND
```

**Total: 6 wires used**

### **Step 6: Insert SIM Card**
```
1. Remove SIM800L from breadboard
2. Insert activated SIM card (Jio/Airtel)
3. Make sure SIM has data plan
4. Put module back on breadboard
```

### **Step 7: Upload Code**
```
1. Copy Arduino code above
2. Update APN for your carrier:
   - Jio: "jionet"
   - Airtel: "airtelgprs.com"
   - Vi: "www"
3. Tools → Board → Arduino Uno
4. Tools → Port → Select your COM port
5. Click Upload button (→)
6. Wait for "Done uploading"
```

### **Step 8: Test**
```
1. Open Serial Monitor (Tools → Serial Monitor)
2. Set baud rate to 9600
3. Take GPS outside (needs clear sky)
4. Wait 30-60 seconds for GPS fix
5. Should see: "Lat: X.XXX, Lng: Y.YYY"
6. Check Firebase - data should appear!
```

---

## 🔌 Breadboard Layout Diagram

```
                    BREADBOARD
    ┌─────────────────────────────────────┐
    │  + + + + + + + + + + + + + + + + +  │ ← Power Rail (+)
    │  - - - - - - - - - - - - - - - - -  │ ← Ground Rail (-)
    │                                     │
    │  [NEO-6M GPS Module]                │
    │   VCC GND TX  RX                    │
    │    │   │   │   │                    │
    │    │   │   │   └─────→ Arduino Pin 4
    │    │   │   └─────────→ Arduino Pin 3
    │    │   └─────────────→ Arduino GND
    │    └─────────────────→ Arduino 5V
    │                                     │
    │  [SIM800L GSM Module]               │
    │   VCC GND TX  RX  RST               │
    │    │   │   │   │   │                │
    │    │   │   │   │   └─→ Arduino Pin 9
    │    │   │   │   └─────→ Arduino Pin 7
    │    │   │   └─────────→ Arduino Pin 8
    │    │   └─────────────→ Arduino GND
    │    └─────────────────→ External 5V
    │                                     │
    │  - - - - - - - - - - - - - - - - -  │ ← Ground Rail (-)
    │  + + + + + + + + + + + + + + + + +  │ ← Power Rail (+)
    └─────────────────────────────────────┘
```

---

## 🧪 Testing Checklist

```
□ Arduino powers on (LED lights up)
□ GPS module powers on (LED blinks)
□ GSM module powers on (LED blinks)
□ Serial monitor shows "GPS Tracker Starting..."
□ Serial monitor shows "GSM Ready!"
□ GPS gets fix (takes 30-60 seconds outdoors)
□ Serial monitor shows Lat/Lng
□ Firebase receives data
□ Student app shows bus location
□ Location updates every 5 seconds
```

---

## 🔧 Troubleshooting

### **GPS Not Getting Fix:**
```
- Go outside (GPS needs clear sky view)
- Wait 1-2 minutes for first fix
- Check GPS antenna connection
- Verify GPS TX/RX connections (Pin 4 and 3)
```

### **GSM Not Connecting:**
```
- Check SIM card is inserted correctly
- Verify SIM has active data plan
- Check APN settings for your carrier
- Ensure SIM800L has separate 5V 2A power
```

### **Firebase Not Updating:**
```
- Check Firebase URL is correct
- Verify Firebase rules allow write access
- Check GPRS connection
- Look at Serial Monitor for error messages
```

---

## 💰 Cost Comparison

| Component | Arduino | ESP32 | Difference |
|-----------|---------|-------|------------|
| **Microcontroller** | ₹500 | ₹500 | Same |
| **WiFi Built-in** | ❌ No | ✅ Yes | ESP32 better |
| **Bluetooth** | ❌ No | ✅ Yes | ESP32 better |
| **Power** | Higher | Lower | ESP32 better |
| **Ease of Use** | ✅ Easier | Medium | Arduino easier |
| **Community** | ✅ Huge | Growing | Arduino better |

**Recommendation:** ESP32 is better for this project (WiFi built-in, lower power)

---

## 📚 Resources

**Buy Components:**
- Robu.in - https://robu.in/
- Amazon India - Search "Arduino Uno NEO-6M"
- Local electronics market

**Learn More:**
- Arduino Docs: https://www.arduino.cc/reference/
- TinyGPS++: http://arduiniana.org/libraries/tinygpsplus/
- SIM800L Guide: https://lastminuteengineers.com/sim800l-gsm-module-arduino-tutorial/

---

## ✅ Summary

**Jumper Wires:**
- Used to connect components without soldering
- Need only 12 wires for GPS tracker
- Buy 40-pack for variety and spares
- Color-code for easy identification

**Arduino vs ESP32:**
- Arduino: Easier for beginners
- ESP32: Better for this project (WiFi built-in)
- Both work with same GPS/GSM modules

**Your GPS tracker is ready to build! 🎉**
