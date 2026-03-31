# CHAPTER 5: IMPLEMENTATION

---

## 5.1 DEVELOPMENT ENVIRONMENT SETUP

### 5.1.1 Hardware Requirements

**Minimum System Requirements:**
- Processor: Intel Core i5 or equivalent
- RAM: 8 GB (16 GB recommended)
- Storage: 20 GB free space (SSD recommended)
- Operating System: Windows 10/11, macOS, or Linux

**IoT Hardware Components:**
- ESP32 Development Board
- NEO-6M GPS Module
- Jumper Wires (Female-to-Female)
- USB Cable (Micro-USB or USB-C)
- Power Supply (5V, 2A)
- Breadboard (optional for prototyping)

### 5.1.2 Software Requirements

**Development Tools:**

1. **Android Studio**
   - Version: Arctic Fox or later
   - Download: https://developer.android.com/studio
   - Purpose: Android application development

2. **Arduino IDE**
   - Version: 1.8.19 or later
   - Download: https://www.arduino.cc/en/software
   - Purpose: ESP32 firmware development

3. **Node.js**
   - Version: 14.x or later
   - Download: https://nodejs.org/
   - Purpose: Firebase Functions and web dashboard

4. **Git**
   - Version: Latest
   - Download: https://git-scm.com/
   - Purpose: Version control


### 5.1.3 Android Studio Setup

**Step 1: Install Android Studio**
```bash
# Download from official website
# Install with default settings
# Accept SDK licenses
```

**Step 2: Configure SDK**
- Open Android Studio
- Go to Tools → SDK Manager
- Install:
  - Android SDK Platform 33 (Android 13)
  - Android SDK Build-Tools
  - Google Play Services
  - Android Emulator

**Step 3: Install Required Plugins**
- Kotlin Plugin (pre-installed)
- Firebase Plugin
- Google Services Plugin

**Step 4: Configure Gradle**
```gradle
// Project-level build.gradle
buildscript {
    ext.kotlin_version = "1.8.0"
    dependencies {
        classpath 'com.android.tools.build:gradle:8.0.0'
        classpath "org.jetbrains.kotlin:kotlin-gradle-plugin:$kotlin_version"
        classpath 'com.google.gms:google-services:4.3.15'
    }
}
```

### 5.1.4 Arduino IDE Setup for ESP32

**Step 1: Install Arduino IDE**
- Download and install from arduino.cc
- Launch Arduino IDE

**Step 2: Add ESP32 Board Support**
1. Open File → Preferences
2. Add to "Additional Board Manager URLs":
```
https://dl.espressif.com/dl/package_esp32_index.json
```
3. Go to Tools → Board → Boards Manager
4. Search "ESP32" and install "ESP32 by Espressif Systems"

**Step 3: Install Required Libraries**
```
Tools → Manage Libraries → Install:
- TinyGPS++ (by Mikal Hart)
- WiFi (built-in)
- HTTPClient (built-in)
- ArduinoJson (by Benoit Blanchon)
```

**Step 4: Configure Board Settings**
```
Tools → Board → ESP32 Arduino → ESP32 Dev Module
Tools → Upload Speed → 115200
Tools → Flash Frequency → 80MHz
Tools → Port → [Select your COM port]
```

### 5.1.5 Firebase Setup

**Step 1: Create Firebase Project**
1. Go to https://console.firebase.google.com/
2. Click "Add Project"
3. Enter project name: "smart-college-transport"
4. Enable Google Analytics (optional)
5. Create project

**Step 2: Enable Services**
- Authentication → Enable Email/Password
- Realtime Database → Create database
- Cloud Firestore → Create database
- Storage → Enable

**Step 3: Download Configuration Files**
- For Android: Download `google-services.json`
- Place in `app/` directory

**Step 4: Set Database Rules**
```json
// Realtime Database Rules
{
  "rules": {
    "busLocations": {
      "$busId": {
        ".read": "auth != null",
        ".write": "auth != null"
      }
    }
  }
}
```

### 5.1.6 Development Environment Verification

**Verify Android Setup:**
```bash
# Check Android SDK
android --version

# Check Gradle
gradle --version

# List connected devices
adb devices
```

**Verify ESP32 Setup:**
```cpp
// Upload test sketch
void setup() {
  Serial.begin(115200);
  Serial.println("ESP32 Test");
}

void loop() {
  delay(1000);
}
```

**Verify Firebase Connection:**
```kotlin
// Test Firebase connection
FirebaseApp.initializeApp(this)
val database = FirebaseDatabase.getInstance()
Log.d("Firebase", "Connected successfully")
```



---

## 5.2 ANDROID APPLICATION DEVELOPMENT

### 5.2.1 Project Structure

```
SmartCollegeTransport/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/college/smarttransport/
│   │   │   │   ├── ui/
│   │   │   │   │   ├── auth/
│   │   │   │   │   │   └── LoginActivity.kt
│   │   │   │   │   ├── admin/
│   │   │   │   │   │   ├── AdminDashboardActivity.kt
│   │   │   │   │   │   └── OperationsAlertsActivity.kt
│   │   │   │   │   ├── driver/
│   │   │   │   │   │   └── DriverTrackingActivity.kt
│   │   │   │   │   └── user/
│   │   │   │   │       ├── UserDashboardActivity.kt
│   │   │   │   │       └── LiveTrackingActivity.kt
│   │   │   │   ├── data/
│   │   │   │   │   ├── models/
│   │   │   │   │   │   ├── User.kt
│   │   │   │   │   │   ├── Bus.kt
│   │   │   │   │   │   ├── Route.kt
│   │   │   │   │   │   └── BusLocation.kt
│   │   │   │   │   └── repository/
│   │   │   │   │       ├── AuthRepository.kt
│   │   │   │   │       ├── BusLocationRepository.kt
│   │   │   │   │       └── RouteRepository.kt
│   │   │   │   └── utils/
│   │   │   │       ├── LocationHelper.kt
│   │   │   │       └── Constants.kt
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   ├── drawable/
│   │   │   │   └── values/
│   │   │   └── AndroidManifest.xml
│   ├── build.gradle
│   └── google-services.json
└── build.gradle
```

### 5.2.2 Gradle Configuration

**App-level build.gradle:**
```gradle
plugins {
    id 'com.android.application'
    id 'org.jetbrains.kotlin.android'
    id 'com.google.gms.google-services'
}

android {
    namespace 'com.college.smarttransport'
    compileSdk 33

    defaultConfig {
        applicationId "com.college.smarttransport"
        minSdk 24
        targetSdk 33
        versionCode 1
        versionName "1.0"
    }

    buildTypes {
        release {
            minifyEnabled false
            proguardFiles getDefaultProguardFile('proguard-android-optimize.txt'),
                         'proguard-rules.pro'
        }
    }

    buildFeatures {
        viewBinding true
    }

    compileOptions {
        sourceCompatibility JavaVersion.VERSION_1_8
        targetCompatibility JavaVersion.VERSION_1_8
    }

    kotlinOptions {
        jvmTarget = '1.8'
    }
}

dependencies {
    // Core Android
    implementation 'androidx.core:core-ktx:1.10.1'
    implementation 'androidx.appcompat:appcompat:1.6.1'
    implementation 'com.google.android.material:material:1.9.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'

    // Firebase
    implementation platform('com.google.firebase:firebase-bom:32.2.0')
    implementation 'com.google.firebase:firebase-auth-ktx'
    implementation 'com.google.firebase:firebase-database-ktx'
    implementation 'com.google.firebase:firebase-firestore-ktx'
    implementation 'com.google.firebase:firebase-messaging-ktx'

    // Google Maps
    implementation 'com.google.android.gms:play-services-maps:18.1.0'
    implementation 'com.google.android.gms:play-services-location:21.0.1'

    // Lifecycle
    implementation 'androidx.lifecycle:lifecycle-runtime-ktx:2.6.1'
    implementation 'androidx.lifecycle:lifecycle-viewmodel-ktx:2.6.1'

    // Coroutines
    implementation 'org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.1'
    implementation 'org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.7.1'

    // RecyclerView
    implementation 'androidx.recyclerview:recyclerview:1.3.1'

    // Testing
    testImplementation 'junit:junit:4.13.2'
    androidTestImplementation 'androidx.test.ext:junit:1.1.5'
    androidTestImplementation 'androidx.test.espresso:espresso-core:3.5.1'
}
```


