# 🛰️ DIY GPS Tracker Guide - NEO-6M + ESP32

## 📦 Complete Shopping List

### **Required Components (WiFi Version):**

| Component | Quantity | Price (₹) | Where to Buy |
|-----------|----------|-----------|--------------|
| **ESP32 DevKit** | 1 | 400-600 | Amazon/Robu.in |
| **NEO-6M GPS Module** | 1 | 400-600 | Amazon/Robu.in |
| **Breadboard** | 1 | 50-100 | Local electronics |
| **Jumper Wires (M-M, M-F)** | 40 pcs | 50-100 | Local electronics |
| **Power Supply 5V 2A** | 1 | 100-200 | Local electronics |
| **Micro USB Cable** | 1 | 50-100 | Local electronics |
| **Antenna for GPS** | 1 | Included | With NEO-6M |

**Total Cost:** ₹1,100-1,700 per tracker

### **Optional (For Mobile Network - No WiFi Needed):**

| Component | Quantity | Price (₹) | Where to Buy |
|-----------|----------|-----------|--------------|
| **SIM800L GSM Module** | 1 | 300-500 | Amazon/Robu.in |
| **SIM Card (Jio/Airtel)** | 1 | 400/year | Jio/Airtel store |
| **Antenna for GSM** | 1 | Included | With SIM800L |

**Note:** ESP32 has built-in WiFi, so GSM module is only needed if you want to use mobile network instead of WiFi.

---

## 🔌 Circuit Connections

### **Basic Setup (WiFi Version):**

**NEO-6M GPS → ESP32:**
```
GPS VCC  → ESP32 3.3V
GPS GND  → ESP32 GND
GPS TX   → ESP32 GPIO16 (RX2)
GPS RX   → ESP32 GPIO17 (TX2)
```

**Power:**
```
ESP32 VIN → 5V Power Supply (or USB)
ESP32 GND → Power Supply GND
```

### **Optional: With GSM Module (For Mobile Network):**

**SIM800L GSM → ESP32:**
```
SIM VCC  → 5V Power Supply
SIM GND  → ESP32 GND + Power Supply GND
SIM TX   → ESP32 GPIO26
SIM RX   → ESP32 GPIO27
SIM RST  → ESP32 GPIO14
```

**Note:** Only add GSM module if you need mobile network connectivity instead of WiFi.

---

## 💻 Arduino Code for ESP32

```cpp
#include <TinyGPS++.h>
#include <HardwareSerial.h>
#include <WiFi.h>
#include <HTTPClient.h>

// GPS Setup
TinyGPSPlus gps;
HardwareSerial GPS_Serial(2); // Use UART2

// WiFi Credentials (for testing)
const char* ssid = "YOUR_WIFI_SSID";
const char* password = "YOUR_WIFI_PASSWORD";

// Firebase URL
const char* serverUrl = "https://smart-college-transport-default-rtdb.firebaseio.com/busLocations/KA-25-B101.json";

// Bus ID
String busId = "KA-25-B101";

void setup() {
  Serial.begin(115200);
  GPS_Serial.begin(9600, SERIAL_8N1, 16, 17); // RX=16, TX=17
  
  // Connect to WiFi
  WiFi.begin(ssid, password);
  Serial.print("Connecting to WiFi");
  while (WiFi.status() != WL_CONNECTED) {
    delay(500);
    Serial.print(".");
  }
  Serial.println("\nWiFi Connected!");
  Serial.println(WiFi.localIP());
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
    
    Serial.printf("Lat: %.6f, Lng: %.6f, Speed: %.2f km/h\n", lat, lng, speed);
    
    // Send to Firebase
    sendToFirebase(lat, lng, speed);
    
    delay(5000); // Update every 5 seconds
  } else {
    Serial.println("Waiting for GPS fix...");
    delay(1000);
  }
}

void sendToFirebase(double lat, double lng, double speed) {
  if (WiFi.status() == WL_CONNECTED) {
    HTTPClient http;
    
    // Prepare JSON data
    String jsonData = "{";
    jsonData += "\"busId\":\"" + busId + "\",";
    jsonData += "\"lat\":" + String(lat, 6) + ",";
    jsonData += "\"lng\":" + String(lng, 6) + ",";
    jsonData += "\"speed\":" + String(speed, 2) + ",";
    jsonData += "\"timestamp\":" + String(millis());
    jsonData += "}";
    
    // Send HTTP PUT request
    http.begin(serverUrl);
    http.addHeader("Content-Type", "application/json");
    
    int httpCode = http.PUT(jsonData);
    
    if (httpCode > 0) {
      Serial.printf("Firebase updated! Code: %d\n", httpCode);
    } else {
      Serial.printf("Firebase error: %s\n", http.errorToString(httpCode).c_str());
    }
    
    http.end();
  }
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

### **Step 2: Install ESP32 Board**
```
1. File → Preferences
2. Additional Board Manager URLs:
   https://dl.espressif.com/dl/package_esp32_index.json
