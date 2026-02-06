package com.example.tummocassignment.utils

import java.util.Calendar

object DateUtils {
    fun calculateAge(purchaseYear: Int): String {
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        val currentMonth = Calendar.getInstance().get(Calendar.MONTH) + 1 // 1–12

        val years = currentYear - purchaseYear

        // Assume vehicle purchased mid-year if month not stored
        val months = currentMonth

        return when {
            years <= 0 -> "$months months"
            months == 0 -> "$years years"
            else -> "$years years $months months"
        }
    }

}