### 5.2.3 AndroidManifest.xml Configuration

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">

    <!-- Permissions -->
    <uses-permission android:name="android.permission.INTERNET" />
    <uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
    <uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
    <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
    <uses-permission android:name="android.permission.FOREGROUND_SERVICE" />

    <application
        android:allowBackup="true"
        android:dataExtractionRules="@xml/data_extraction_rules"
        android:fullBackupContent="@xml/backup_rules"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.SmartCollegeTransport"
        tools:targetApi="31">

        <!-- Google Maps API Key -->
        <meta-data
            android:name="com.google.android.geo.API_KEY"
            android:value="YOUR_GOOGLE_MAPS_API_KEY" />

        <!-- Activities -->
        <activity
            android:name=".ui.auth.LoginActivity"
            android:exported="true"
            android:theme="@style/Theme.SmartCollegeTransport.NoActionBar">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>

        <activity
            android:name=".ui.admin.AdminDashboardActivity"
            android:exported="false" />

        <activity
            android:name=".ui.driver.DriverTrackingActivity"
            android:exported="false" />

        <activity
            android:name=".ui.user.UserDashboardActivity"
            android:exported="false" />

        <activity
            android:name=".ui.user.LiveTrackingActivity"
            android:exported="false" />

        <activity
            android:name=".ui.admin.OperationsAlertsActivity"
            android:exported="false" />

        <!-- Location Service -->
        <service
            android:name=".services.LocationTrackingService"
            android:enabled="true"
            android:exported="false"
            android:foregroundServiceType="location" />

    </application>

</manifest>
```

### 5.2.4 Data Models Implementation

**User Model:**
```kotlin
package com.college.smarttransport.data.models

data class User(
    val userId: String = "",
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val role: UserRole = UserRole.STUDENT,
    val busAssigned: String = "",
    val routeId: String = "",
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)

enum class UserRole {
    ADMIN,
    DRIVER,
    STUDENT
}
```

**Bus Model:**
```kotlin
package com.college.smarttransport.data.models

data class Bus(
    val busId: String = "",
    val busNumber: String = "",
    val registrationNo: String = "",
    val capacity: Int = 0,
    val driverId: String = "",
    val routeId: String = "",
    val status: BusStatus = BusStatus.INACTIVE,
    val lastMaintenance: Long = 0L,
    val features: List<String> = emptyList()
)

enum class BusStatus {
    ACTIVE,
    INACTIVE,
    MAINTENANCE
}
```

**BusLocation Model:**
```kotlin
package com.college.smarttransport.data.models

data class BusLocation(
    val busId: String = "",
    val lat: Double = 0.0,
    val lng: Double = 0.0,
    val speed: Double = 0.0,
    val timestamp: Long = System.currentTimeMillis(),
    val status: String = "active"
)

data class LatLng(
    val lat: Double = 0.0,
    val lng: Double = 0.0
)
```

**Route Model:**
```kotlin
package com.college.smarttransport.data.models

data class Route(
    val routeId: String = "",
    val routeName: String = "",
    val startPoint: String = "",
    val endPoint: String = "",
    val stops: List<Stop> = emptyList(),
    val distance: Double = 0.0,
    val estimatedDuration: Int = 0,
    val isActive: Boolean = true
)

data class Stop(
    val name: String = "",
    val lat: Double = 0.0,
    val lng: Double = 0.0,
    val sequence: Int = 0,
    val estimatedTime: String = ""
)
```

**Alert Model:**
```kotlin
package com.college.smarttransport.data.models

data class OperationAlert(
    val id: String = "",
    val busNo: String = "",
    val type: AlertType = AlertType.OVERSPEEDING,
    val timestamp: Long = System.currentTimeMillis(),
    val location: LatLng = LatLng(),
    val details: String = "",
    val severity: AlertSeverity = AlertSeverity.MEDIUM,
    val isResolved: Boolean = false
)

enum class AlertType {
    OVERSPEEDING,
    ROUTE_DEVIATION,
    PROLONGED_STOP,
    MAINTENANCE_DUE
}

enum class AlertSeverity {
    LOW,
    MEDIUM,
    HIGH,
    CRITICAL
}
```


### 5.2.5 Repository Pattern Implementation

**AuthRepository:**
```kotlin
package com.college.smarttransport.data.repository

