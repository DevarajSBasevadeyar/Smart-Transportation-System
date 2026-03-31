package com.college.smarttransport.ui.driver

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.lifecycle.lifecycleScope
import com.college.smarttransport.data.models.BusLocation
import com.college.smarttransport.data.repository.BusLocationRepository
import com.college.smarttransport.databinding.ActivityDriverTrackingBinding
import com.google.android.gms.location.*
import kotlinx.coroutines.launch

class DriverTrackingActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDriverTrackingBinding
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var locationCallback: LocationCallback
    private val busLocationRepository = BusLocationRepository()
    
    // This phone will track as Bus KA-25-B101
    private val assignedBusNo = "KA-25-B101"
    private var isTracking = false
    
    companion object {
        private const val LOCATION_PERMISSION_REQUEST = 100
        private const val PREFS_NAME = "DriverTrackingPrefs"
        private const val KEY_IS_TRACKING = "isTracking"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDriverTrackingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        
        binding.textBusNumber.text = "Tracking: $assignedBusNo"
        binding.btnStartTracking.setOnClickListener {
            startLocationTracking()
        }
        
        binding.btnStopTracking.setOnClickListener {
            stopLocationTracking()
        }
        
        // Auto-start tracking when driver logs in
        autoStartTracking()
    }
    
    private fun autoStartTracking() {
        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        isTracking = prefs.getBoolean(KEY_IS_TRACKING, false)
        
        if (isTracking) {
            // Resume existing tracking
            startLocationTracking()
        } else {
            // Auto-start tracking for first time login
            Toast.makeText(this, "Auto-starting GPS tracking...", Toast.LENGTH_SHORT).show()
            startLocationTracking()
        }
    }
    
    private fun saveTrackingState(tracking: Boolean) {
        isTracking = tracking
        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_IS_TRACKING, tracking).apply()
    }

    private fun startLocationTracking() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) 
            != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                LOCATION_PERMISSION_REQUEST
            )
            return
        }

        val locationRequest = LocationRequest.create().apply {
            interval = 5000 // Update every 5 seconds
            fastestInterval = 3000
            priority = LocationRequest.PRIORITY_HIGH_ACCURACY
        }

        locationCallback = object : LocationCallback() {
            override fun onLocationResult(locationResult: LocationResult) {
                locationResult.lastLocation?.let { location ->
                    updateBusLocation(location)
                }
            }
        }

        fusedLocationClient.requestLocationUpdates(locationRequest, locationCallback, null)
        binding.textStatus.text = "Tracking Active - Updating location every 5 seconds"
        binding.btnStartTracking.isEnabled = false
        binding.btnStopTracking.isEnabled = true
        saveTrackingState(true)
        Toast.makeText(this, "Started tracking $assignedBusNo", Toast.LENGTH_SHORT).show()
    }

    private fun updateBusLocation(location: Location) {
        lifecycleScope.launch {
            val busLocation = BusLocation(
                busId = assignedBusNo,
                lat = location.latitude,
                lng = location.longitude,
                speed = location.speed.toDouble() * 3.6, // Convert m/s to km/h
                timestamp = System.currentTimeMillis()
            )
            
            busLocationRepository.updateBusLocation(busLocation)
            
            // Send to server for web dashboard
            sendLocationToServer(busLocation)
            
            binding.textLatitude.text = "Lat: ${location.latitude}"
            binding.textLongitude.text = "Lng: ${location.longitude}"
            binding.textSpeed.text = "Speed: ${String.format("%.1f", location.speed * 3.6)} km/h"
        }
    }
    
    private fun sendLocationToServer(busLocation: BusLocation) {
        lifecycleScope.launch {
            try {
                // Send to local server (laptop on same WiFi)
                val url = java.net.URL("http://192.168.1.100:3000/api/location/update")
                val connection = url.openConnection() as java.net.HttpURLConnection
                connection.requestMethod = "POST"
                connection.setRequestProperty("Content-Type", "application/json")
                connection.doOutput = true
                
                val jsonData = """
                    {
                        "busId": "${busLocation.busId}",
                        "lat": ${busLocation.lat},
                        "lng": ${busLocation.lng},
                        "speed": ${busLocation.speed},
                        "timestamp": ${busLocation.timestamp}
                    }
                """.trimIndent()
                
                connection.outputStream.use { it.write(jsonData.toByteArray()) }
                
                if (connection.responseCode == 200) {
                    runOnUiThread {
                        binding.textStatus.text = "✅ Tracking Active - Synced to server"
                    }
                }
                connection.disconnect()
            } catch (e: Exception) {
                // Server not reachable, continue tracking locally
                runOnUiThread {
                    binding.textStatus.text = "📱 Tracking Active - Local only (server offline)"
                }
            }
        }
    }

    private fun stopLocationTracking() {
        if (::locationCallback.isInitialized) {
            fusedLocationClient.removeLocationUpdates(locationCallback)
        }
        binding.textStatus.text = "Tracking Stopped"
        binding.btnStartTracking.isEnabled = true
        binding.btnStopTracking.isEnabled = false
        saveTrackingState(false)
        Toast.makeText(this, "Stopped tracking", Toast.LENGTH_SHORT).show()
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == LOCATION_PERMISSION_REQUEST) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                startLocationTracking()
            } else {
                Toast.makeText(this, "Location permission required", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onPause() {
        super.onPause()
        // Don't stop tracking when activity pauses - keep it running in background
    }
    
    override fun onResume() {
        super.onResume()
        // Restore UI state when returning to activity
        if (isTracking) {
            binding.textStatus.text = "Tracking Active - Updating location every 5 seconds"
            binding.btnStartTracking.isEnabled = false
            binding.btnStopTracking.isEnabled = true
        }
    }
    
    override fun onDestroy() {
        super.onDestroy()
        // Only stop tracking if user explicitly stopped it
        if (!isTracking && ::locationCallback.isInitialized) {
            fusedLocationClient.removeLocationUpdates(locationCallback)
        }
    }
}
