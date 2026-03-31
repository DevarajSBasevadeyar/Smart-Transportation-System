package com.college.smarttransport.data.repository

import com.college.smarttransport.data.models.BusLocation
import com.google.firebase.database.*
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class BusLocationRepository {
    private val database: DatabaseReference
    
    init {
        val firebaseDatabase = FirebaseDatabase.getInstance()
        firebaseDatabase.setPersistenceEnabled(true)
        database = firebaseDatabase.getReference("busLocations")
        android.util.Log.d("BusLocationRepo", "Firebase Database URL: ${firebaseDatabase.reference.toString()}")
    }
    
    private val busLocationsRef = database

    // Driver updates location to Firebase - visible to ALL users
    suspend fun updateBusLocation(location: BusLocation) {
        try {
            busLocationsRef.child(location.busId).setValue(
                mapOf(
                    "busId" to location.busId,
                    "lat" to location.lat,
                    "lng" to location.lng,
                    "speed" to location.speed,
                    "timestamp" to location.timestamp
                )
            ).await()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    // Users listen to real-time location updates from Firebase
    fun getBusLocationUpdates(busId: String): Flow<BusLocation?> = callbackFlow {
        android.util.Log.d("BusLocationRepo", "Setting up listener for bus: $busId")
        android.util.Log.d("BusLocationRepo", "Database path: busLocations/$busId")
        
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                android.util.Log.d("BusLocationRepo", "onDataChange called for $busId")
                android.util.Log.d("BusLocationRepo", "Snapshot exists: ${snapshot.exists()}")
                android.util.Log.d("BusLocationRepo", "Snapshot value: ${snapshot.value}")
                
                try {
                    if (snapshot.exists()) {
                        val data = snapshot.value as? Map<*, *>
                        android.util.Log.d("BusLocationRepo", "Data map: $data")
                        
                        if (data != null) {
                            val lat = (data["lat"] as? Number)?.toDouble() ?: 0.0
                            val lng = (data["lng"] as? Number)?.toDouble() ?: 0.0
                            val speed = (data["speed"] as? Number)?.toDouble() ?: 0.0
                            val timestamp = (data["timestamp"] as? Number)?.toLong() ?: System.currentTimeMillis()
                            
                            android.util.Log.d("BusLocationRepo", "Parsed: lat=$lat, lng=$lng, speed=$speed, timestamp=$timestamp")
                            
                            val location = BusLocation(
                                busId = data["busId"] as? String ?: busId,
                                lat = lat,
                                lng = lng,
                                speed = speed,
                                timestamp = timestamp
                            )
                            android.util.Log.d("BusLocationRepo", "Sending location: $location")
                            trySend(location)
                        } else {
                            android.util.Log.w("BusLocationRepo", "Data is null for $busId")
                            trySend(null)
                        }
                    } else {
                        android.util.Log.w("BusLocationRepo", "Snapshot does not exist for $busId")
                        trySend(null)
                    }
                } catch (e: Exception) {
                    android.util.Log.e("BusLocationRepo", "Error parsing location data", e)
                    e.printStackTrace()
                    trySend(null)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                android.util.Log.e("BusLocationRepo", "Database error: ${error.message}", error.toException())
                close(error.toException())
            }
        }

        busLocationsRef.child(busId).addValueEventListener(listener)
        android.util.Log.d("BusLocationRepo", "Listener attached for $busId")

        awaitClose {
            android.util.Log.d("BusLocationRepo", "Removing listener for $busId")
            busLocationsRef.child(busId).removeEventListener(listener)
        }
    }

    // Get all active bus locations
    fun getAllBusLocations(): Flow<Map<String, BusLocation>> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val locations = mutableMapOf<String, BusLocation>()
                for (child in snapshot.children) {
                    try {
                        val data = child.value as? Map<*, *>
                        if (data != null) {
                            val busId = data["busId"] as? String ?: child.key ?: continue
                            val location = BusLocation(
                                busId = busId,
                                lat = (data["lat"] as? Number)?.toDouble() ?: 0.0,
                                lng = (data["lng"] as? Number)?.toDouble() ?: 0.0,
                                speed = (data["speed"] as? Number)?.toDouble() ?: 0.0,
                                timestamp = (data["timestamp"] as? Number)?.toLong() ?: 0L
                            )
                            locations[busId] = location
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
                trySend(locations)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }

        busLocationsRef.addValueEventListener(listener)

        awaitClose {
            busLocationsRef.removeEventListener(listener)
        }
    }
}