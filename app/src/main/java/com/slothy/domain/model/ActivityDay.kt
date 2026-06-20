package com.slothy.domain.model

data class ActivityDay(
    val date: String,
    val steps: Int,
    val distanceKm: Double,
    val calories: Int,
    val isGoalReached: Boolean
)
