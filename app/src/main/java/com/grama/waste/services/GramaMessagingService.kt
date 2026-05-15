package com.grama.waste.services

import android.app.NotificationManager
import android.content.Context
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.grama.waste.utils.NotificationManagerHelper
import com.grama.waste.utils.Constants

class GramaMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        val title = remoteMessage.notification?.title ?: "Grama Waste"
        val message = remoteMessage.notification?.body ?: "New update"
        val messageType = remoteMessage.data["type"] ?: "general"

        showNotification(messageType, title, message)
    }

    override fun onNewToken(token: String) {
        // Send token to backend/Firebase to store user's FCM token
        // This can be used for sending targeted notifications
    }

    private fun showNotification(type: String, title: String, message: String) {
        val notificationManager = NotificationManagerHelper(this)

        when (type) {
            "nearby_alert" -> notificationManager.showNearbyTractorAlert(title, message)
            "report_update" -> notificationManager.showReportUpdateNotification(title, message)
            else -> notificationManager.showReportUpdateNotification(title, message)
        }
    }
}
