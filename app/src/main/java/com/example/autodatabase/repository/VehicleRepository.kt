package com.example.autodatabase.repository

import com.example.autodatabase.data.VehicleDao
import com.example.autodatabase.model.Vehicle
import kotlinx.coroutines.flow.Flow

class VehicleRepository(private val vehicleDao: VehicleDao) {

    fun getFordVehiclesBefore2000(): Flow<List<Vehicle>> = vehicleDao.getFordVehiclesBefore2000()

    fun getAllVehicles(): Flow<List<Vehicle>> = vehicleDao.getAllVehicles()

    suspend fun insertVehicle(vehicle: Vehicle) = vehicleDao.insertVehicle(vehicle)

    suspend fun insertAllVehicles(vehicles: List<Vehicle>) = vehicleDao.insertAllVehicles(vehicles)

    suspend fun deleteVehicle(vehicle: Vehicle) = vehicleDao.deleteVehicle(vehicle)

    suspend fun deleteAllVehicles() = vehicleDao.deleteAllVehicles()
}