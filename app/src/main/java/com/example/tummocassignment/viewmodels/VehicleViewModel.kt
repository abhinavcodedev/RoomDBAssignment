package com.example.tummocassignment.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tummocassignment.data.entity.VehicleEntity
import kotlinx.coroutines.launch
import com.example.tummocassignment.data.repository.VehicleRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest

class VehicleViewModel(private val repository: VehicleRepository) : ViewModel() {

    // HomeFragment will observe this
    val allVehicles = repository.getAllVehicles()
    val totalVehicleCount = repository.getTotalVehicleCount()
    val totalElectricCount = repository.getTotalElectricCount()
    private val selectedBrand = MutableStateFlow<List<String>?>(null)
    private val selectedFuel = MutableStateFlow<List<String>?>(null)


    val filteredVehicles = combine(
        selectedBrand,
        selectedFuel
    ) { brand, fuel ->
        Log.d("FILTER_DEBUG", "Combine triggered | Brands=$brand | Fuels=$fuel")
        Pair(brand, fuel)
    }.flatMapLatest { (brand, fuel) ->
        Log.d("FILTER_DEBUG", "DAO query called | Brands=$brand | Fuels=$fuel")
        when{
            brand.isNullOrEmpty() && fuel.isNullOrEmpty() ->
                repository.getAllVehicles()

            brand.isNullOrEmpty() ->
                repository.getFilteredVehicles(
                    repository.getAllBrands(),
                    fuel!!
                )
            fuel.isNullOrEmpty() ->
                repository.getFilteredVehicles(
                    brand,
                    repository.getAllFuelTypes()
                )
            else -> repository.getFilteredVehicles(brand, fuel)
        }
    }

    fun applyFilter(
        brands: List<String>?,
        fuels: List<String>?
    ) {
        Log.d("FILTER_DEBUG","ViewModel applyFilter | Brands=$brands | Fuels=$fuels")
        selectedBrand.value = brands
        selectedFuel.value = fuels
    }

    fun clearFilter() {
        selectedBrand.value = null
        selectedFuel.value = null
    }

    // AddVehicleFragment will call this
    fun insertVehicle(vehicle: VehicleEntity) {
        viewModelScope.launch {
            repository.insertVehicle(vehicle)
        }
    }

    fun getSelectedBrands(): List<String> =
        selectedBrand.value ?: emptyList()

    fun getSelectedFuels(): List<String> =
        selectedFuel.value ?: emptyList()


}

