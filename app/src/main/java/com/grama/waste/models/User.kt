package com.grama.waste.models

data class User(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val profileImageUrl: String = "",
    val isAdmin: Boolean = false,
    val notificationsEnabled: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)
