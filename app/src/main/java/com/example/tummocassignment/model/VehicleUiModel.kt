package com.example.tummocassignment.model

data class VehicleUiModel(
    val model: String,
    val brand: String,
    val vehicleNumber: String,
    val fuelType: String,
    val year: Int,
    val age: String // e.g. "7 years 6 months"
)
