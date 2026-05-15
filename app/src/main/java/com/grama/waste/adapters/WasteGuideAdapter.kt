package com.grama.waste.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.grama.waste.databinding.ItemWasteBinding
import com.grama.waste.models.WasteItem
import com.grama.waste.utils.ImageUtils

class WasteItemAdapter(private val items: List<WasteItem>) :
    RecyclerView.Adapter<WasteItemAdapter.WasteItemViewHolder>() {

    inner class WasteItemViewHolder(private val binding: ItemWasteBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: WasteItem) {
            binding.apply {
                nameText.text = item.name
                kannadaText.text = item.kannada
                descriptionText.text = item.description

                val tips = item.disposalTips.joinToString("\n• ", "• ")
                tipsText.text = tips

                recyclingText.text = if (item.recyclingPossible) "♻️ Recyclable" else "❌ Not Recyclable"

                if (item.imageUrl.isNotEmpty()) {
                    ImageUtils.loadImage(itemView.context, imageView, item.imageUrl)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WasteItemViewHolder {
        val binding = ItemWasteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return WasteItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WasteItemViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}

class WasteGuideAdapter(private val wasteCategories: List<List<WasteItem>>) :
    RecyclerView.Adapter<WasteGuideAdapter.WasteGuideViewHolder>() {

    inner class WasteGuideViewHolder(private val binding: ItemWasteBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: WasteItem) {
            binding.apply {
                nameText.text = item.name
                kannadaText.text = item.kannada
                descriptionText.text = item.description

                val tips = item.disposalTips.joinToString("\n• ", "• ")
                tipsText.text = tips

                recyclingText.text = if (item.recyclingPossible) "♻️ Recyclable" else "❌ Not Recyclable"

                if (item.imageUrl.isNotEmpty()) {
                    ImageUtils.loadImage(itemView.context, imageView, item.imageUrl)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WasteGuideViewHolder {
        val binding = ItemWasteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return WasteGuideViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WasteGuideViewHolder, position: Int) {
        // This is a simplified adapter for the ViewPager - in a real app,
        // you'd use FragmentStateAdapter with RecyclerViews for each tab
    }

    override fun getItemCount(): Int = wasteCategories.sumOf { it.size }
}
