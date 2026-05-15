package com.grama.waste.models

data class BlackspotReport(
    val reportId: String = "",
    val userId: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val description: String = "",
    val photoUrl: String = "",
    val wasteType: String = "", // dry, wet, mixed
    val severity: String = "", // low, medium, high
    val timestamp: Long = System.currentTimeMillis(),
    val status: String = "open", // open, assigned, resolved
    val location: String = ""
)
