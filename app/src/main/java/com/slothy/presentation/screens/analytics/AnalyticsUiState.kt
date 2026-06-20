package com.slothy.presentation.screens.analytics

data class AnalyticsUiState(
    val selectedTab: Int = 0,
    val dailySteps: List<Float> = emptyList(),
    val dailyLabels: List<String> = emptyList(),
    val weeklySteps: List<Float> = emptyList(),
    val weeklyLabels: List<String> = emptyList(),
    val monthlySteps: List<Float> = emptyList(),
    val monthlyLabels: List<String> = emptyList(),
    val totalSteps: Int = 0,
    val averageSteps: Int = 0,
    val bestSteps: Int = 0,
    val totalDistance: Double = 0.0,
    val totalCalories: Int = 0,
    val isLoading: Boolean = true
)
