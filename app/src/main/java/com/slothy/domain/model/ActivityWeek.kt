package com.slothy.domain.model

data class ActivityWeek(
    val startDate: String,
    val endDate: String,
    val days: List<ActivityDay>,
    val totalSteps: Int,
    val totalDistanceKm: Double,
    val totalCalories: Int,
    val averageSteps: Int,
    val bestDay: ActivityDay?
)
