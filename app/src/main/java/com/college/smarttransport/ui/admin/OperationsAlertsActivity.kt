package com.college.smarttransport.ui.admin

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.college.smarttransport.R
import com.college.smarttransport.data.models.AlertType
import com.college.smarttransport.data.models.OperationAlert
import com.college.smarttransport.data.repository.OperationAlertsRepository
import com.college.smarttransport.databinding.ActivityOperationsAlertsBinding
import com.college.smarttransport.ui.admin.adapters.AlertsAdapter
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import kotlinx.coroutines.launch

class OperationsAlertsActivity : AppCompatActivity(), OnMapReadyCallback {
    private lateinit var binding: ActivityOperationsAlertsBinding
    private val alertsRepository = OperationAlertsRepository()
    private lateinit var alertsAdapter: AlertsAdapter
    private var allAlerts = listOf<OperationAlert>()
    private var googleMap: GoogleMap? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOperationsAlertsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        setupFilters()
        setupMap()
        loadAlerts()
    }

    private fun setupToolbar() {
        try {
            setSupportActionBar(binding.toolbar)
            supportActionBar?.apply {
                title = "Operations & Alerts"
                setDisplayHomeAsUpEnabled(true)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun setupRecyclerView() {
        alertsAdapter = AlertsAdapter { alert ->
            showAlertOnMap(alert)
        }
        binding.recyclerViewAlerts.apply {
            layoutManager = LinearLayoutManager(this@OperationsAlertsActivity)
            adapter = alertsAdapter
        }
    }

    private fun setupFilters() {
        // Setup bus filter spinner
        val busNumbers = listOf("All Buses", "01", "02", "03", "04", "05", "06", "07", "08")
        val busAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, busNumbers)
        busAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerBusFilter.adapter = busAdapter

        // Setup alert type filter spinner
        val alertTypes = listOf("All Types", "Overspeeding", "Route Deviation", "Prolonged Stop")
        val typeAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, alertTypes)
        typeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerAlertTypeFilter.adapter = typeAdapter

        // Setup filter button
        binding.btnApplyFilters.setOnClickListener {
            applyFilters()
        }
    }

    private fun setupMap() {
        try {
            val mapFragment = supportFragmentManager.findFragmentById(R.id.mapFragment) as? SupportMapFragment
            mapFragment?.getMapAsync(this)
        } catch (e: Exception) {
            e.printStackTrace()
            // Map setup failed, hide map section
        }
    }

    override fun onMapReady(map: GoogleMap) {
        try {
            googleMap = map
            // Set default camera position to Dharwad, Karnataka
            val defaultLocation = LatLng(15.3647, 75.1240)
            googleMap?.moveCamera(CameraUpdateFactory.newLatLngZoom(defaultLocation, 12f))
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun loadAlerts() {
        binding.progressBar.visibility = android.view.View.VISIBLE
        lifecycleScope.launch {
            alertsRepository.getAlertsRealtime().collect { alerts ->
                binding.progressBar.visibility = android.view.View.GONE
                allAlerts = alerts
                alertsAdapter.updateAlerts(alerts)
                
                if (alerts.isEmpty()) {
                    binding.textViewNoAlerts.visibility = android.view.View.VISIBLE
                    binding.recyclerViewAlerts.visibility = android.view.View.GONE
                } else {
                    binding.textViewNoAlerts.visibility = android.view.View.GONE
                    binding.recyclerViewAlerts.visibility = android.view.View.VISIBLE
                }
            }
        }
    }

    private fun applyFilters() {
        val selectedBus = binding.spinnerBusFilter.selectedItem.toString()
        val selectedType = binding.spinnerAlertTypeFilter.selectedItem.toString()

        var filteredAlerts = allAlerts

        // Filter by bus
        if (selectedBus != "All Buses") {
            filteredAlerts = filteredAlerts.filter { it.busNo == selectedBus }
        }

        // Filter by alert type
        if (selectedType != "All Types") {
            val alertType = when (selectedType) {
                "Overspeeding" -> AlertType.OVERSPEEDING
                "Route Deviation" -> AlertType.ROUTE_DEVIATION
                "Prolonged Stop" -> AlertType.PROLONGED_STOP
                else -> null
            }
            alertType?.let { type ->
                filteredAlerts = filteredAlerts.filter { it.type == type }
            }
        }

        alertsAdapter.updateAlerts(filteredAlerts)

        if (filteredAlerts.isEmpty()) {
            binding.textViewNoAlerts.visibility = android.view.View.VISIBLE
            binding.recyclerViewAlerts.visibility = android.view.View.GONE
        } else {
            binding.textViewNoAlerts.visibility = android.view.View.GONE
            binding.recyclerViewAlerts.visibility = android.view.View.VISIBLE
        }
    }

    private fun showAlertOnMap(alert: OperationAlert) {
        googleMap?.let { map ->
            val location = LatLng(alert.location.lat, alert.location.lng)
            
            // Clear existing markers
            map.clear()
            
            // Add marker for the alert
            val markerOptions = MarkerOptions()
                .position(location)
                .title("Bus ${alert.busNo} - ${alert.type.name}")
                .snippet(alert.details)
            
            map.addMarker(markerOptions)
            map.animateCamera(CameraUpdateFactory.newLatLngZoom(location, 15f))
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}