package com.college.smarttransport.data.models

data class RouteGeofence(
    val routeId: String = "",
    val name: String = "",
    val pathCoords: List<LatLng> = emptyList()
)

data class LatLng(
    val lat: Double = 0.0,
    val lng: Double = 0.0
)