import com.college.smarttransport.data.models.User
import com.college.smarttransport.data.models.UserRole
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class AuthRepository {
    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()

    suspend fun login(email: String, password: String): Result<User> {
        return try {
            val authResult = auth.signInWithEmailAndPassword(email, password).await()
            val userId = authResult.user?.uid ?: throw Exception("User ID not found")
            
            val userDoc = firestore.collection("users")
                .document(userId)
                .get()
                .await()
            
            val user = userDoc.toObject(User::class.java)
                ?: throw Exception("User data not found")
            
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun register(user: User, password: String): Result<String> {
        return try {
            val authResult = auth.createUserWithEmailAndPassword(user.email, password).await()
            val userId = authResult.user?.uid ?: throw Exception("Failed to create user")
            
            val userWithId = user.copy(userId = userId)
            firestore.collection("users")
                .document(userId)
                .set(userWithId)
                .await()
            
            Result.success(userId)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun logout() {
        auth.signOut()
    }

    fun getCurrentUserId(): String? {
        return auth.currentUser?.uid
    }

    suspend fun getUserRole(userId: String): UserRole? {
        return try {
            val doc = firestore.collection("users")
                .document(userId)
                .get()
                .await()
            doc.toObject(User::class.java)?.role
        } catch (e: Exception) {
            null
        }
    }
}
```

**BusLocationRepository:**
```kotlin
package com.college.smarttransport.data.repository

import com.college.smarttransport.data.models.BusLocation
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class BusLocationRepository {
    private val database = FirebaseDatabase.getInstance()
    private val locationsRef = database.getReference("busLocations")

    fun getBusLocationRealtime(busId: String): Flow<BusLocation?> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val location = snapshot.getValue(BusLocation::class.java)
                trySend(location)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }

        locationsRef.child(busId).addValueEventListener(listener)

        awaitClose {
            locationsRef.child(busId).removeEventListener(listener)
        }
    }

    fun getAllBusLocationsRealtime(): Flow<Map<String, BusLocation>> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val locations = mutableMapOf<String, BusLocation>()
                snapshot.children.forEach { child ->
                    val location = child.getValue(BusLocation::class.java)
                    if (location != null) {
                        locations[child.key ?: ""] = location
                    }
                }
                trySend(locations)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }

        locationsRef.addValueEventListener(listener)

        awaitClose {
            locationsRef.removeEventListener(listener)
        }
    }

    suspend fun updateBusLocation(busId: String, location: BusLocation): Boolean {
        return try {
            locationsRef.child(busId).setValue(location).await()
            true
        } catch (e: Exception) {
            false
        }
    }

    suspend fun getBusLocation(busId: String): BusLocation? {
        return try {
            val snapshot = locationsRef.child(busId).get().await()
            snapshot.getValue(BusLocation::class.java)
        } catch (e: Exception) {
            null
        }
    }
}
```


### 5.2.6 Activity Implementation Examples

**LoginActivity:**
```kotlin
package com.college.smarttransport.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.college.smarttransport.data.models.UserRole
import com.college.smarttransport.data.repository.AuthRepository
import com.college.smarttransport.databinding.ActivityLoginBinding
import com.college.smarttransport.ui.admin.AdminDashboardActivity
import com.college.smarttransport.ui.driver.DriverTrackingActivity
import com.college.smarttransport.ui.user.UserDashboardActivity
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private val authRepository = AuthRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
        checkExistingSession()
    }

    private fun setupClickListeners() {
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (validateInput(email, password)) {
                performLogin(email, password)
            }
        }
    }

    private fun validateInput(email: String, password: String): Boolean {
        if (email.isEmpty()) {
            binding.etEmail.error = "Email is required"
            return false
        }
        if (password.isEmpty()) {
            binding.etPassword.error = "Password is required"
            return false
        }
        return true
    }

    private fun performLogin(email: String, password: String) {
        binding.progressBar.visibility = android.view.View.VISIBLE
        binding.btnLogin.isEnabled = false

        lifecycleScope.launch {
            val result = authRepository.login(email, password)
            
            binding.progressBar.visibility = android.view.View.GONE
            binding.btnLogin.isEnabled = true

            result.onSuccess { user ->
                navigateToRoleDashboard(user.role)
            }.onFailure { exception ->
                Toast.makeText(
                    this@LoginActivity,
                    "Login failed: ${exception.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun navigateToRoleDashboard(role: UserRole) {
        val intent = when (role) {
            UserRole.ADMIN -> Intent(this, AdminDashboardActivity::class.java)
            UserRole.DRIVER -> Intent(this, DriverTrackingActivity::class.java)
            UserRole.STUDENT -> Intent(this, UserDashboardActivity::class.java)
        }
        startActivity(intent)
        finish()
    }

    private fun checkExistingSession() {
        val userId = authRepository.getCurrentUserId()
        if (userId != null) {
            lifecycleScope.launch {
                val role = authRepository.getUserRole(userId)
                role?.let { navigateToRoleDashboard(it) }
            }
        }
    }
}
```


**LiveTrackingActivity:**
```kotlin
package com.college.smarttransport.ui.user

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.college.smarttransport.R
import com.college.smarttransport.data.models.BusLocation
import com.college.smarttransport.data.repository.BusLocationRepository
import com.college.smarttransport.databinding.ActivityLiveTrackingBinding
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.Marker
import com.google.android.gms.maps.model.MarkerOptions
import kotlinx.coroutines.launch

class LiveTrackingActivity : AppCompatActivity(), OnMapReadyCallback {
    private lateinit var binding: ActivityLiveTrackingBinding
    private lateinit var googleMap: GoogleMap
    private val locationRepository = BusLocationRepository()
    private var busMarker: Marker? = null
    private var busId: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLiveTrackingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        busId = intent.getStringExtra("BUS_ID") ?: "bus01"

        setupMap()
        setupToolbar()
    }

    private fun setupMap() {
        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.mapFragment) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            title = "Track Bus $busId"
            setDisplayHomeAsUpEnabled(true)
        }
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        
        // Configure map settings
        googleMap.uiSettings.apply {
            isZoomControlsEnabled = true
            isCompassEnabled = true
            isMyLocationButtonEnabled = true
        }

        // Set default location (Dharwad, Karnataka)
        val defaultLocation = LatLng(15.3647, 75.1240)
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(defaultLocation, 13f))

        // Start listening to bus location updates
        startLocationUpdates()
    }

    private fun startLocationUpdates() {
        lifecycleScope.launch {
            locationRepository.getBusLocationRealtime(busId).collect { location ->
                location?.let { updateBusMarker(it) }
            }
        }
    }

    private fun updateBusMarker(location: BusLocation) {
        val position = LatLng(location.lat, location.lng)

        if (busMarker == null) {
            // Create new marker
            val markerOptions = MarkerOptions()
                .position(position)
                .title("Bus $busId")
                .snippet("Speed: ${location.speed} km/h")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE))

            busMarker = googleMap.addMarker(markerOptions)
            googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(position, 15f))
        } else {
            // Update existing marker
            busMarker?.position = position
            busMarker?.snippet = "Speed: ${location.speed} km/h"
        }

        // Update UI
        binding.tvSpeed.text = "Speed: ${String.format("%.1f", location.speed)} km/h"
        binding.tvLastUpdate.text = "Updated: ${getTimeAgo(location.timestamp)}"
    }

    private fun getTimeAgo(timestamp: Long): String {
        val diff = System.currentTimeMillis() - timestamp
        val seconds = diff / 1000
        return when {
            seconds < 60 -> "$seconds seconds ago"
            seconds < 3600 -> "${seconds / 60} minutes ago"
            else -> "${seconds / 3600} hours ago"
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
```



---

## 5.3 IOT HARDWARE IMPLEMENTATION

### 5.3.1 Hardware Components and Specifications

**ESP32 Development Board:**
- Microcontroller: ESP32-WROOM-32
- CPU: Dual-core Xtensa 32-bit LX6
- Clock Speed: 240 MHz
- RAM: 520 KB SRAM
- Flash: 4 MB
- WiFi: 802.11 b/g/n
- Bluetooth: v4.2 BR/EDR and BLE
- GPIO Pins: 34
- Operating Voltage: 3.3V
- Input Voltage: 5V (via USB)

**NEO-6M GPS Module:**
- Chipset: u-blox NEO-6M
- Frequency: L1 (1575.42 MHz)
- Channels: 50
- Update Rate: 5 Hz (default 1 Hz)
- Accuracy: 2.5m CEP
- Cold Start: 27s
- Hot Start: 1s
- Sensitivity: -161 dBm
- Operating Voltage: 3.3V - 5V
- Current Consumption: 45mA

### 5.3.2 Circuit Diagram and Wiring

```
ESP32 Pin Connections:
┌─────────────────────────────────────────────────────────┐
│                                                         │
│  ESP32 Dev Board              NEO-6M GPS Module         │
│  ┌──────────────┐            ┌──────────────┐          │
│  │              │            │              │          │
│  │  GPIO 16 (RX)├───────────►│  TX          │          │
│  │              │            │              │          │
│  │  GPIO 17 (TX)│◄───────────┤  RX          │          │
│  │              │            │              │          │
│  │  3.3V        ├───────────►│  VCC         │          │
│  │              │            │              │          │
│  │  GND         ├───────────►│  GND         │          │
│  │              │            │              │          │
│  └──────────────┘            └──────────────┘          │
│                                                         │
│  Power Supply:                                          │
│  USB Cable (5V) → ESP32 → 3.3V Regulator → GPS Module  │
│                                                         │
└─────────────────────────────────────────────────────────┘

Pin Mapping Table:
┌──────────────┬──────────────┬─────────────────────┐
│ ESP32 Pin    │ GPS Pin      │ Function            │
├──────────────┼──────────────┼─────────────────────┤
│ GPIO 16 (RX2)│ TX           │ Receive GPS data    │
│ GPIO 17 (TX2)│ RX           │ Send commands       │
│ 3.3V         │ VCC          │ Power supply        │
│ GND          │ GND          │ Ground              │
└──────────────┴──────────────┴─────────────────────┘
```

### 5.3.3 Hardware Assembly Steps

**Step 1: Prepare Components**
- ESP32 Development Board
- NEO-6M GPS Module with antenna
- 4 Female-to-Female jumper wires
- USB cable for programming
- Breadboard (optional)

**Step 2: Connect GPS to ESP32**
```
1. Connect GPS VCC to ESP32 3.3V pin
2. Connect GPS GND to ESP32 GND pin
3. Connect GPS TX to ESP32 GPIO 16 (RX2)
4. Connect GPS RX to ESP32 GPIO 17 (TX2)
```

**Step 3: Verify Connections**
- Double-check all connections
- Ensure no loose wires
- Verify polarity (VCC and GND)

**Step 4: Power Up**
- Connect ESP32 to computer via USB
- GPS module LED should blink (searching for satellites)
- ESP32 power LED should be ON


### 5.3.4 ESP32 Firmware Implementation

**Complete ESP32 GPS Tracker Code:**
```cpp
#include <WiFi.h>
#include <HTTPClient.h>
#include <TinyGPS++.h>
#include <HardwareSerial.h>

// WiFi Credentials
const char* ssid = "YOUR_WIFI_SSID";
const char* password = "YOUR_WIFI_PASSWORD";

// Firebase Configuration
const char* firebaseHost = "https://your-project.firebaseio.com";
const char* firebaseAuth = "YOUR_FIREBASE_AUTH_TOKEN";

// Bus Configuration
const char* busId = "bus01";

// GPS Configuration
#define GPS_RX_PIN 16
#define GPS_TX_PIN 17
#define GPS_BAUD 9600

// Create GPS object
TinyGPSPlus gps;
HardwareSerial gpsSerial(2);

// Variables
double lastLat = 0.0;
double lastLng = 0.0;
unsigned long lastTime = 0;
double currentSpeed = 0.0;

void setup() {
  Serial.begin(115200);
  Serial.println("ESP32 GPS Tracker Starting...");
  
  // Initialize GPS
  gpsSerial.begin(GPS_BAUD, SERIAL_8N1, GPS_RX_PIN, GPS_TX_PIN);
  Serial.println("GPS initialized");
  
  // Connect to WiFi
  connectToWiFi();
}

void loop() {
  // Read GPS data
  while (gpsSerial.available() > 0) {
    if (gps.encode(gpsSerial.read())) {
      if (gps.location.isValid()) {
        processGPSData();
      }
    }
  }
  
  // Check GPS timeout
  if (millis() > 5000 && gps.charsProcessed() < 10) {
    Serial.println("No GPS data received. Check wiring.");
  }
  
  delay(1000);
}

void connectToWiFi() {
  Serial.print("Connecting to WiFi");
  WiFi.begin(ssid, password);
  
  int attempts = 0;
  while (WiFi.status() != WL_CONNECTED && attempts < 20) {
    delay(500);
    Serial.print(".");
    attempts++;
  }
  
  if (WiFi.status() == WL_CONNECTED) {
    Serial.println("\nWiFi connected!");
    Serial.print("IP Address: ");
    Serial.println(WiFi.localIP());
  } else {
    Serial.println("\nWiFi connection failed!");
  }
}

void processGPSData() {
  double lat = gps.location.lat();
  double lng = gps.location.lng();
  int satellites = gps.satellites.value();
  
  // Calculate speed
  if (lastLat != 0.0 && lastLng != 0.0) {
    currentSpeed = calculateSpeed(lastLat, lastLng, lat, lng);
  }
  
  // Print GPS data
  Serial.println("\n--- GPS Data ---");
  Serial.print("Lat: ");
  Serial.println(lat, 6);
  Serial.print("Lng: ");
  Serial.println(lng, 6);
  Serial.print("Speed: ");
  Serial.print(currentSpeed);
  Serial.println(" km/h");
  Serial.print("Satellites: ");
  Serial.println(satellites);
  
  // Send to Firebase
  if (WiFi.status() == WL_CONNECTED) {
    sendToFirebase(lat, lng, currentSpeed);
  }
  
  // Update last position
  lastLat = lat;
  lastLng = lng;
  lastTime = millis();
}

double calculateSpeed(double lat1, double lng1, double lat2, double lng2) {
  // Haversine formula for distance calculation
  double R = 6371.0; // Earth radius in km
  double dLat = radians(lat2 - lat1);
  double dLng = radians(lng2 - lng1);
  
  double a = sin(dLat/2) * sin(dLat/2) +
             cos(radians(lat1)) * cos(radians(lat2)) *
             sin(dLng/2) * sin(dLng/2);
  
  double c = 2 * atan2(sqrt(a), sqrt(1-a));
  double distance = R * c; // Distance in km
  
  // Calculate time difference in hours
  unsigned long currentTime = millis();
  double timeDiff = (currentTime - lastTime) / 3600000.0; // Convert to hours
  
  if (timeDiff > 0) {
    return distance / timeDiff; // Speed in km/h
  }
  
  return 0.0;
}

double radians(double degrees) {
  return degrees * PI / 180.0;
}

void sendToFirebase(double lat, double lng, double speed) {
  HTTPClient http;
  
  // Construct Firebase URL
  String url = String(firebaseHost) + "/busLocations/" + busId + ".json?auth=" + firebaseAuth;
  
  // Construct JSON payload
  String jsonData = "{";
  jsonData += "\"lat\":" + String(lat, 6) + ",";
  jsonData += "\"lng\":" + String(lng, 6) + ",";
  jsonData += "\"speed\":" + String(speed, 2) + ",";
  jsonData += "\"timestamp\":" + String(millis()) + ",";
  jsonData += "\"status\":\"active\"";
  jsonData += "}";
  
  // Send HTTP PUT request
  http.begin(url);
  http.addHeader("Content-Type", "application/json");
  
  int httpResponseCode = http.PUT(jsonData);
  
  if (httpResponseCode > 0) {
    Serial.println("✓ Data sent successfully!");
    Serial.print("Response code: ");
    Serial.println(httpResponseCode);
  } else {
    Serial.println("✗ Error sending data");
    Serial.print("Error code: ");
    Serial.println(httpResponseCode);
  }
  
  http.end();
}
```

### 5.3.5 Firmware Upload Process

**Step 1: Configure Arduino IDE**
```
1. Open Arduino IDE
2. Select Board: Tools → Board → ESP32 Arduino → ESP32 Dev Module
3. Select Port: Tools → Port → [Your COM Port]
4. Set Upload Speed: 115200
```

**Step 2: Update Configuration**
```cpp
// Update these values in the code:
const char* ssid = "YourWiFiName";
const char* password = "YourWiFiPassword";
const char* firebaseHost = "https://your-project.firebaseio.com";
const char* busId = "bus01"; // Change for each bus
```

**Step 3: Compile and Upload**
```
1. Click Verify (✓) to compile
2. Fix any errors if present
3. Click Upload (→) to flash firmware
4. Wait for "Done uploading" message
```

**Step 4: Monitor Serial Output**
```
1. Open Serial Monitor (Ctrl+Shift+M)
2. Set baud rate to 115200
3. Observe GPS data and connection status
```

### 5.3.6 Testing and Calibration

**GPS Signal Test:**
```
1. Place GPS module near window or outdoors
2. Wait for GPS fix (LED stops blinking)
3. Verify satellite count (minimum 4 required)
4. Check coordinate accuracy
```

**WiFi Connection Test:**
```
1. Verify WiFi credentials
2. Check router connectivity
3. Confirm IP address assignment
4. Test internet connectivity
```

**Firebase Communication Test:**
```
1. Monitor Serial output for "Data sent successfully"
2. Check Firebase console for location updates
3. Verify data format and accuracy
4. Test update frequency
```



---

## 5.4 FIREBASE INTEGRATION

### 5.4.1 Firebase Project Setup

**Step 1: Create Firebase Project**
```
1. Go to https://console.firebase.google.com/
2. Click "Add Project"
3. Enter project name: "smart-college-transport"
4. Accept terms and create project
```

**Step 2: Add Android App**
```
1. Click Android icon in project overview
2. Enter package name: com.college.smarttransport
3. Download google-services.json
4. Place file in app/ directory
```

**Step 3: Enable Authentication**
```
1. Go to Authentication → Sign-in method
2. Enable Email/Password
3. (Optional) Enable Google Sign-in
```

### 5.4.2 Firebase Realtime Database Configuration

**Database Structure:**
```json
{
  "busLocations": {
    "bus01": {
      "lat": 15.3647,
      "lng": 75.1240,
      "speed": 45.5,
      "timestamp": 1700567890000,
      "status": "active"
    },
    "bus02": {
      "lat": 15.3700,
      "lng": 75.1300,
      "speed": 38.2,
      "timestamp": 1700567895000,
      "status": "active"
    }
  },
  "tracking": {
    "bus01": {
      "1700567890000": {
        "lat": 15.3647,
        "lng": 75.1240,
        "speed": 45.5
      }
    }
  }
}
```

**Security Rules:**
```json
{
  "rules": {
    "busLocations": {
      "$busId": {
        ".read": "auth != null",
        ".write": "auth != null && (
          root.child('users').child(auth.uid).child('role').val() == 'driver' ||
          root.child('users').child(auth.uid).child('role').val() == 'admin'
        )"
      }
    },
    "tracking": {
      "$busId": {
        ".read": "auth != null",
        ".write": "auth != null && 
          root.child('users').child(auth.uid).child('role').val() == 'driver'"
      }
    }
  }
}
```

### 5.4.3 Cloud Firestore Configuration

**Collections Structure:**
```
users/
  {userId}/
    - name: string
    - email: string
    - role: string
    - busAssigned: string
    - routeId: string

buses/
  {busId}/
    - busNumber: string
    - registrationNo: string
    - capacity: number
    - driverId: string
    - routeId: string
    - status: string

routes/
  {routeId}/
    - routeName: string
    - startPoint: string
    - endPoint: string
    - stops: array
    - distance: number

alerts/
  {alertId}/
    - busNo: string
    - type: string
    - timestamp: timestamp
    - location: geopoint
    - details: string
    - isResolved: boolean
```

**Firestore Security Rules:**
```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    
    // Helper function to check if user is authenticated
    function isSignedIn() {
      return request.auth != null;
    }
    
    // Helper function to get user role
    function getUserRole() {
      return get(/databases/$(database)/documents/users/$(request.auth.uid)).data.role;
    }
    
    // Users collection
    match /users/{userId} {
      allow read: if isSignedIn();
      allow write: if isSignedIn() && 
        (request.auth.uid == userId || getUserRole() == 'admin');
    }
    
    // Buses collection
    match /buses/{busId} {
      allow read: if isSignedIn();
      allow write: if isSignedIn() && getUserRole() == 'admin';
    }
    
    // Routes collection
    match /routes/{routeId} {
      allow read: if isSignedIn();
      allow write: if isSignedIn() && getUserRole() == 'admin';
    }
    
    // Alerts collection
    match /alerts/{alertId} {
      allow read: if isSignedIn();
      allow create: if isSignedIn();
      allow update: if isSignedIn() && getUserRole() == 'admin';
      allow delete: if isSignedIn() && getUserRole() == 'admin';
    }
  }
}
```

### 5.4.4 Firebase Indexes

**Composite Indexes for Firestore:**
```json
{
  "indexes": [
    {
      "collectionGroup": "alerts",
      "queryScope": "COLLECTION",
      "fields": [
        {
          "fieldPath": "timestamp",
          "order": "DESCENDING"
        },
        {
          "fieldPath": "isResolved",
          "order": "ASCENDING"
        }
      ]
    },
    {
      "collectionGroup": "buses",
      "queryScope": "COLLECTION",
      "fields": [
        {
          "fieldPath": "status",
          "order": "ASCENDING"
        },
        {
          "fieldPath": "routeId",
          "order": "ASCENDING"
        }
      ]
    },
    {
      "collectionGroup": "users",
      "queryScope": "COLLECTION",
      "fields": [
        {
          "fieldPath": "role",
          "order": "ASCENDING"
        },
        {
          "fieldPath": "isActive",
          "order": "ASCENDING"
        }
      ]
    }
  ]
}
```

### 5.4.5 Firebase Cloud Functions

**Alert Generation Function:**
```javascript
const functions = require('firebase-functions');
const admin = require('firebase-admin');
admin.initializeApp();

