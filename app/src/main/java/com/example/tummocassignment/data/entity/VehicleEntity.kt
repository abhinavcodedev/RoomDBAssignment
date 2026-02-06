package com.example.tummocassignment.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vehicle_table")
data class VehicleEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val brand: String,
    val model: String,
    val vehicleNumber: String,
    val fuelType: String,
    val yearOfPurchase: Int,
    val ownerName: String

)