3. Tools → Board → Boards Manager
4. Search "ESP32"
5. Install "ESP32 by Espressif Systems"
```

### **Step 3: Install Libraries**
```
1. Sketch → Include Library → Manage Libraries
2. Search and install:
   - TinyGPS++ by Mikal Hart
   - HTTPClient (built-in)
```

### **Step 4: Connect Components**
```
1. Follow circuit diagram above
2. Connect GPS module to ESP32:
   - GPS VCC → ESP32 3.3V
   - GPS GND → ESP32 GND
   - GPS TX → ESP32 GPIO16
   - GPS RX → ESP32 GPIO17
3. Connect power supply (or just use USB cable)
4. Double-check all connections!
5. Skip GSM module for now (not needed with WiFi)
```

### **Step 5: Upload Code**
```
1. Copy the Arduino code above
2. Update WiFi credentials
3. Update Firebase URL
4. Tools → Board → ESP32 Dev Module
5. Tools → Port → Select your COM port
6. Click Upload button
7. Wait for "Done uploading"
```

### **Step 6: Test**
```
1. Open Serial Monitor (Tools → Serial Monitor)
2. Set baud rate to 115200
3. Take GPS module outside (needs clear sky)
4. Wait 30-60 seconds for GPS fix
5. Should see: "Lat: X.XXX, Lng: Y.YYY"
6. Check Firebase - data should appear!
```

---

## 🧪 Testing Checklist

```
□ ESP32 powers on (LED lights up)
□ GPS module powers on (LED blinks)
□ Serial monitor shows "WiFi Connected"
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
- Verify GPS TX/RX connections
```

### **WiFi Not Connecting:**
```
- Check SSID and password
- Verify WiFi is 2.4GHz (ESP32 doesn't support 5GHz)
- Check WiFi signal strength
```

### **Firebase Not Updating:**
```
- Check Firebase URL is correct
- Verify Firebase rules allow write access
- Check internet connection
- Look at Serial Monitor for error messages
```

---

## 🚀 Next Steps

### **Phase 1: WiFi Testing (Now)**
```
1. Build circuit on breadboard
2. Upload code with WiFi
3. Test indoors with WiFi
4. Verify Firebase updates
5. Check student app
```

### **Phase 2: GSM Module (Later)**
```
1. Add SIM800L module
2. Replace WiFi with GPRS
3. Works anywhere with mobile network
4. No WiFi needed!
```

### **Phase 3: Permanent Installation**
```
1. Solder components on PCB
2. Add weatherproof enclosure
3. Connect to bus 12V power
4. Install in bus
5. Test during actual route
```

---

## 💰 Cost Comparison

| Solution | Cost | Pros | Cons |
|----------|------|------|------|
| **DIY GPS (WiFi)** | ₹1,200-1,700 | Cheap, no SIM needed | Needs WiFi hotspot |
| **DIY GPS (GSM)** | ₹2,000-2,700 | Works anywhere | Needs SIM card |
| **Commercial Tracker** | ₹5,000+ | Ready-made, warranty | Expensive, less control |
| **Phone GPS** | ₹0 | Free, easy | Unreliable, driver dependent |

---

## 📚 Resources

**Buy Components:**
- Robu.in - https://robu.in/
- Amazon India - Search "ESP32 NEO-6M"
- Local electronics market

**Learn More:**
- ESP32 Docs: https://docs.espressif.com/
- TinyGPS++: http://arduiniana.org/libraries/tinygpsplus/
- Firebase REST API: https://firebase.google.com/docs/database/rest

---

## ✅ Summary

**What You're Building:**
- GPS tracker using NEO-6M + ESP32
- Uses ESP32's built-in WiFi (no GSM module needed!)
- Sends location to Firebase every 5 seconds
- Students see live location in app
- Total cost: ~₹1,200-1,700 per tracker

**Timeline:**
- Day 1: Buy components
- Day 2: Assemble circuit
- Day 3: Upload code and test
- Day 4: Install in bus

**Your app is ready - just build the hardware! 🎉**
