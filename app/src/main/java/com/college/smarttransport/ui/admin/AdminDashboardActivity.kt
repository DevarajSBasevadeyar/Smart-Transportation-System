package com.college.smarttransport.ui.admin

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.college.smarttransport.R
import com.college.smarttransport.data.models.Route
import com.college.smarttransport.data.repository.AuthRepository
import com.college.smarttransport.data.repository.RouteRepository
import com.college.smarttransport.databinding.ActivityAdminDashboardBinding
import com.college.smarttransport.databinding.DialogAddRouteBinding
import com.college.smarttransport.ui.admin.adapters.RouteManagementAdapter
import com.college.smarttransport.ui.auth.LoginActivity
import kotlinx.coroutines.launch

class AdminDashboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAdminDashboardBinding
    private val authRepository = AuthRepository()
    private val routeRepository = RouteRepository()
    private lateinit var routeAdapter: RouteManagementAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            binding = ActivityAdminDashboardBinding.inflate(layoutInflater)
            setContentView(binding.root)

            setupToolbar()
            setupRecyclerView()
            setupClickListeners()
            loadRoutes()
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun setupToolbar() {
        try {
            setSupportActionBar(binding.toolbar)
            supportActionBar?.title = getString(R.string.admin_dashboard)
        } catch (e: Exception) {
            // Toolbar setup failed, hide it
            binding.toolbar.visibility = android.view.View.GONE
        }
    }

    private fun setupRecyclerView() {
        routeAdapter = RouteManagementAdapter(
            onEditClick = { route -> showEditRouteDialog(route) },
            onDeleteClick = { route -> showDeleteConfirmation(route) }
        )
        binding.recyclerViewRoutes.apply {
            layoutManager = LinearLayoutManager(this@AdminDashboardActivity)
            adapter = routeAdapter
        }
    }

    private fun setupClickListeners() {
        binding.fabAddRoute.setOnClickListener {
            showAddRouteDialog()
        }

        binding.btnOperationsAlerts.setOnClickListener {
            try {
                Toast.makeText(this, "Opening Operations Alerts...", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, OperationsAlertsActivity::class.java)
                startActivity(intent)
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }

        binding.btnManageUsers.setOnClickListener {
            Toast.makeText(this, "User management feature coming soon", Toast.LENGTH_SHORT).show()
        }

        // Driver Mode button removed - GPS tracker handles location now

        binding.btnLogout.setOnClickListener {
            logout()
        }
    }

    private fun loadRoutes() {
        binding.progressBar.visibility = android.view.View.VISIBLE
        lifecycleScope.launch {
            val routes = routeRepository.getAllRoutes()
            binding.progressBar.visibility = android.view.View.GONE
            routeAdapter.updateRoutes(routes)
        }
    }

    private fun showAddRouteDialog() {
        val dialogBinding = DialogAddRouteBinding.inflate(layoutInflater)
        
        AlertDialog.Builder(this)
            .setTitle("Add New Route")
            .setView(dialogBinding.root)
            .setPositiveButton("Add") { _, _ ->
                val busNo = dialogBinding.etBusNo.text.toString().trim()
                val from = dialogBinding.etFrom.text.toString().trim()
                val to = dialogBinding.etTo.text.toString().trim()
                val time = dialogBinding.etTime.text.toString().trim()

                if (validateRouteInput(busNo, from, to, time)) {
                    addRoute(Route(busNo = busNo, from = from, to = to, time = time))
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showEditRouteDialog(route: Route) {
        val dialogBinding = DialogAddRouteBinding.inflate(layoutInflater)
        
        // Pre-fill the fields
        dialogBinding.etBusNo.setText(route.busNo)
        dialogBinding.etFrom.setText(route.from)
        dialogBinding.etTo.setText(route.to)
        dialogBinding.etTime.setText(route.time)
        
        AlertDialog.Builder(this)
            .setTitle("Edit Route")
            .setView(dialogBinding.root)
            .setPositiveButton("Update") { _, _ ->
                val busNo = dialogBinding.etBusNo.text.toString().trim()
                val from = dialogBinding.etFrom.text.toString().trim()
                val to = dialogBinding.etTo.text.toString().trim()
                val time = dialogBinding.etTime.text.toString().trim()

                if (validateRouteInput(busNo, from, to, time)) {
                    updateRoute(route.id, Route(id = route.id, busNo = busNo, from = from, to = to, time = time))
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showDeleteConfirmation(route: Route) {
        AlertDialog.Builder(this)
            .setTitle("Delete Route")
            .setMessage("Are you sure you want to delete Bus ${route.busNo} route from ${route.from} to ${route.to}?")
            .setPositiveButton("Delete") { _, _ ->
                deleteRoute(route.id)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun validateRouteInput(busNo: String, from: String, to: String, time: String): Boolean {
        if (busNo.isEmpty() || from.isEmpty() || to.isEmpty() || time.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

    private fun addRoute(route: Route) {
        lifecycleScope.launch {
            val result = routeRepository.addRoute(route)
            result.fold(
                onSuccess = {
                    Toast.makeText(this@AdminDashboardActivity, "Route added successfully", Toast.LENGTH_SHORT).show()
                    loadRoutes()
                },
                onFailure = { exception ->
                    Toast.makeText(this@AdminDashboardActivity, "Failed to add route: ${exception.message}", Toast.LENGTH_LONG).show()
                }
            )
        }
    }

    private fun updateRoute(routeId: String, route: Route) {
        lifecycleScope.launch {
            val result = routeRepository.updateRoute(routeId, route)
            result.fold(
                onSuccess = {
                    Toast.makeText(this@AdminDashboardActivity, "Route updated successfully", Toast.LENGTH_SHORT).show()
                    loadRoutes()
                },
                onFailure = { exception ->
                    Toast.makeText(this@AdminDashboardActivity, "Failed to update route: ${exception.message}", Toast.LENGTH_LONG).show()
                }
            )
        }
    }

    private fun deleteRoute(routeId: String) {
        lifecycleScope.launch {
            val result = routeRepository.deleteRoute(routeId)
            result.fold(
                onSuccess = {
                    Toast.makeText(this@AdminDashboardActivity, "Route deleted successfully", Toast.LENGTH_SHORT).show()
                    loadRoutes()
                },
                onFailure = { exception ->
                    Toast.makeText(this@AdminDashboardActivity, "Failed to delete route: ${exception.message}", Toast.LENGTH_LONG).show()
                }
            )
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        // Temporarily disabled menu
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