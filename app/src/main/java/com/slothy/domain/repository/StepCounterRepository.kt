package com.slothy.domain.repository

import kotlinx.coroutines.flow.StateFlow

interface StepCounterRepository {
    val steps: StateFlow<Int>

    fun startTracking()
    fun stopTracking()
}
