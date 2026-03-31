package com.college.smarttransport.ui.user

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.college.smarttransport.R
import com.college.smarttransport.data.models.Route
import com.college.smarttransport.data.repository.AuthRepository
import com.college.smarttransport.data.repository.RouteRepository
import com.college.smarttransport.databinding.ActivityUserDashboardBinding
import com.college.smarttransport.ui.auth.LoginActivity
import com.college.smarttransport.ui.user.adapters.BusListAdapter
import kotlinx.coroutines.launch

class UserDashboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityUserDashboardBinding
    private val authRepository = AuthRepository()
    private val routeRepository = RouteRepository()
    private lateinit var busListAdapter: BusListAdapter
    private var allStops = listOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            binding = ActivityUserDashboardBinding.inflate(layoutInflater)
            setContentView(binding.root)

            // Initialize stops immediately
            allStops = listOf("AGM College", "Dharwad", "Hubli")
            
            setupToolbar()
            setupRecyclerView()
            setupSpinners()
            setupClickListeners()
            loadStops()
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun setupToolbar() {
        try {
            setSupportActionBar(binding.toolbar)
            supportActionBar?.title = getString(R.string.user_dashboard)
        } catch (e: Exception) {
            // Toolbar setup failed, continue without it
            e.printStackTrace()
        }
    }

    private fun setupRecyclerView() {
        busListAdapter = BusListAdapter { route ->
            navigateToLiveTracking(route.busNo)
        }
        binding.recyclerViewBuses.apply {
            layoutManager = LinearLayoutManager(this@UserDashboardActivity)
            adapter = busListAdapter
        }
    }

    private fun loadStops() {
        lifecycleScope.launch {
            try {
                allStops = routeRepository.getUniqueStops()
                if (allStops.isEmpty()) {
                    // Fallback to hardcoded stops if repository returns empty
                    allStops = listOf("AGM College", "Dharwad", "Hubli")
                }
                setupSpinners()
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(this@UserDashboardActivity, "Error loading stops: ${e.message}", Toast.LENGTH_SHORT).show()
                // Use fallback stops
                allStops = listOf("AGM College", "Dharwad", "Hubli")
                setupSpinners()
            }
        }
    }

    private fun setupSpinners() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, allStops)
        adapter.setDropDownViewResource(android.R.layout.simple_dropdown_item_1line)
        
        binding.spinnerFrom.setAdapter(adapter)
        binding.spinnerTo.setAdapter(adapter)
        
        // Show dropdown on click
        binding.spinnerFrom.setOnClickListener {
            binding.spinnerFrom.showDropDown()
        }
        binding.spinnerTo.setOnClickListener {
            binding.spinnerTo.showDropDown()
        }
    }

    private fun setupClickListeners() {
        binding.btnSearchBuses.setOnClickListener {
            searchBuses()
        }

        binding.btnLogout.setOnClickListener {
            logout()
        }
    }

    private fun searchBuses() {
        val from = binding.spinnerFrom.text.toString().trim()
        val to = binding.spinnerTo.text.toString().trim()

        if (from.isEmpty() || to.isEmpty()) {
            Toast.makeText(this, "Please select both source and destination", Toast.LENGTH_SHORT).show()
            return
        }

        if (from == to) {
            Toast.makeText(this, "Please select different source and destination", Toast.LENGTH_SHORT).show()
            return
        }

        binding.progressBar.visibility = android.view.View.VISIBLE

        lifecycleScope.launch {
            val routes = routeRepository.getRoutesByFromAndTo(from, to)
            binding.progressBar.visibility = android.view.View.GONE

            if (routes.isEmpty()) {
                Toast.makeText(this@UserDashboardActivity, getString(R.string.no_buses_found), Toast.LENGTH_SHORT).show()
                binding.textViewNoBuses.visibility = android.view.View.VISIBLE
                binding.recyclerViewBuses.visibility = android.view.View.GONE
            } else {
                binding.textViewNoBuses.visibility = android.view.View.GONE
                binding.recyclerViewBuses.visibility = android.view.View.VISIBLE
                busListAdapter.updateRoutes(routes)
            }
        }
    }

    private fun navigateToLiveTracking(busNo: String) {
        val intent = Intent(this, LiveTrackingActivity::class.java)
        intent.putExtra("busNo", busNo)
        startActivity(intent)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        // Menu temporarily disabled
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return super.onOptionsItemSelected(item)
    }

    private fun logout() {
        authRepository.logout()
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}