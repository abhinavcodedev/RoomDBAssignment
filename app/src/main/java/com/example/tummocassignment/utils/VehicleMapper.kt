package com.example.tummocassignment.utils

import com.example.tummocassignment.data.entity.VehicleEntity
import com.example.tummocassignment.model.VehicleUiModel

fun VehicleEntity.toUiModel(): VehicleUiModel {
    return VehicleUiModel(
        model = this.model,
        brand = this.brand,
        vehicleNumber = this.vehicleNumber,
        fuelType = this.fuelType,
        year = this.yearOfPurchase,
        age = DateUtils.calculateAge(this.yearOfPurchase)
    )
}
