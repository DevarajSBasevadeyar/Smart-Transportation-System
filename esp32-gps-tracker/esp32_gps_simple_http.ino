/*
 * ESP32 GPS Tracker - SIMPLIFIED VERSION (No Firebase Library Required)
 * Uses HTTP requests to send data to Firebase
 * 
 * Wiring:
 * NEO-6M VCC -> ESP32 3.3V
 * NEO-6M GND -> ESP32 GND
 * NEO-6M TX  -> ESP32 GPIO16 (RX2)
 * NEO-6M RX  -> ESP32 GPIO17 (TX2)
 */

#include <WiFi.h>
#include <HTTPClient.h>
#include <TinyGPSPlus.h>
#include <HardwareSerial.h>

// ============ CONFIGURATION - EDIT THESE ============
#define WIFI_SSID "Galaxy F14 5G 1FFA"       // Your WiFi name
#define WIFI_PASSWORD "ddddssss"             // Your WiFi password

// Firebase Configuration
#define FIREBASE_HOST "smart-transportation-sys-99408-default-rtdb.asia-southeast1.firebasedatabase.app"

// Bus Configuration - CHANGE THIS FOR EACH BUS
#define BUS_ID "KA-63-A-2501"  // ← CHANGE THIS for each bus
// ====================================================

// GPS Serial Connection
HardwareSerial gpsSerial(2);
TinyGPSPlus gps;

// Tracking variables
unsigned long lastUpdate = 0;
const unsigned long UPDATE_INTERVAL = 5000; // 5 seconds
bool wifiConnected = false;

void setup() {
  Serial.begin(115200);
  gpsSerial.begin(9600, SERIAL_8N1, 16, 17); // RX=16, TX=17
  
  Serial.println("\n=================================");
  Serial.println("ESP32 GPS Tracker Starting...");
  Serial.println("Simplified HTTP Version");
  Serial.println("=================================");
  
  connectWiFi();
  
  Serial.println("\nWaiting for GPS signal...");
  Serial.println("(Go outdoors, wait 1-2 minutes)");
}

void loop() {
  // Read GPS data
  while (gpsSerial.available() > 0) {
    gps.encode(gpsSerial.read());
  }
  
  // Check WiFi
  if (WiFi.status() != WL_CONNECTED) {
    wifiConnected = false;
    Serial.println("WiFi disconnected! Reconnecting...");
    connectWiFi();
  }
  
  // Send location update
  if (millis() - lastUpdate >= UPDATE_INTERVAL) {
    lastUpdate = millis();
    
    if (gps.location.isValid()) {
      sendLocationToFirebase();
    } else {
      Serial.print("Waiting for GPS... Satellites: ");
      Serial.println(gps.satellites.value());
    }
  }
}

void connectWiFi() {
  Serial.print("\nConnecting to WiFi: ");
  Serial.println(WIFI_SSID);
  
  WiFi.begin(WIFI_SSID, WIFI_PASSWORD);
  
  int attempts = 0;
  while (WiFi.status() != WL_CONNECTED && attempts < 20) {
    delay(500);
    Serial.print(".");
    attempts++;
  }
  
  if (WiFi.status() == WL_CONNECTED) {
    wifiConnected = true;
    Serial.println("\n✓ WiFi Connected!");
    Serial.print("IP: ");
    Serial.println(WiFi.localIP());
  } else {
    Serial.println("\n✗ WiFi Failed!");
  }
}

void sendLocationToFirebase() {
  if (!wifiConnected) {
    Serial.println("Cannot send: WiFi not connected");
    return;
  }
  
  double latitude = gps.location.lat();
  double longitude = gps.location.lng();
  float speed = gps.speed.kmph();
  int satellites = gps.satellites.value();
  
  Serial.println("\n--- GPS Data ---");
  Serial.print("Lat: "); Serial.println(latitude, 6);
  Serial.print("Lng: "); Serial.println(longitude, 6);
  Serial.print("Speed: "); Serial.print(speed); Serial.println(" km/h");
  Serial.print("Satellites: "); Serial.println(satellites);
  
  // Create JSON data
  String jsonData = "{";
  jsonData += "\"lat\":" + String(latitude, 6) + ",";
  jsonData += "\"lng\":" + String(longitude, 6) + ",";
  jsonData += "\"speed\":" + String(speed, 2) + ",";
  jsonData += "\"timestamp\":" + String(millis()) + ",";
  jsonData += "\"busId\":\"" + String(BUS_ID) + "\"";
  jsonData += "}";
  
  // Send to Firebase using HTTP PATCH (better for updates)
  HTTPClient http;
  String url = "https://" + String(FIREBASE_HOST) + "/busLocations/" + String(BUS_ID) + ".json";
  
  http.begin(url);
  http.addHeader("Content-Type", "application/json");
  
  // Use PATCH instead of PUT for partial updates
  int httpCode = http.PATCH(jsonData);
  
  if (httpCode > 0) {
    if (httpCode == HTTP_CODE_OK) {
      Serial.println("✓ Data sent successfully!");
    } else {
      Serial.print("✓ Sent with code: ");
      Serial.println(httpCode);
    }
  } else {
    Serial.print("✗ Send failed: ");
    Serial.println(http.errorToString(httpCode));
  }
  
  http.end();
  Serial.println("--- Update Complete ---\n");
}
