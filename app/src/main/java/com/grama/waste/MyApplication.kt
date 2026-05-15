package com.grama.waste

import android.app.Application
import com.grama.waste.firebase.FirebaseManager
import com.grama.waste.utils.NotificationManagerHelper
import com.google.firebase.FirebaseApp

class MyApplication : Application() {

    companion object {
        lateinit var firebaseManager: FirebaseManager
            private set
    }

    override fun onCreate() {
        super.onCreate()

        // Initialize Firebase
        FirebaseApp.initializeApp(this)
        firebaseManager = FirebaseManager()

        // Create notification channels
        val notificationManager = NotificationManagerHelper(this)
        notificationManager.createNotificationChannels()
    }
}
