package com.grama.waste.activities

import android.location.Location
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.grama.waste.MyApplication
import com.grama.waste.R
import com.grama.waste.databinding.ActivityTractorTrackingBinding
import com.grama.waste.firebase.TractorRepository
import com.grama.waste.utils.Constants
import kotlinx.coroutines.launch

class TractorTrackingActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var binding: ActivityTractorTrackingBinding
    private lateinit var googleMap: GoogleMap
    private val tractorRepository = TractorRepository(MyApplication.firebaseManager)
    private val defaultLocation = LatLng(Constants.DEFAULT_LATITUDE, Constants.DEFAULT_LONGITUDE)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTractorTrackingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val mapFragment = supportFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)

        binding.backButton.setOnClickListener {
            finish()
        }
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map

        // Set default camera location (Bangalore)
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(defaultLocation, Constants.DEFAULT_ZOOM))

        // Subscribe to tractor updates
        lifecycleScope.launch {
            tractorRepository.getTractorLocationUpdates("tractor_1").collect { tractor ->
                if (tractor != null) {
                    val tractorLatLng = LatLng(tractor.latitude, tractor.longitude)
                    googleMap.clear()
                    googleMap.addMarker(
                        MarkerOptions()
                            .position(tractorLatLng)
                            .title("Garbage Tractor")
                            .snippet("Status: ${tractor.status}")
                    )
                    googleMap.animateCamera(CameraUpdateFactory.newLatLng(tractorLatLng))
                }
            }
        }
    }
}