// Monitor speed and generate alerts
exports.monitorSpeed = functions.database
  .ref('/busLocations/{busId}')
  .onUpdate(async (change, context) => {
    const busId = context.params.busId;
    const newData = change.after.val();
    const speed = newData.speed;
    
    const SPEED_LIMIT = 60; // km/h
    
    if (speed > SPEED_LIMIT) {
      // Create alert
      const alert = {
        busNo: busId,
        type: 'OVERSPEEDING',
        timestamp: admin.firestore.FieldValue.serverTimestamp(),
        location: {
          lat: newData.lat,
          lng: newData.lng
        },
        details: `Bus ${busId} exceeded speed limit. Current speed: ${speed} km/h`,
        severity: 'HIGH',
        isResolved: false
      };
      
      // Save to Firestore
      await admin.firestore().collection('alerts').add(alert);
      
      // Send notification to admin
      await sendNotificationToAdmin(busId, speed);
      
      console.log(`Alert created for bus ${busId} - Speed: ${speed} km/h`);
    }
    
    return null;
  });

async function sendNotificationToAdmin(busId, speed) {
  // Get all admin users
  const admins = await admin.firestore()
    .collection('users')
    .where('role', '==', 'admin')
    .get();
  
  const tokens = [];
  admins.forEach(doc => {
    const fcmToken = doc.data().fcmToken;
    if (fcmToken) {
      tokens.push(fcmToken);
    }
  });
  
  if (tokens.length > 0) {
    const message = {
      notification: {
        title: 'Speed Alert!',
        body: `Bus ${busId} is overspeeding at ${speed} km/h`
      },
      tokens: tokens
    };
    
    await admin.messaging().sendMulticast(message);
  }
}
```



---

## 5.5 GOOGLE MAPS INTEGRATION

### 5.5.1 Google Maps API Setup

**Step 1: Enable Google Maps API**
```
1. Go to https://console.cloud.google.com/
2. Create new project or select existing
3. Enable APIs:
   - Maps SDK for Android
   - Places API
   - Directions API
   - Geolocation API
