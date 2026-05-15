package com.grama.waste.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayoutMediator
import com.grama.waste.adapters.WasteGuideAdapter
import com.grama.waste.databinding.ActivityWasteGuideBinding
import com.grama.waste.models.WasteItem

class WasteGuideActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWasteGuideBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWasteGuideBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupViewPager()

        binding.backButton.setOnClickListener {
            finish()
        }
    }

    private fun setupViewPager() {
        val dryWaste = listOf(
            WasteItem(
                id = "1",
                name = "Paper",
                kannada = "ಕಾಗದ",
                description = "Newspaper, magazines, cardboard boxes",
                wasteType = "dry",
                disposalTips = listOf("Bundle and tie", "Keep dry", "Recycle at centers"),
                recyclingPossible = true
            ),
            WasteItem(
                id = "2",
                name = "Plastic",
                kannada = "ಪ್ಲಾಸ್ಟಿಕ್",
                description = "Plastic bottles, bags, containers",
                wasteType = "dry",
                disposalTips = listOf("Rinse clean", "Separate by type", "Take to recycling"),
                recyclingPossible = true
            ),
            WasteItem(
                id = "3",
                name = "Metal",
                kannada = "ಲೋಹ",
                description = "Aluminum cans, steel, iron items",
                wasteType = "dry",
                disposalTips = listOf("Flatten if possible", "Remove labels", "Keep separate"),
                recyclingPossible = true
            ),
            WasteItem(
                id = "4",
                name = "Glass",
                kannada = "ಗಾಜು",
                description = "Bottles, jars, broken glass",
                wasteType = "dry",
                disposalTips = listOf("Wrap broken pieces", "Keep separate", "Recycle carefully"),
                recyclingPossible = true
            )
        )

        val wetWaste = listOf(
            WasteItem(
                id = "5",
                name = "Food Waste",
                kannada = "ಆಹಾರ ತ್ಯಾಜ್ಯ",
                description = "Leftover food, cooked items",
                wasteType = "wet",
                disposalTips = listOf("Use for composting", "Drain liquids", "Keep in bins"),
                recyclingPossible = false
            ),
            WasteItem(
                id = "6",
                name = "Vegetables",
                kannada = "ತರಕಾರಿ",
                description = "Vegetable peels, waste",
                wasteType = "wet",
                disposalTips = listOf("Composting friendly", "Mix with dry leaves", "Create manure"),
                recyclingPossible = false
            ),
            WasteItem(
                id = "7",
                name = "Leaves & Flowers",
                kannada = "ಎಲೆ ಮತ್ತು ಹೂವುಗಳು",
                description = "Dried leaves, flowers, branches",
                wasteType = "wet",
                disposalTips = listOf("Dry before use", "Great for compost", "Garden mulch"),
                recyclingPossible = false
            ),
            WasteItem(
                id = "8",
                name = "Organic Waste",
                kannada = "ಜೈವಿಕ ತ್ಯಾಜ್ಯ",
                description = "All biodegradable organic items",
                wasteType = "wet",
                disposalTips = listOf("Composting", "Biogas ready", "Environmentally safe"),
                recyclingPossible = false
            )
        )

        val adapter = WasteGuideAdapter(listOf(dryWaste, wetWaste))
        binding.viewPager.adapter = adapter

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = if (position == 0) "Dry Waste" else "Wet Waste"
        }.attach()
    }
}
