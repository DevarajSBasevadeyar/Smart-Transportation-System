package com.college.smarttransport.data.repository

import com.college.smarttransport.data.models.Route
import kotlinx.coroutines.delay

class RouteRepository {
    private val routes = mutableListOf<Route>()
    private var nextId = 11

    init {
        // Pre-populate with actual college buses
        routes.addAll(listOf(
            // Morning routes: AGM College Varur to Dharwad
            Route(id = "1", busNo = "KA-63-A-2501", from = "AGM College Varur", to = "Dharwad", time = "07:00 AM"),
            Route(id = "2", busNo = "KA-63-A-2403", from = "AGM College Varur", to = "Dharwad", time = "07:30 AM"),
            Route(id = "4", busNo = "KA-48-7625", from = "AGM College Varur", to = "Dharwad", time = "08:00 AM"),
            Route(id = "5", busNo = "KA-22-B-2207", from = "AGM College Varur", to = "Dharwad", time = "08:30 AM"),
            Route(id = "7", busNo = "KA-27-C-1966", from = "AGM College Varur", to = "Dharwad", time = "09:00 AM"),
            Route(id = "9", busNo = "KA-53-A-1799", from = "AGM College Varur", to = "Dharwad", time = "09:30 AM"),
            Route(id = "12", busNo = "KA-63-A-3782", from = "AGM College Varur", to = "Dharwad", time = "10:00 AM"),
            Route(id = "13", busNo = "KA-63-A-3825", from = "AGM College Varur", to = "Dharwad", time = "10:30 AM"),
            
            // Evening return routes: Dharwad to AGM College Varur
            Route(id = "21", busNo = "KA-63-A-2501", from = "Dharwad", to = "AGM College Varur", time = "04:00 PM"),
            Route(id = "22", busNo = "KA-63-A-2403", from = "Dharwad", to = "AGM College Varur", time = "04:30 PM"),
            Route(id = "24", busNo = "KA-48-7625", from = "Dharwad", to = "AGM College Varur", time = "05:00 PM"),
            Route(id = "25", busNo = "KA-22-B-2207", from = "Dharwad", to = "AGM College Varur", time = "05:30 PM"),
            Route(id = "27", busNo = "KA-27-C-1966", from = "Dharwad", to = "AGM College Varur", time = "06:00 PM"),
            Route(id = "29", busNo = "KA-53-A-1799", from = "Dharwad", to = "AGM College Varur", time = "06:30 PM"),
            Route(id = "32", busNo = "KA-63-A-3782", from = "Dharwad", to = "AGM College Varur", time = "07:00 PM"),
            Route(id = "33", busNo = "KA-63-A-3825", from = "Dharwad", to = "AGM College Varur", time = "07:30 PM")
        ))
    }

    suspend fun getAllRoutes(): List<Route> {
        delay(300) // Simulate network delay
        return routes.toList()
    }

    suspend fun getRoutesByFromAndTo(from: String, to: String): List<Route> {
        delay(300)
        return routes.filter { it.from == from && it.to == to }
    }

    suspend fun addRoute(route: Route): Result<String> {
        delay(300)
        return try {
            val newRoute = route.copy(id = nextId.toString())
            routes.add(newRoute)
            nextId++
            Result.success(newRoute.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateRoute(routeId: String, route: Route): Result<Unit> {
        delay(300)
        return try {
            val index = routes.indexOfFirst { it.id == routeId }
            if (index != -1) {
                routes[index] = route
                Result.success(Unit)
            } else {
                Result.failure(Exception("Route not found"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteRoute(routeId: String): Result<Unit> {
        delay(300)
        return try {
            routes.removeIf { it.id == routeId }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getUniqueStops(): List<String> {
        delay(300)
        val stops = mutableSetOf<String>()
        routes.forEach { route ->
            stops.add(route.from)
            stops.add(route.to)
        }
        return stops.toList().sorted()
    }
}