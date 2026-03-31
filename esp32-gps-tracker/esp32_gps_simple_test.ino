/*
 * ESP32 GPS Tracker - SIMPLE TEST VERSION
 * Test WiFi and GPS without Firebase first
 * 
 * Wiring:
 * NEO-6M VCC -> ESP32 3.3V
 * NEO-6M GND -> ESP32 GND
 * NEO-6M TX  -> ESP32 RX2
 * NEO-6M RX  -> ESP32 TX2
 */

#include <WiFi.h>
#include <TinyGPSPlus.h>
#include <HardwareSerial.h>

// WiFi Configuration
#define WIFI_SSID "Galaxy F14 5G 1FFA"
#define WIFI_PASSWORD "ddddssss"

// Bus Configuration
#define BUS_ID "KA-63-A-2501"

// GPS Serial Connection
HardwareSerial gpsSerial(2);
TinyGPSPlus gps;

// Tracking variables
unsigned long lastUpdate = 0;
const unsigned long UPDATE_INTERVAL = 5000;
bool wifiConnected = false;

void setup() {
  Serial.begin(115200);
  gpsSerial.begin(9600, SERIAL_8N1, 16, 17); // RX=16, TX=17
  
  Serial.println("\n=================================");
  Serial.println("ESP32 GPS Tracker - TEST MODE");
  Serial.println("=================================");
  Serial.print("Bus ID: ");
  Serial.println(BUS_ID);
  
  // Connect to WiFi
  connectWiFi();
  
  Serial.println("\nWaiting for GPS signal...");
  Serial.println("(Take device OUTDOORS - GPS doesn't work indoors!)");
}

void loop() {
  // Read GPS data
  while (gpsSerial.available() > 0) {
    gps.encode(gpsSerial.read());
  }
  
  // Check WiFi connection
  if (WiFi.status() != WL_CONNECTED) {
    wifiConnected = false;
    Serial.println("WiFi disconnected! Reconnecting...");
    connectWiFi();
  }
  
  // Display location every UPDATE_INTERVAL
  if (millis() - lastUpdate >= UPDATE_INTERVAL) {
    lastUpdate = millis();
    
    if (gps.location.isValid()) {
      displayGPSData();
    } else {
      Serial.print("Waiting for GPS fix... (Satellites: ");
      Serial.print(gps.satellites.value());
      Serial.println(")");
      
      if (gps.satellites.value() == 0) {
        Serial.println("⚠️  No satellites detected - Make sure you're OUTDOORS!");
      }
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
    Serial.print("IP Address: ");
    Serial.println(WiFi.localIP());
    Serial.print("Signal Strength: ");
    Serial.print(WiFi.RSSI());
    Serial.println(" dBm");
  } else {
    Serial.println("\n✗ WiFi Connection Failed!");
    Serial.println("Check WiFi name and password");
  }
}

void displayGPSData() {
  double latitude = gps.location.lat();
  double longitude = gps.location.lng();
  float speed = gps.speed.kmph();
  int satellites = gps.satellites.value();
  float altitude = gps.altitude.meters();
  
  Serial.println("\n========== GPS DATA ==========");
  Serial.print("Bus ID: ");
  Serial.println(BUS_ID);
  Serial.print("Latitude:  ");
  Serial.println(latitude, 6);
  Serial.print("Longitude: ");
  Serial.println(longitude, 6);
  Serial.print("Speed:     ");
  Serial.print(speed);
  Serial.println(" km/h");
  Serial.print("Altitude:  ");
  Serial.print(altitude);
  Serial.println(" m");
  Serial.print("Satellites: ");
  Serial.println(satellites);
  
  // Display Google Maps link
  Serial.print("Google Maps: https://www.google.com/maps?q=");
  Serial.print(latitude, 6);
  Serial.print(",");
  Serial.println(longitude, 6);
  
  Serial.println("==============================\n");
  
  Serial.println("✓ GPS is working perfectly!");
  Serial.println("✓ WiFi is connected!");
  Serial.println("✓ Ready for Firebase integration!");
}