```

**Step 2: Generate API Key**
```
1. Go to Credentials
2. Click "Create Credentials" → API Key
3. Restrict API key:
   - Application restrictions: Android apps
   - Add package name and SHA-1 fingerprint
   - API restrictions: Select enabled APIs
4. Copy API key
```

**Step 3: Get SHA-1 Fingerprint**
```bash
# For debug keystore
keytool -list -v -keystore ~/.android/debug.keystore -alias androiddebugkey -storepass android -keypass android

# For release keystore
keytool -list -v -keystore /path/to/your/keystore -alias your_alias
```

### 5.5.2 Add API Key to Android Project

**AndroidManifest.xml:**
```xml
<application>
    <!-- Google Maps API Key -->
    <meta-data
        android:name="com.google.android.geo.API_KEY"
        android:value="YOUR_GOOGLE_MAPS_API_KEY" />
</application>
```

**Alternative: Use local.properties (Recommended)**
```properties
# local.properties
MAPS_API_KEY=YOUR_GOOGLE_MAPS_API_KEY
```

**build.gradle:**
```gradle
android {
    defaultConfig {
        // Load API key from local.properties
        Properties properties = new Properties()
        properties.load(project.rootProject.file('local.properties').newDataInputStream())
        manifestPlaceholders = [MAPS_API_KEY: properties.getProperty('MAPS_API_KEY', '')]
    }
}
```

**AndroidManifest.xml (with placeholder):**
```xml
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="${MAPS_API_KEY}" />
```

### 5.5.3 Google Maps Implementation

**Map Fragment in Layout:**
```xml
<!-- activity_live_tracking.xml -->
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <fragment
        android:id="@+id/mapFragment"
        android:name="com.google.android.gms.maps.SupportMapFragment"
        android:layout_width="match_parent"
        android:layout_height="0dp"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintBottom_toTopOf="@+id/infoCard"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />

    <com.google.android.material.card.MaterialCardView
        android:id="@+id/infoCard"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_margin="16dp"
        app:cardElevation="4dp"
        app:cardCornerRadius="8dp"
        app:layout_constraintBottom_toBottomOf="parent">

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical"
            android:padding="16dp">

            <TextView
                android:id="@+id/tvSpeed"
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="Speed: -- km/h"
                android:textSize="18sp"
                android:textStyle="bold" />

            <TextView
                android:id="@+id/tvLastUpdate"
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="Last updated: --"
                android:textSize="14sp"
                android:layout_marginTop="8dp" />

        </LinearLayout>
    </com.google.android.material.card.MaterialCardView>

</androidx.constraintlayout.widget.ConstraintLayout>
```

### 5.5.4 Custom Map Styling

**Map Style JSON:**
```kotlin
// MapStyleHelper.kt
package com.college.smarttransport.utils

object MapStyleHelper {
    const val MAP_STYLE_JSON = """
    [
      {
        "featureType": "poi",
        "elementType": "labels",
        "stylers": [{"visibility": "off"}]
      },
      {
        "featureType": "transit",
        "elementType": "labels",
        "stylers": [{"visibility": "off"}]
      },
      {
        "featureType": "road",
        "elementType": "geometry",
        "stylers": [{"color": "#ffffff"}]
      },
      {
        "featureType": "water",
        "elementType": "geometry",
        "stylers": [{"color": "#a2daf2"}]
      }
    ]
    """
    
    fun applyStyle(googleMap: GoogleMap, context: Context) {
        try {
            val success = googleMap.setMapStyle(
                MapStyleOptions(MAP_STYLE_JSON)
            )
            if (!success) {
                Log.e("MapStyle", "Style parsing failed")
            }
        } catch (e: Exception) {
            Log.e("MapStyle", "Error applying style", e)
        }
    }
}
```

### 5.5.5 Custom Markers and Info Windows

**Custom Bus Marker:**
```kotlin
// MarkerHelper.kt
package com.college.smarttransport.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import androidx.core.content.ContextCompat
import com.google.android.gms.maps.model.BitmapDescriptor
import com.google.android.gms.maps.model.BitmapDescriptorFactory

object MarkerHelper {
    
    fun createBusMarker(context: Context, busNumber: String): BitmapDescriptor {
        val width = 120
        val height = 120
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        
        // Draw circle background
        val paint = Paint().apply {
            color = ContextCompat.getColor(context, R.color.primary)
            isAntiAlias = true
            style = Paint.Style.FILL
        }
        canvas.drawCircle(width / 2f, height / 2f, width / 2f, paint)
        
        // Draw bus number
        val textPaint = Paint().apply {
            color = Color.WHITE
            textSize = 40f
            textAlign = Paint.Align.CENTER
            isAntiAlias = true
        }
        canvas.drawText(
            busNumber,
            width / 2f,
            height / 2f + 15f,
            textPaint
        )
        
        return BitmapDescriptorFactory.fromBitmap(bitmap)
    }
    
    fun createStopMarker(context: Context): BitmapDescriptor {
        return BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)
    }
}
```

**Custom Info Window:**
```kotlin
// CustomInfoWindowAdapter.kt
package com.college.smarttransport.ui.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import com.college.smarttransport.databinding.CustomInfoWindowBinding
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.model.Marker

class CustomInfoWindowAdapter(
    private val context: Context
) : GoogleMap.InfoWindowAdapter {
    
    private val binding = CustomInfoWindowBinding.inflate(
        LayoutInflater.from(context)
    )
    
    override fun getInfoWindow(marker: Marker): View {
        binding.tvTitle.text = marker.title
        binding.tvSnippet.text = marker.snippet
        return binding.root
    }
    
    override fun getInfoContents(marker: Marker): View? {
        return null
    }
}
```

### 5.5.6 Route Drawing on Map

**Draw Route Between Points:**
```kotlin
// RouteDrawer.kt
package com.college.smarttransport.utils

import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.PolylineOptions
import com.google.android.gms.maps.model.Polyline

object RouteDrawer {
    
    fun drawRoute(
        googleMap: GoogleMap,
        points: List<LatLng>,
        color: Int,
        width: Float = 10f
    ): Polyline {
        val polylineOptions = PolylineOptions()
            .addAll(points)
            .color(color)
            .width(width)
            .geodesic(true)
        
        return googleMap.addPolyline(polylineOptions)
    }
    
    fun clearRoute(polyline: Polyline?) {
        polyline?.remove()
    }
}
```



---

## 5.6 WEB DASHBOARD DEVELOPMENT

### 5.6.1 Web Dashboard Structure

```
web-dashboard/
├── index.html          # Landing page
├── login.html          # Login page
├── dashboard.html      # Main dashboard
├── css/
│   ├── style.css      # Main styles
│   └── dashboard.css  # Dashboard styles
├── js/
│   ├── app.js         # Main application logic
│   ├── auth.js        # Authentication
│   ├── map.js         # Map functionality
│   └── firebase-config.js
└── assets/
    ├── images/
    └── icons/
```

### 5.6.2 Firebase Configuration for Web

**firebase-config.js:**
```javascript
// Firebase configuration
const firebaseConfig = {
  apiKey: "YOUR_API_KEY",
  authDomain: "your-project.firebaseapp.com",
  databaseURL: "https://your-project.firebaseio.com",
  projectId: "your-project",
  storageBucket: "your-project.appspot.com",
  messagingSenderId: "YOUR_SENDER_ID",
  appId: "YOUR_APP_ID"
};

// Initialize Firebase
firebase.initializeApp(firebaseConfig);

// Get Firebase services
const auth = firebase.auth();
const database = firebase.database();
const firestore = firebase.firestore();
```

### 5.6.3 Dashboard HTML Structure

**dashboard.html:**
```html
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Smart College Transport - Dashboard</title>
    
    <!-- CSS -->
    <link rel="stylesheet" href="css/dashboard.css">
    
    <!-- Firebase -->
    <script src="https://www.gstatic.com/firebasejs/9.0.0/firebase-app-compat.js"></script>
    <script src="https://www.gstatic.com/firebasejs/9.0.0/firebase-auth-compat.js"></script>
    <script src="https://www.gstatic.com/firebasejs/9.0.0/firebase-database-compat.js"></script>
    <script src="https://www.gstatic.com/firebasejs/9.0.0/firebase-firestore-compat.js"></script>
    
    <!-- Google Maps -->
    <script src="https://maps.googleapis.com/maps/api/js?key=YOUR_API_KEY"></script>
