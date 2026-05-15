package com.grama.waste.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.grama.waste.MyApplication
import com.grama.waste.R
import com.grama.waste.adapters.BlackspotAdapter
import com.grama.waste.databinding.ActivityAdminDashboardBinding
import com.grama.waste.firebase.BlackspotRepository
import com.grama.waste.utils.Constants
import kotlinx.coroutines.launch

class AdminDashboardActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var binding: ActivityAdminDashboardBinding
    private val blackspotRepository = BlackspotRepository(MyApplication.firebaseManager)
    private lateinit var googleMap: GoogleMap
    private val adapter = BlackspotAdapter(emptyList())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        val mapFragment = supportFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)

        loadAllReports()

        binding.backButton.setOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView() {
        binding.reportsRecycler.layoutManager = LinearLayoutManager(this)
        binding.reportsRecycler.adapter = adapter
    }

    private fun loadAllReports() {
        lifecycleScope.launch {
            blackspotRepository.getAllBlackspots().collect { reports ->
                adapter.updateData(reports)

                // Clear and add markers to map
                googleMap.clear()
                reports.forEach { report ->
                    val latLng = LatLng(report.latitude, report.longitude)
                    googleMap.addMarker(
                        MarkerOptions()
                            .position(latLng)
                            .title(report.description)
                            .snippet("Status: ${report.status}")
                    )
                }

                if (reports.isNotEmpty()) {
                    val firstReport = reports.first()
                    googleMap.moveCamera(
                        CameraUpdateFactory.newLatLngZoom(
                            LatLng(firstReport.latitude, firstReport.longitude),
                            Constants.DEFAULT_ZOOM
                        )
                    )
                }
            }
        }
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        googleMap.moveCamera(
            CameraUpdateFactory.newLatLngZoom(
                LatLng(Constants.DEFAULT_LATITUDE, Constants.DEFAULT_LONGITUDE),
                Constants.DEFAULT_ZOOM
            )
        )
    }
}
