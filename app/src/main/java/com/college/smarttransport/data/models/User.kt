package com.college.smarttransport.data.models

data class User(
    val uid: String = "",
    val email: String = "",
    val name: String = "",
    val role: String = "user" // "admin" or "user"
)