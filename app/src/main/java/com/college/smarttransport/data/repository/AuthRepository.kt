package com.college.smarttransport.data.repository

import com.college.smarttransport.data.models.User
import kotlinx.coroutines.delay

class AuthRepository {
    companion object {
        // Hardcoded credentials
        private const val ADMIN_EMAIL = "admin"
        private const val ADMIN_PASSWORD = "admin123"
        private const val USER_EMAIL = "user"
        private const val USER_PASSWORD = "user123"
        
        private var currentLoggedInUser: User? = null
    }

    suspend fun login(email: String, password: String): Result<User> {
        return try {
            // Simulate network delay
            delay(500)
            
            val user = when {
                email == ADMIN_EMAIL && password == ADMIN_PASSWORD -> {
                    User(
                        uid = "admin_001",
                        email = "admin@college.edu",
                        name = "Admin User",
                        role = "admin"
                    )
                }
                email == USER_EMAIL && password == USER_PASSWORD -> {
                    User(
                        uid = "user_001",
                        email = "user@college.edu",
                        name = "Regular User",
                        role = "user"
                    )
                }
                else -> {
                    throw Exception("Invalid credentials")
                }
            }
            
            currentLoggedInUser = user
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getCurrentUser(): User? {
        return currentLoggedInUser
    }

    fun logout() {
        currentLoggedInUser = null
    }

    fun isLoggedIn(): Boolean {
        return currentLoggedInUser != null
    }
}