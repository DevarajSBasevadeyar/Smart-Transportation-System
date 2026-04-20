package com.college.smarttransport.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.college.smarttransport.data.repository.AuthRepository
import com.college.smarttransport.databinding.ActivityLoginBinding
import com.college.smarttransport.ui.admin.AdminDashboardActivity
import com.college.smarttransport.ui.user.UserDashboardActivity
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private val authRepository = AuthRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Check if user is already logged in
        if (authRepository.isLoggedIn()) {
            checkUserRoleAndNavigate()
            return
        }

        setupClickListeners()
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
        binding.btnLogin.isEnabled = false
        binding.progressBar.visibility = android.view.View.VISIBLE

        lifecycleScope.launch {
            val result = authRepository.login(email, password)
            
            binding.btnLogin.isEnabled = true
            binding.progressBar.visibility = android.view.View.GONE

            result.fold(
                onSuccess = { user ->
                    Toast.makeText(this@LoginActivity, "Login successful", Toast.LENGTH_SHORT).show()
                    navigateBasedOnRole(user.role)
                },
                onFailure = { exception ->
                    Toast.makeText(this@LoginActivity, "Login failed: ${exception.message}", Toast.LENGTH_LONG).show()
                }
            )
        }
    }

    private fun checkUserRoleAndNavigate() {
        lifecycleScope.launch {
            val user = authRepository.getCurrentUser()
            if (user != null) {
                navigateBasedOnRole(user.role)
            } else {
                // User data not found, stay on login screen
                authRepository.logout()
            }
        }
    }

    private fun navigateBasedOnRole(role: String) {
        val intent = when (role) {
            "admin" -> Intent(this, AdminDashboardActivity::class.java)
            else -> Intent(this, UserDashboardActivity::class.java)
        }
        startActivity(intent)
        finish()
    }
}
