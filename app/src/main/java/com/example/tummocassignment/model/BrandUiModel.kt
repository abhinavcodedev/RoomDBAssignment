package com.example.tummocassignment.model

data class BrandUiModel(
    val name: String,
    val logoRes: Int? = null,
    var isSelected: Boolean = false
)