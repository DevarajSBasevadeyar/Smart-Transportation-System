package com.college.smarttransport.ui.user

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.college.smarttransport.R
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
import java.text.SimpleDateFormat
import java.util.*

class LiveTrackingActivity : AppCompatActivity(), OnMapReadyCallback {
    private lateinit var binding: ActivityLiveTrackingBinding
    private lateinit var googleMap: GoogleMap
    private val busLocationRepository = BusLocationRepository()
    private var busMarker: Marker? = null
    private var busNo: String = ""
    
    companion object {
        private const val LOCATION_PERMISSION_REQUEST_CODE = 1
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLiveTrackingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        busNo = intent.getStringExtra("busNo") ?: ""
        
        setupToolbar()
        setupMap()
    }

    private fun setupToolbar() {
        try {
            setSupportActionBar(binding.toolbar)
            supportActionBar?.apply {
                title = "Tracking Bus $busNo"
                setDisplayHomeAsUpEnabled(true)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun setupMap() {
        val mapFragment = supportFragmentManager.findFragmentById(R.id.mapFragment) as? SupportMapFragment
        mapFragment?.getMapAsync(this)
    }

    override fun onMapReady(map: GoogleMap) {
        android.util.Log.d("LiveTracking", "Map is ready!")
        googleMap = map
        
        // Configure map settings
        googleMap.uiSettings.apply {
            isZoomControlsEnabled = true
            isCompassEnabled = true
            isMyLocationButtonEnabled = true
            isMapToolbarEnabled = true
        }
        
        // Enable location if permission is granted
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) 
            == PackageManager.PERMISSION_GRANTED) {
            try {
                googleMap.isMyLocationEnabled = true
                android.util.Log.d("LiveTracking", "My location enabled")
            } catch (e: SecurityException) {
                android.util.Log.e("LiveTracking", "Security exception enabling location", e)
                e.printStackTrace()
            }
        } else {
            android.util.Log.w("LiveTracking", "Location permission not granted")
        }

        // Set default camera position (Karnataka, India)
        val defaultLocation = LatLng(15.3647, 75.1240)
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(defaultLocation, 12f))
        android.util.Log.d("LiveTracking", "Camera moved to default location")

        // Start listening for bus location updates
        startLocationUpdates()
    }

    private fun startLocationUpdates() {
        android.util.Log.d("LiveTracking", "Starting location updates for bus: $busNo")
        lifecycleScope.launch {
            busLocationRepository.getBusLocationUpdates(busNo).collect { location ->
                if (location != null) {
                    android.util.Log.d("LiveTracking", "Received location: lat=${location.lat}, lng=${location.lng}")
                    updateBusMarker(location.lat, location.lng, location.speed, location.timestamp)
                    Toast.makeText(this@LiveTrackingActivity, "Bus location updated!", Toast.LENGTH_SHORT).show()
                } else {
                    android.util.Log.w("LiveTracking", "Received null location for bus: $busNo")
                    Toast.makeText(this@LiveTrackingActivity, "Waiting for bus data...", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun updateBusMarker(lat: Double, lng: Double, speed: Double, timestamp: Long) {
        android.util.Log.d("LiveTracking", "updateBusMarker called: lat=$lat, lng=$lng, speed=$speed")
        
        // Validate coordinates
        if (lat == 0.0 && lng == 0.0) {
            android.util.Log.w("LiveTracking", "Invalid coordinates (0,0), skipping marker update")
            binding.textViewStatus.text = "⏳ Waiting for valid GPS data..."
            return
        }
        
        val latLng = LatLng(lat, lng)
        android.util.Log.d("LiveTracking", "Creating LatLng: $latLng")
        
        // Get address from coordinates
        val address = getAddressFromLocation(lat, lng)
        
        runOnUiThread {
            try {
                if (busMarker == null) {
                    android.util.Log.d("LiveTracking", "Creating new marker")
                    // Create new marker with blue color for bus
                    val markerOptions = MarkerOptions()
                        .position(latLng)
                        .title("🚌 Bus $busNo")
                        .snippet(address)
                        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE))
                    
                    busMarker = googleMap.addMarker(markerOptions)
                    busMarker?.showInfoWindow()
                    
                    // Move camera to bus location with animation
                    googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, 16f))
                    android.util.Log.d("LiveTracking", "✅ Marker created successfully at $latLng")
                    Toast.makeText(this, "✅ Bus found on map!", Toast.LENGTH_SHORT).show()
                } else {
                    android.util.Log.d("LiveTracking", "Updating existing marker position")
                    // Update existing marker position
                    busMarker?.position = latLng
                    busMarker?.snippet = address
                    busMarker?.showInfoWindow()
                }
                
                // Update status text with address
                val statusText = "📍 $address\n⚡ Speed: ${String.format("%.1f", speed)} km/h | 🕐 ${formatTimestamp(timestamp)}"
                binding.textViewStatus.text = statusText
                android.util.Log.d("LiveTracking", "Status updated: $statusText")
            } catch (e: Exception) {
                android.util.Log.e("LiveTracking", "Error updating marker", e)
                Toast.makeText(this, "Error updating map: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    private fun getAddressFromLocation(lat: Double, lng: Double): String {
        return try {
            val geocoder = android.location.Geocoder(this, Locale.getDefault())
            val addresses = geocoder.getFromLocation(lat, lng, 1)
            if (addresses != null && addresses.isNotEmpty()) {
                val address = addresses[0]
                val locality = address.locality ?: ""
                val subLocality = address.subLocality ?: ""
                val area = address.thoroughfare ?: ""
                
                when {
                    subLocality.isNotEmpty() && locality.isNotEmpty() -> "$subLocality, $locality"
                    locality.isNotEmpty() -> locality
                    area.isNotEmpty() -> area
                    else -> "Lat: ${String.format("%.4f", lat)}, Lng: ${String.format("%.4f", lng)}"
                }
            } else {
                "Lat: ${String.format("%.4f", lat)}, Lng: ${String.format("%.4f", lng)}"
            }
        } catch (e: Exception) {
            "Lat: ${String.format("%.4f", lat)}, Lng: ${String.format("%.4f", lng)}"
        }
    }

    private fun formatTimestamp(timestamp: Long): String {
        val date = Date(timestamp)
        val format = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
        return format.format(date)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
