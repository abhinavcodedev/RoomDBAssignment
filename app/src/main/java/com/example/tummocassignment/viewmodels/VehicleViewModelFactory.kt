package com.example.tummocassignment.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.tummocassignment.data.entity.VehicleEntity
import com.example.tummocassignment.data.repository.VehicleRepository
import kotlinx.coroutines.flow.Flow

class VehicleViewModelFactory(private val repository: VehicleRepository
) : ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(VehicleViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return VehicleViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel")
    }
}