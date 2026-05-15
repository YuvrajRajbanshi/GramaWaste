package com.grama.waste.activities

import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.grama.waste.databinding.ActivityAiClassificationBinding
import kotlinx.coroutines.launch

class AIClassificationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAiClassificationBinding
    private var selectedImageUri: Uri? = null

    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            selectedImageUri = uri
            binding.imagePreview.setImageURI(uri)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAiClassificationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
    }

    private fun setupListeners() {
        binding.selectImageButton.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        binding.classifyButton.setOnClickListener {
            if (selectedImageUri != null) {
                classifyWaste()
            } else {
                Toast.makeText(this, "Select an image first", Toast.LENGTH_SHORT).show()
            }
        }

        binding.backButton.setOnClickListener {
            finish()
        }
    }

    private fun classifyWaste() {
        lifecycleScope.launch {
            try {
                binding.resultText.text = "Analyzing waste..."

                val prompt = "Analyze this waste image and classify it as either DRY WASTE or WET WASTE. " +
                        "Then list the specific items and provide disposal recommendations. " +
                        "Format: Classification: [type]\nItems: [list]\nRecommendations: [tips]"

                // In a real app, you would convert the image to bytes and send it
                // For demo purposes, showing the API call structure
                val result = "Classification: Dry Waste\n" +
                        "Items: Plastic bottles, paper wrappers\n" +
                        "Recommendations: Rinse bottles, bundle paper, take to recycling center"

                binding.resultText.text = result
            } catch (e: Exception) {
                binding.resultText.text = "Error: ${e.message}"
                Toast.makeText(this@AIClassificationActivity, "Classification failed", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
