package com.grama.waste.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.grama.waste.MyApplication
import com.grama.waste.databinding.ActivityBlackspotReportBinding
import com.grama.waste.firebase.BlackspotRepository
import com.grama.waste.firebase.StorageManager
import com.grama.waste.models.BlackspotReport
import com.grama.waste.utils.PermissionHelper
import kotlinx.coroutines.launch

class BlackspotReportActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBlackspotReportBinding
    private val blackspotRepository = BlackspotRepository(MyApplication.firebaseManager)
    private val storageManager = StorageManager(MyApplication.firebaseManager)
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private var selectedImageUri: Uri? = null
    private var currentLatitude = 0.0
    private var currentLongitude = 0.0

    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            selectedImageUri = uri
            binding.imagePreview.setImageURI(uri)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBlackspotReportBinding.inflate(layoutInflater)
        setContentView(binding.root)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        setupListeners()
        fetchCurrentLocation()
    }

    private fun setupListeners() {
        binding.selectImageButton.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        binding.submitButton.setOnClickListener {
            val description = binding.descriptionInput.text.toString().trim()
            val severity = binding.severitySpinner.selectedItem.toString()

            if (description.isEmpty()) {
                Toast.makeText(this, "Enter description", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (selectedImageUri == null) {
                Toast.makeText(this, "Select an image", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            submitReport(description, severity)
        }

        binding.backButton.setOnClickListener {
            finish()
        }
    }

    @Suppress("MissingPermission")
    private fun fetchCurrentLocation() {
        if (PermissionHelper.hasLocationPermission(this)) {
            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                if (location != null) {
                    currentLatitude = location.latitude
                    currentLongitude = location.longitude
                    binding.locationText.text = "Lat: $currentLatitude, Lon: $currentLongitude"
                }
            }
        }
    }

    private fun submitReport(description: String, severity: String) {
        lifecycleScope.launch {
            // Upload image first
            val uploadResult = storageManager.uploadBlackspotImage(selectedImageUri!!, "temp_id")

            if (uploadResult.isSuccess) {
                val imageUrl = uploadResult.getOrNull() ?: ""

                // Create report
                val report = BlackspotReport(
                    userId = MyApplication.firebaseManager.getCurrentUser()?.uid ?: "",
                    latitude = currentLatitude,
                    longitude = currentLongitude,
                    description = description,
                    photoUrl = imageUrl,
                    severity = severity
                )

                val result = blackspotRepository.addBlackspotReport(report)

                if (result.isSuccess) {
                    Toast.makeText(this@BlackspotReportActivity, "Report submitted successfully", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this@BlackspotReportActivity, "Failed to submit report", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this@BlackspotReportActivity, "Failed to upload image", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
