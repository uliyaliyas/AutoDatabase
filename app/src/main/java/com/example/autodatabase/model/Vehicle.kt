package com.example.autodatabase.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vehicles")
data class Vehicle(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val brand: String,
    val manufacturer: String,
    val type: String,
    val year: Int,
    val registrationDate: String
)