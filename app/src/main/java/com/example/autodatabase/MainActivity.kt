package com.example.autodatabase

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.autodatabase.adapter.VehicleAdapter
import com.example.autodatabase.databinding.ActivityMainBinding
import com.example.autodatabase.model.Vehicle
import com.example.autodatabase.viewmodel.VehicleViewModel
import com.example.autodatabase.viewmodel.VehicleViewModelFactory
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var vehicleAdapter: VehicleAdapter
    private val viewModel: VehicleViewModel by viewModels {
        VehicleViewModelFactory((application as AutoDatabaseApp).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupObservers()
        insertSampleData()
    }

    private fun setupRecyclerView() {
        vehicleAdapter = VehicleAdapter(emptyList()) { vehicle ->
            openVehicleDetails(vehicle)
        }

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = vehicleAdapter
        }
    }

    private fun setupObservers() {
        lifecycleScope.launch {
            viewModel.fordVehiclesBefore2000.collect { vehicles ->
                vehicleAdapter.updateData(vehicles)
            }
        }
    }

    private fun insertSampleData() {
        val sampleVehicles = listOf(
            Vehicle(1, "Ford", "Ford Motor Company", "Sedan", 1998, "1999-05-15"),
            Vehicle(2, "Ford", "Ford Motor Company", "SUV", 1995, "1997-12-10"),
            Vehicle(3, "Toyota", "Toyota Motor Corp", "Sedan", 1999, "2000-03-20"),
            Vehicle(4, "Ford", "Ford Motor Company", "Coupe", 1997, "1998-08-25"),
            Vehicle(5, "BMW", "BMW AG", "Sedan", 2001, "2002-01-15"),
            Vehicle(6, "Ford", "Ford Motor Company", "Truck", 1999, "1999-11-30"),
            Vehicle(7, "Honda", "Honda Motor Co", "Sedan", 2002, "2003-04-10"),
            Vehicle(8, "Ford", "Ford Motor Company", "Minivan", 1996, "1997-07-22")
        )

        lifecycleScope.launch {
            viewModel.insertAllVehicles(sampleVehicles)
        }
    }

    private fun openVehicleDetails(vehicle: Vehicle) {
        val intent = Intent(this, VehicleDetailActivity::class.java)
        intent.putExtra("brand", vehicle.brand)
        intent.putExtra("manufacturer", vehicle.manufacturer)
        intent.putExtra("type", vehicle.type)
        intent.putExtra("year", vehicle.year)
        intent.putExtra("registrationDate", vehicle.registrationDate)
        startActivity(intent)
    }
}