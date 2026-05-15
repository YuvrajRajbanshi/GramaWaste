package com.grama.waste.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.grama.waste.databinding.ItemBlackspotBinding
import com.grama.waste.models.BlackspotReport
import com.grama.waste.utils.ImageUtils
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class BlackspotAdapter(private var reports: List<BlackspotReport>) :
    RecyclerView.Adapter<BlackspotAdapter.BlackspotViewHolder>() {

    inner class BlackspotViewHolder(private val binding: ItemBlackspotBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(report: BlackspotReport) {
            binding.apply {
                descriptionText.text = report.description
                severityText.text = "Severity: ${report.severity}"
                statusText.text = "Status: ${report.status}"
                locationText.text = "Lat: ${String.format("%.4f", report.latitude)}, Lon: ${String.format("%.4f", report.longitude)}"

                val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                timeText.text = sdf.format(Date(report.timestamp))

                if (report.photoUrl.isNotEmpty()) {
                    ImageUtils.loadImage(itemView.context, imageView, report.photoUrl)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BlackspotViewHolder {
        val binding = ItemBlackspotBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BlackspotViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BlackspotViewHolder, position: Int) {
        holder.bind(reports[position])
    }

    override fun getItemCount(): Int = reports.size

    fun updateData(newReports: List<BlackspotReport>) {
        reports = newReports
        notifyDataSetChanged()
    }
}