</head>
<body>
    <div class="dashboard-container">
        <!-- Sidebar -->
        <aside class="sidebar">
            <div class="logo">
                <h2>Smart Transport</h2>
            </div>
            <nav class="nav-menu">
                <a href="#overview" class="nav-item active">
                    <span class="icon">📊</span>
                    <span>Overview</span>
                </a>
                <a href="#live-tracking" class="nav-item">
                    <span class="icon">🗺️</span>
                    <span>Live Tracking</span>
                </a>
                <a href="#buses" class="nav-item">
                    <span class="icon">🚌</span>
                    <span>Buses</span>
                </a>
                <a href="#routes" class="nav-item">
                    <span class="icon">🛣️</span>
                    <span>Routes</span>
                </a>
                <a href="#alerts" class="nav-item">
                    <span class="icon">⚠️</span>
                    <span>Alerts</span>
                </a>
                <a href="#reports" class="nav-item">
                    <span class="icon">📈</span>
                    <span>Reports</span>
                </a>
            </nav>
            <div class="user-info">
                <span id="userName">Admin User</span>
                <button id="logoutBtn" class="btn-logout">Logout</button>
            </div>
        </aside>

        <!-- Main Content -->
        <main class="main-content">
            <!-- Header -->
            <header class="header">
                <h1 id="pageTitle">Dashboard Overview</h1>
                <div class="header-actions">
                    <button class="btn-refresh" onclick="refreshData()">
                        🔄 Refresh
                    </button>
                </div>
            </header>

            <!-- Overview Section -->
            <section id="overview-section" class="content-section active">
                <div class="stats-grid">
                    <div class="stat-card">
                        <div class="stat-icon">🚌</div>
                        <div class="stat-info">
                            <h3 id="totalBuses">0</h3>
                            <p>Total Buses</p>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon">✅</div>
                        <div class="stat-info">
                            <h3 id="activeBuses">0</h3>
                            <p>Active Buses</p>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon">⚠️</div>
                        <div class="stat-info">
                            <h3 id="totalAlerts">0</h3>
                            <p>Active Alerts</p>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon">👥</div>
                        <div class="stat-info">
                            <h3 id="totalStudents">0</h3>
                            <p>Students</p>
                        </div>
                    </div>
                </div>

                <!-- Recent Alerts -->
                <div class="card">
                    <h2>Recent Alerts</h2>
                    <div id="recentAlerts" class="alerts-list">
                        <!-- Alerts will be populated here -->
                    </div>
                </div>
            </section>

            <!-- Live Tracking Section -->
            <section id="live-tracking-section" class="content-section">
                <div class="map-container">
                    <div id="map" style="width: 100%; height: 600px;"></div>
                </div>
                <div class="bus-list">
                    <h3>Active Buses</h3>
                    <div id="busList">
                        <!-- Bus list will be populated here -->
                    </div>
                </div>
            </section>

            <!-- Other sections... -->
        </main>
    </div>

    <!-- Scripts -->
    <script src="js/firebase-config.js"></script>
    <script src="js/auth.js"></script>
    <script src="js/app.js"></script>
    <script src="js/map.js"></script>
</body>
</html>
```

### 5.6.4 Dashboard JavaScript Implementation

**app.js:**
```javascript
// Dashboard Application Logic

let map;
let busMarkers = {};

// Initialize dashboard
document.addEventListener('DOMContentLoaded', function() {
    checkAuth();
    initializeMap();
    loadDashboardData();
    setupEventListeners();
    startRealtimeUpdates();
});

// Check authentication
function checkAuth() {
    auth.onAuthStateChanged(user => {
        if (!user) {
            window.location.href = 'login.html';
        } else {
            loadUserInfo(user);
        }
    });
}

// Load user information
async function loadUserInfo(user) {
    try {
        const userDoc = await firestore.collection('users').doc(user.uid).get();
        if (userDoc.exists) {
            const userData = userDoc.data();
            document.getElementById('userName').textContent = userData.name;
        }
    } catch (error) {
        console.error('Error loading user info:', error);
    }
}

// Load dashboard statistics
async function loadDashboardData() {
    try {
        // Get total buses
        const busesSnapshot = await firestore.collection('buses').get();
        document.getElementById('totalBuses').textContent = busesSnapshot.size;

        // Get active buses
        const activeBusesSnapshot = await firestore.collection('buses')
            .where('status', '==', 'ACTIVE')
            .get();
        document.getElementById('activeBuses').textContent = activeBusesSnapshot.size;

        // Get active alerts
        const alertsSnapshot = await firestore.collection('alerts')
            .where('isResolved', '==', false)
            .get();
        document.getElementById('totalAlerts').textContent = alertsSnapshot.size;

        // Get total students
        const studentsSnapshot = await firestore.collection('users')
            .where('role', '==', 'STUDENT')
            .get();
        document.getElementById('totalStudents').textContent = studentsSnapshot.size;

        // Load recent alerts
        loadRecentAlerts();
    } catch (error) {
        console.error('Error loading dashboard data:', error);
    }
}

// Load recent alerts
async function loadRecentAlerts() {
    try {
        const alertsSnapshot = await firestore.collection('alerts')
            .where('isResolved', '==', false)
            .orderBy('timestamp', 'desc')
            .limit(5)
            .get();

        const alertsContainer = document.getElementById('recentAlerts');
        alertsContainer.innerHTML = '';

        if (alertsSnapshot.empty) {
            alertsContainer.innerHTML = '<p>No active alerts</p>';
            return;
        }

        alertsSnapshot.forEach(doc => {
            const alert = doc.data();
            const alertElement = createAlertElement(alert);
            alertsContainer.appendChild(alertElement);
        });
    } catch (error) {
        console.error('Error loading alerts:', error);
    }
}

// Create alert element
function createAlertElement(alert) {
    const div = document.createElement('div');
    div.className = `alert-item ${alert.severity.toLowerCase()}`;
    div.innerHTML = `
        <div class="alert-icon">${getAlertIcon(alert.type)}</div>
        <div class="alert-content">
            <h4>${alert.type.replace('_', ' ')}</h4>
            <p>${alert.details}</p>
            <span class="alert-time">${formatTime(alert.timestamp)}</span>
        </div>
        <button class="btn-resolve" onclick="resolveAlert('${alert.id}')">
            Resolve
        </button>
    `;
    return div;
}

// Get alert icon
function getAlertIcon(type) {
    const icons = {
        'OVERSPEEDING': '🚨',
        'ROUTE_DEVIATION': '🛣️',
        'PROLONGED_STOP': '⏱️',
        'MAINTENANCE_DUE': '🔧'
    };
    return icons[type] || '⚠️';
}

// Format timestamp
function formatTime(timestamp) {
    if (!timestamp) return 'Just now';
    const date = timestamp.toDate ? timestamp.toDate() : new Date(timestamp);
    const now = new Date();
    const diff = Math.floor((now - date) / 1000);

    if (diff < 60) return 'Just now';
    if (diff < 3600) return `${Math.floor(diff / 60)} minutes ago`;
    if (diff < 86400) return `${Math.floor(diff / 3600)} hours ago`;
    return date.toLocaleDateString();
}

// Start real-time updates
function startRealtimeUpdates() {
    // Listen to bus locations
    database.ref('busLocations').on('value', snapshot => {
        const locations = snapshot.val();
        if (locations) {
            updateBusMarkers(locations);
        }
    });

    // Listen to new alerts
    firestore.collection('alerts')
        .where('isResolved', '==', false)
        .onSnapshot(snapshot => {
            snapshot.docChanges().forEach(change => {
                if (change.type === 'added') {
                    showNotification('New Alert', change.doc.data().details);
                }
            });
            loadRecentAlerts();
        });
}

// Show notification
function showNotification(title, message) {
    if ('Notification' in window && Notification.permission === 'granted') {
        new Notification(title, { body: message });
    }
}

// Setup event listeners
function setupEventListeners() {
    // Navigation
    document.querySelectorAll('.nav-item').forEach(item => {
        item.addEventListener('click', function(e) {
            e.preventDefault();
            const target = this.getAttribute('href').substring(1);
            switchSection(target);
        });
    });

    // Logout
    document.getElementById('logoutBtn').addEventListener('click', () => {
        auth.signOut().then(() => {
            window.location.href = 'login.html';
        });
    });
}

// Switch section
function switchSection(sectionName) {
    // Hide all sections
    document.querySelectorAll('.content-section').forEach(section => {
        section.classList.remove('active');
    });

    // Show target section
    const targetSection = document.getElementById(`${sectionName}-section`);
    if (targetSection) {
        targetSection.classList.add('active');
    }

    // Update navigation
    document.querySelectorAll('.nav-item').forEach(item => {
        item.classList.remove('active');
        if (item.getAttribute('href') === `#${sectionName}`) {
            item.classList.add('active');
        }
    });
}

