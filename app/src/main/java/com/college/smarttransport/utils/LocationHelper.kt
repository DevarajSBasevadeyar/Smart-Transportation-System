package com.college.smarttransport.utils

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.URL

object LocationHelper {
    // Get approximate location using IP geolocation
    suspend fun getApproximateLocation(): Pair<Double, Double> {
        return withContext(Dispatchers.IO) {
            try {
                // Use free IP geolocation API
                val response = URL("http://ip-api.com/json/").readText()
                val json = JSONObject(response)
                val lat = json.getDouble("lat")
                val lon = json.getDouble("lon")
                Pair(lat, lon)
            } catch (e: Exception) {
                // Fallback to Lingarajnagar, Hubballi
                Pair(15.3647, 75.1240)
            }
        }
    }
    
    // Generate route points around a location
    fun generateRoutePoints(startLat: Double, startLng: Double, numPoints: Int = 8): List<Pair<Double, Double>> {
        val points = mutableListOf<Pair<Double, Double>>()
        points.add(Pair(startLat, startLng))
        
        // Generate points in a route pattern (moving north-east)
        for (i in 1 until numPoints) {
            val latOffset = i * 0.0005 // ~50 meters per step
            val lngOffset = i * 0.0005
            points.add(Pair(startLat + latOffset, startLng + lngOffset))
        }
        
        return points
    }
}
