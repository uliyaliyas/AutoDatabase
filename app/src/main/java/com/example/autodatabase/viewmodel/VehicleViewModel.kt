package com.example.autodatabase.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.autodatabase.model.Vehicle
import com.example.autodatabase.repository.VehicleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class VehicleViewModel(private val repository: VehicleRepository) : ViewModel() {

    val fordVehiclesBefore2000: Flow<List<Vehicle>> = repository.getFordVehiclesBefore2000()

    fun insertVehicle(vehicle: Vehicle) = viewModelScope.launch {
        repository.insertVehicle(vehicle)
    }

    fun insertAllVehicles(vehicles: List<Vehicle>) = viewModelScope.launch {
        repository.insertAllVehicles(vehicles)
    }

    fun deleteVehicle(vehicle: Vehicle) = viewModelScope.launch {
        repository.deleteVehicle(vehicle)
    }

    fun deleteAllVehicles() = viewModelScope.launch {
        repository.deleteAllVehicles()
    }
}