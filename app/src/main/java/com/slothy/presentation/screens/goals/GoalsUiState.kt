package com.slothy.presentation.screens.goals

import com.slothy.domain.model.Achievement
import com.slothy.domain.model.UserGoals

data class GoalsUiState(
    val goals: UserGoals = UserGoals.DEFAULT,
    val achievements: List<Achievement> = emptyList(),
    val todaySteps: Int = 0,
    val isLoading: Boolean = true,
    val selectedGoalOption: Int = 10000
)