// Refresh data
function refreshData() {
    loadDashboardData();
    showNotification('Data Refreshed', 'Dashboard data has been updated');
}

// Resolve alert
async function resolveAlert(alertId) {
    try {
        await firestore.collection('alerts').doc(alertId).update({
            isResolved: true,
            resolvedAt: firebase.firestore.FieldValue.serverTimestamp()
        });
        loadRecentAlerts();
        showNotification('Alert Resolved', 'The alert has been marked as resolved');
    } catch (error) {
        console.error('Error resolving alert:', error);
        alert('Failed to resolve alert');
    }
}
```


**map.js:**
```javascript
// Google Maps functionality for web dashboard

function initializeMap() {
    // Default location: Dharwad, Karnataka
    const defaultLocation = { lat: 15.3647, lng: 75.1240 };

    // Create map
    map = new google.maps.Map(document.getElementById('map'), {
        center: defaultLocation,
        zoom: 13,
        mapTypeControl: true,
        streetViewControl: false,
        fullscreenControl: true,
        styles: [
            {
                featureType: 'poi',
                elementType: 'labels',
                stylers: [{ visibility: 'off' }]
            }
        ]
    });

    // Load bus locations
    loadBusLocations();
}

function loadBusLocations() {
    database.ref('busLocations').on('value', snapshot => {
        const locations = snapshot.val();
        if (locations) {
            updateBusMarkers(locations);
            updateBusList(locations);
        }
    });
}

function updateBusMarkers(locations) {
    // Clear existing markers
    Object.values(busMarkers).forEach(marker => marker.setMap(null));
    busMarkers = {};

    // Add new markers
    Object.entries(locations).forEach(([busId, location]) => {
        const position = { lat: location.lat, lng: location.lng };
        
        const marker = new google.maps.Marker({
            position: position,
            map: map,
            title: `Bus ${busId}`,
            icon: {
                path: google.maps.SymbolPath.CIRCLE,
                scale: 10,
                fillColor: '#4285F4',
                fillOpacity: 1,
                strokeColor: '#ffffff',
                strokeWeight: 2
            }
        });

        // Info window
        const infoWindow = new google.maps.InfoWindow({
            content: `
                <div style="padding: 10px;">
                    <h3>Bus ${busId}</h3>
                    <p>Speed: ${location.speed.toFixed(1)} km/h</p>
                    <p>Status: ${location.status}</p>
                    <p>Last Update: ${formatTime(location.timestamp)}</p>
                </div>
            `
        });

        marker.addListener('click', () => {
            infoWindow.open(map, marker);
        });

        busMarkers[busId] = marker;
    });
}

function updateBusList(locations) {
    const busListContainer = document.getElementById('busList');
    if (!busListContainer) return;

    busListContainer.innerHTML = '';

    Object.entries(locations).forEach(([busId, location]) => {
        const busItem = document.createElement('div');
        busItem.className = 'bus-item';
        busItem.innerHTML = `
            <div class="bus-info">
                <h4>Bus ${busId}</h4>
                <p>Speed: ${location.speed.toFixed(1)} km/h</p>
                <p class="status ${location.status}">${location.status}</p>
            </div>
            <button onclick="focusBus('${busId}')" class="btn-focus">
                View on Map
            </button>
        `;
        busListContainer.appendChild(busItem);
    });
}

function focusBus(busId) {
    const marker = busMarkers[busId];
    if (marker) {
        map.setCenter(marker.getPosition());
        map.setZoom(16);
        google.maps.event.trigger(marker, 'click');
    }
}
```

### 5.6.5 Dashboard CSS Styling

**dashboard.css:**
```css
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
}

body {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    background-color: #f5f5f5;
}

.dashboard-container {
    display: flex;
    height: 100vh;
}

/* Sidebar */
.sidebar {
    width: 250px;
    background-color: #2c3e50;
    color: white;
    display: flex;
    flex-direction: column;
}

.logo {
    padding: 20px;
    text-align: center;
    border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

.nav-menu {
    flex: 1;
    padding: 20px 0;
}

.nav-item {
    display: flex;
    align-items: center;
    padding: 15px 20px;
    color: white;
    text-decoration: none;
    transition: background-color 0.3s;
}

.nav-item:hover,
.nav-item.active {
    background-color: #34495e;
}

.nav-item .icon {
    margin-right: 10px;
    font-size: 20px;
}

.user-info {
    padding: 20px;
    border-top: 1px solid rgba(255, 255, 255, 0.1);
}

.btn-logout {
    width: 100%;
    padding: 10px;
    background-color: #e74c3c;
    color: white;
    border: none;
    border-radius: 5px;
    cursor: pointer;
    margin-top: 10px;
}

/* Main Content */
.main-content {
    flex: 1;
    overflow-y: auto;
}

.header {
    background-color: white;
    padding: 20px 30px;
    box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.content-section {
    display: none;
    padding: 30px;
}

.content-section.active {
    display: block;
}

/* Stats Grid */
.stats-grid {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
    gap: 20px;
    margin-bottom: 30px;
}

.stat-card {
    background-color: white;
    padding: 20px;
    border-radius: 10px;
    box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
    display: flex;
    align-items: center;
}

.stat-icon {
    font-size: 40px;
    margin-right: 20px;
}

.stat-info h3 {
    font-size: 32px;
    color: #2c3e50;
}

.stat-info p {
    color: #7f8c8d;
    margin-top: 5px;
}

/* Card */
.card {
    background-color: white;
    padding: 20px;
    border-radius: 10px;
    box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
    margin-bottom: 20px;
}

/* Alerts */
.alerts-list {
    margin-top: 20px;
}

.alert-item {
    display: flex;
    align-items: center;
    padding: 15px;
    border-left: 4px solid #3498db;
    background-color: #f8f9fa;
    margin-bottom: 10px;
    border-radius: 5px;
}

.alert-item.high {
    border-left-color: #e74c3c;
}

.alert-item.medium {
    border-left-color: #f39c12;
}

.alert-icon {
    font-size: 24px;
    margin-right: 15px;
}

.alert-content {
    flex: 1;
}

.alert-content h4 {
    margin-bottom: 5px;
    text-transform: capitalize;
}

.alert-time {
    font-size: 12px;
    color: #7f8c8d;
}

.btn-resolve {
    padding: 8px 16px;
    background-color: #27ae60;
    color: white;
    border: none;
    border-radius: 5px;
    cursor: pointer;
}

/* Map */
.map-container {
    background-color: white;
    padding: 20px;
    border-radius: 10px;
    box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
    margin-bottom: 20px;
}

#map {
    border-radius: 5px;
}

/* Bus List */
.bus-list {
    background-color: white;
    padding: 20px;
    border-radius: 10px;
    box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.bus-item {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 15px;
    border-bottom: 1px solid #ecf0f1;
}

.bus-item:last-child {
    border-bottom: none;
}

.status {
    display: inline-block;
    padding: 4px 8px;
    border-radius: 4px;
    font-size: 12px;
    font-weight: bold;
}

.status.active {
    background-color: #d4edda;
    color: #155724;
}

.btn-focus {
    padding: 8px 16px;
    background-color: #3498db;
    color: white;
    border: none;
    border-radius: 5px;
    cursor: pointer;
}

/* Buttons */
.btn-refresh {
    padding: 10px 20px;
    background-color: #3498db;
    color: white;
    border: none;
    border-radius: 5px;
    cursor: pointer;
}

.btn-refresh:hover {
    background-color: #2980b9;
}
```



---

## 5.7 CODE SNIPPETS AND EXPLANATION

### 5.7.1 Location Tracking Service (Android)

**Purpose**: Background service for continuous GPS tracking

```kotlin
package com.college.smarttransport.services

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.location.Location
import android.os.Build
import android.os.IBinder
import android.os.Looper
import androidx.core.app.NotificationCompat
import com.college.smarttransport.R
import com.college.smarttransport.data.models.BusLocation
import com.college.smarttransport.data.repository.BusLocationRepository
import com.google.android.gms.location.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class LocationTrackingService : Service() {
    
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var locationCallback: LocationCallback
    private val repository = BusLocationRepository()
    private var busId: String = ""
    
    companion object {
        const val CHANNEL_ID = "LocationTrackingChannel"
        const val NOTIFICATION_ID = 1
        const val EXTRA_BUS_ID = "bus_id"
    }
    
    override fun onCreate() {
        super.onCreate()
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        createNotificationChannel()
    }
    
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        busId = intent?.getStringExtra(EXTRA_BUS_ID) ?: "unknown"
        
        // Start foreground service
        val notification = createNotification()
        startForeground(NOTIFICATION_ID, notification)
        
        // Start location updates
        startLocationUpdates()
        
        return START_STICKY
    }
    
    private fun startLocationUpdates() {
        val locationRequest = LocationRequest.create().apply {
            interval = 5000 // 5 seconds
            fastestInterval = 3000 // 3 seconds
            priority = LocationRequest.PRIORITY_HIGH_ACCURACY
        }
        
        locationCallback = object : LocationCallback() {
            override fun onLocationResult(locationResult: LocationResult) {
                locationResult.lastLocation?.let { location ->
                    handleLocationUpdate(location)
                }
            }
        }
        
        try {
            fusedLocationClient.requestLocationUpdates(
                locationRequest,
                locationCallback,
                Looper.getMainLooper()
            )
        } catch (e: SecurityException) {
            e.printStackTrace()
        }
    }
    
    private fun handleLocationUpdate(location: Location) {
        val busLocation = BusLocation(
            busId = busId,
            lat = location.latitude,
            lng = location.longitude,
            speed = location.speed * 3.6, // Convert m/s to km/h
            timestamp = System.currentTimeMillis(),
            status = "active"
        )
        
        // Upload to Firebase
        CoroutineScope(Dispatchers.IO).launch {
            repository.updateBusLocation(busId, busLocation)
        }
    }
    
    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Location Tracking",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Tracking bus location in background"
            }
            
            val notificationManager = getSystemService(NotificationManager::class.java)
            notificationManager.createNotificationChannel(channel)
        }
    }
    
    private fun createNotification(): Notification {
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Tracking Active")
            .setContentText("Bus $busId location is being tracked")
            .setSmallIcon(R.drawable.ic_location)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()
    }
    
    override fun onDestroy() {
        super.onDestroy()
        fusedLocationClient.removeLocationUpdates(locationCallback)
    }
    
    override fun onBind(intent: Intent?): IBinder? = null
}
```

**Explanation:**
- Creates a foreground service for continuous location tracking
- Uses FusedLocationProviderClient for accurate GPS data
- Updates location every 5 seconds
- Converts speed from m/s to km/h
- Uploads location to Firebase in real-time
- Runs in background even when app is closed

### 5.7.2 ETA Calculation Utility

**Purpose**: Calculate estimated time of arrival

```kotlin
package com.college.smarttransport.utils

