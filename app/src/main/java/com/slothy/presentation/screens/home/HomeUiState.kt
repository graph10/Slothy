package com.slothy.presentation.screens.home

data class HomeUiState(
    val steps: Int = 0,
    val distanceKm: Double = 0.0,
    val calories: Int = 0,
    val goalSteps: Int = 10000,
    val progress: Float = 0f,
    val streak: Int = 0,
    val motivationalMessage: String = "",
    val isLoading: Boolean = true,
    val hasGeneratedData: Boolean = false
)
