package com.slothy.domain.model

data class ActivityMonth(
    val month: String,
    val year: Int,
    val weeks: List<ActivityWeek>,
    val totalSteps: Int,
    val totalDistanceKm: Double,
    val totalCalories: Int,
    val averageSteps: Int,
    val activeDays: Int
)
