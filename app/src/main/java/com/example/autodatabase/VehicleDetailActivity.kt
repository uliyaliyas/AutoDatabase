package com.example.autodatabase

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.widget.Toolbar

class VehicleDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vehicle_detail)

        setupToolbar()
        displayVehicleDetails()
    }

    private fun displayVehicleDetails() {
        val brand = intent.getStringExtra("brand") ?: ""
        val manufacturer = intent.getStringExtra("manufacturer") ?: ""
        val type = intent.getStringExtra("type") ?: ""
        val year = intent.getIntExtra("year", 0)
        val registrationDate = intent.getStringExtra("registrationDate") ?: ""

        findViewById<TextView>(R.id.tvBrandDetail).text = brand
        findViewById<TextView>(R.id.tvManufacturerDetail).text = manufacturer
        findViewById<TextView>(R.id.tvTypeDetail).text = type
        findViewById<TextView>(R.id.tvYearDetail).text = year.toString()
        findViewById<TextView>(R.id.tvRegistrationDateDetail).text = registrationDate
    }

    private fun setupToolbar() {
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        supportActionBar?.title = "Детали автомобиля"
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}