import com.google.android.gms.maps.model.LatLng
import kotlin.math.*

object ETACalculator {
    
    private const val EARTH_RADIUS_KM = 6371.0
    private const val AVERAGE_SPEED_KMH = 40.0 // Average bus speed
    
    /**
     * Calculate distance between two points using Haversine formula
     * @return Distance in kilometers
     */
    fun calculateDistance(start: LatLng, end: LatLng): Double {
        val lat1 = Math.toRadians(start.latitude)
        val lat2 = Math.toRadians(end.latitude)
        val dLat = Math.toRadians(end.latitude - start.latitude)
        val dLng = Math.toRadians(end.longitude - start.longitude)
        
        val a = sin(dLat / 2).pow(2) +
                cos(lat1) * cos(lat2) *
                sin(dLng / 2).pow(2)
        
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        
        return EARTH_RADIUS_KM * c
    }
    
    /**
     * Calculate ETA based on distance and average speed
     * @return ETA in minutes
     */
    fun calculateETA(start: LatLng, end: LatLng, currentSpeed: Double = AVERAGE_SPEED_KMH): Int {
        val distance = calculateDistance(start, end)
        val speed = if (currentSpeed > 0) currentSpeed else AVERAGE_SPEED_KMH
        val timeInHours = distance / speed
        return (timeInHours * 60).toInt() // Convert to minutes
    }
    
    /**
     * Format ETA for display
     */
    fun formatETA(minutes: Int): String {
        return when {
            minutes < 1 -> "Arriving now"
            minutes < 60 -> "$minutes min"
            else -> {
                val hours = minutes / 60
                val mins = minutes % 60
                "${hours}h ${mins}min"
            }
        }
    }
    
    /**
     * Calculate bearing between two points
     * @return Bearing in degrees
     */
    fun calculateBearing(start: LatLng, end: LatLng): Double {
        val lat1 = Math.toRadians(start.latitude)
        val lat2 = Math.toRadians(end.latitude)
        val dLng = Math.toRadians(end.longitude - start.longitude)
        
        val y = sin(dLng) * cos(lat2)
        val x = cos(lat1) * sin(lat2) - sin(lat1) * cos(lat2) * cos(dLng)
        
        val bearing = Math.toDegrees(atan2(y, x))
        return (bearing + 360) % 360
    }
}
```

**Explanation:**
- Uses Haversine formula for accurate distance calculation
- Accounts for Earth's curvature
- Calculates ETA based on distance and speed
- Provides formatted output for UI display
- Includes bearing calculation for direction

### 5.7.3 Alert Generation Logic

**Purpose**: Monitor conditions and generate alerts

```kotlin
package com.college.smarttransport.utils

import com.college.smarttransport.data.models.*
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

object AlertGenerator {
    
    private val firestore = FirebaseFirestore.getInstance()
    private const val SPEED_LIMIT = 60.0 // km/h
    private const val STOP_DURATION_THRESHOLD = 300000L // 5 minutes in milliseconds
    
    /**
     * Check for overspeeding and generate alert if needed
     */
    suspend fun checkSpeed(busLocation: BusLocation): OperationAlert? {
        if (busLocation.speed > SPEED_LIMIT) {
            return OperationAlert(
                id = generateAlertId(),
                busNo = busLocation.busId,
                type = AlertType.OVERSPEEDING,
                timestamp = System.currentTimeMillis(),
                location = LatLng(busLocation.lat, busLocation.lng),
                details = "Bus ${busLocation.busId} exceeded speed limit. " +
                         "Current speed: ${busLocation.speed.toInt()} km/h, " +
                         "Limit: $SPEED_LIMIT km/h",
                severity = determineSeverity(busLocation.speed),
                isResolved = false
            )
        }
        return null
    }
    
    /**
     * Check for route deviation
     */
    suspend fun checkRouteDeviation(
        busLocation: BusLocation,
        route: Route
    ): OperationAlert? {
        val currentPoint = LatLng(busLocation.lat, busLocation.lng)
        val isOnRoute = isPointOnRoute(currentPoint, route)
        
        if (!isOnRoute) {
            return OperationAlert(
                id = generateAlertId(),
                busNo = busLocation.busId,
                type = AlertType.ROUTE_DEVIATION,
                timestamp = System.currentTimeMillis(),
                location = currentPoint,
                details = "Bus ${busLocation.busId} has deviated from assigned route",
                severity = AlertSeverity.MEDIUM,
                isResolved = false
            )
        }
        return null
    }
    
    /**
     * Check for prolonged stop
     */
    suspend fun checkProlongedStop(
        busId: String,
        lastMovementTime: Long
    ): OperationAlert? {
        val stopDuration = System.currentTimeMillis() - lastMovementTime
        
        if (stopDuration > STOP_DURATION_THRESHOLD) {
            return OperationAlert(
                id = generateAlertId(),
                busNo = busId,
                type = AlertType.PROLONGED_STOP,
                timestamp = System.currentTimeMillis(),
                location = LatLng(0.0, 0.0), // Get from last known location
                details = "Bus $busId has been stopped for ${stopDuration / 60000} minutes",
                severity = AlertSeverity.LOW,
                isResolved = false
            )
        }
        return null
    }
    
    /**
     * Save alert to Firestore
     */
    suspend fun saveAlert(alert: OperationAlert): Boolean {
        return try {
            firestore.collection("alerts")
                .document(alert.id)
                .set(alert)
                .await()
            true
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Determine severity based on speed
     */
    private fun determineSeverity(speed: Double): AlertSeverity {
        val excess = speed - SPEED_LIMIT
        return when {
            excess > 30 -> AlertSeverity.CRITICAL
            excess > 20 -> AlertSeverity.HIGH
            excess > 10 -> AlertSeverity.MEDIUM
            else -> AlertSeverity.LOW
        }
    }
    
    /**
     * Check if point is on route
     */
    private fun isPointOnRoute(point: LatLng, route: Route): Boolean {
        val threshold = 0.5 // 500 meters
        
        route.stops.forEach { stop ->
            val stopLocation = LatLng(stop.lat, stop.lng)
            val distance = ETACalculator.calculateDistance(point, stopLocation)
            if (distance <= threshold) {
                return true
            }
        }
        return false
    }
    
    /**
     * Generate unique alert ID
     */
    private fun generateAlertId(): String {
        return "alert_${System.currentTimeMillis()}_${(1000..9999).random()}"
    }
}
```

**Explanation:**
- Monitors multiple conditions (speed, route, stops)
- Generates alerts when thresholds are exceeded
- Determines severity levels automatically
- Saves alerts to Firestore
- Provides detailed alert information

---

## Summary

This chapter covered the complete implementation of the Smart College Transport System including:

1. **Development Environment Setup**: Configuration of Android Studio, Arduino IDE, and Firebase
2. **Android Application**: Full implementation with Kotlin, including activities, repositories, and services
3. **IoT Hardware**: ESP32 and GPS module integration with complete firmware code
4. **Firebase Integration**: Database structure, security rules, and cloud functions
5. **Google Maps Integration**: Map display, markers, and route visualization
6. **Web Dashboard**: Complete web interface for admin monitoring
7. **Code Snippets**: Detailed explanation of key components

All components work together to provide real-time bus tracking, alert generation, and comprehensive fleet management.

