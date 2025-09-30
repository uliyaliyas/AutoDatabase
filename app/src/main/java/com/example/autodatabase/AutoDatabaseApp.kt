package com.example.autodatabase

import android.app.Application
import com.example.autodatabase.data.VehicleDatabase
import com.example.autodatabase.repository.VehicleRepository

class AutoDatabaseApp : Application() {

    private val database by lazy { VehicleDatabase.getInstance(this) }
    val repository by lazy { VehicleRepository(database.vehicleDao()) }
}