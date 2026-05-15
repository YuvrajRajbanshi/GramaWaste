package com.grama.waste.models

data class WasteItem(
    val id: String = "",
    val name: String = "",
    val kannada: String = "",
    val description: String = "",
    val imageUrl: String = "",
    val wasteType: String = "", // dry, wet
    val disposalTips: List<String> = emptyList(),
    val recyclingPossible: Boolean = false
)
