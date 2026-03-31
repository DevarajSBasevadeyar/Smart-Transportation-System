package com.college.smarttransport.data.models

data class BusLocation(
    val busId: String = "",
    val lat: Double = 0.0,
    val lng: Double = 0.0,
    val timestamp: Long = 0L,
    val speed: Double = 0.0
)