package com.grama.waste.models

data class TractorLocation(
    val tractorId: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val heading: Float = 0f,
    val speed: Float = 0f,
    val timestamp: Long = System.currentTimeMillis(),
    val driverId: String = "",
    val status: String = "active" // active, inactive, maintenance
)
