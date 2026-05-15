package com.grama.waste.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.grama.waste.MyApplication
import com.grama.waste.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
    }

    private fun setupListeners() {
        binding.trackingCard.setOnClickListener {
            startActivity(Intent(this, TractorTrackingActivity::class.java))
        }

        binding.reportCard.setOnClickListener {
            startActivity(Intent(this, BlackspotReportActivity::class.java))
        }

        binding.wasteGuideCard.setOnClickListener {
            startActivity(Intent(this, WasteGuideActivity::class.java))
        }

        binding.aiCard.setOnClickListener {
            startActivity(Intent(this, AIClassificationActivity::class.java))
        }

        binding.adminCard.setOnClickListener {
            startActivity(Intent(this, AdminDashboardActivity::class.java))
        }

        binding.logoutButton.setOnClickListener {
            MyApplication.firebaseManager.logoutUser()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
