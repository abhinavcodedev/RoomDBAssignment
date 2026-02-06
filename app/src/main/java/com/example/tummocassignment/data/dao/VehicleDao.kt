package com.example.tummocassignment.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.tummocassignment.data.entity.VehicleEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface  VehicleDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVehicle(vehicle: VehicleEntity)

    @Query("SELECT * FROM vehicle_table ORDER BY id DESC")
    fun getAllVehicles(): Flow<List<VehicleEntity>>

    @Query("SELECT COUNT(*) FROM vehicle_table")
    fun getTotalVehicleCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM vehicle_table WHERE fuelType = 'Electric'")
    fun getTotalElectricCount(): Flow<Int>

    @Query("""SELECT * FROM vehicle_table WHERE brand IN (:brands) AND fuelType IN (:fuels) ORDER BY id DESC """)
    fun getFilteredVehicles(
        brands: List<String>?,
        fuels: List<String>?
    ): Flow<List<VehicleEntity>>
}