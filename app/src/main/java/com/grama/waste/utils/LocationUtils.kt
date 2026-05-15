package com.grama.waste.utils

import android.location.Location

object LocationUtils {

    fun calculateDistance(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Float {
        val results = FloatArray(1)
        Location.distanceBetween(lat1, lon1, lat2, lon2, results)
        return results[0]
    }

    fun isNearby(userLat: Double, userLon: Double, targetLat: Double, targetLon: Double, radiusMeters: Float): Boolean {
        val distance = calculateDistance(userLat, userLon, targetLat, targetLon)
        return distance <= radiusMeters
    }

    fun formatCoordinates(latitude: Double, longitude: Double): String {
        return String.format("%.4f, %.4f", latitude, longitude)
    }
}
