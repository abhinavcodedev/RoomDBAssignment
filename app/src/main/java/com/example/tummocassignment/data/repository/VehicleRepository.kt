package com.example.tummocassignment.data.repository

import com.example.tummocassignment.data.dao.VehicleDao
import com.example.tummocassignment.data.entity.VehicleEntity
import com.example.tummocassignment.domain.VehicleConstants
import kotlinx.coroutines.flow.Flow

class VehicleRepository(private val dao: VehicleDao) {
    suspend fun insertVehicle(vehicle: VehicleEntity) {
        dao.insertVehicle(vehicle)
    }

    fun getAllVehicles(): Flow<List<VehicleEntity>> {
        return dao.getAllVehicles()
    }

    fun getTotalVehicleCount(): Flow<Int> = dao.getTotalVehicleCount()

    fun getTotalElectricCount(): Flow<Int> = dao.getTotalElectricCount()
    fun getFilteredVehicles(
        brand: List<String>?,
        fuelType: List<String>?
    ): Flow<List<VehicleEntity>> {
        return dao.getFilteredVehicles(brand, fuelType)
    }

    fun getAllBrands(): List<String> = VehicleConstants.BRANDS
    fun getAllFuelTypes(): List<String> = VehicleConstants.FUEL_TYPES


}