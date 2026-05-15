package com.grama.waste.utils

object Constants {
    // Firebase Paths
    const val TRACTORS_PATH = "tractors"
    const val BLACKSPOTS_PATH = "blackspots"
    const val USERS_PATH = "users"
    const val WASTE_ITEMS_PATH = "waste_items"

    // Notification
    const val CHANNEL_ID = "grama_waste_channel"
    const val NEARBY_ALERT_NOTIFICATION_ID = 101
    const val REPORT_UPDATE_NOTIFICATION_ID = 102

    // Location
    const val LOCATION_UPDATE_INTERVAL = 10000L // 10 seconds
    const val NEARBY_RADIUS_METERS = 500f

    // Maps
    const val DEFAULT_ZOOM = 15f

    // Bangalore Coordinates (Demo Default)
    const val DEFAULT_LATITUDE = 13.0827
    const val DEFAULT_LONGITUDE = 80.2707

    // Request Codes
    const val REQUEST_CODE_LOCATION_PERMISSION = 100
    const val REQUEST_CODE_CAMERA_PERMISSION = 101
    const val REQUEST_CODE_STORAGE_PERMISSION = 102
    const val REQUEST_CODE_PICK_IMAGE = 103
    const val REQUEST_CODE_TAKE_PHOTO = 104

    // Firebase Storage
    const val BLACKSPOT_IMAGES_PATH = "blackspot_reports/"
    const val PROFILE_IMAGES_PATH = "profiles/"

    // Waste Classification
    val DRY_WASTE = listOf("Paper", "Plastic", "Metal", "Glass", "Cardboard")
    val WET_WASTE = listOf("Food", "Vegetables", "Organic", "Leaves", "Flowers")

    // Admin Email (for demo)
    const val ADMIN_EMAIL = "admin@gramaWaste.com"
}
