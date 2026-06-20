package com.slothy.presentation.screens.goals

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.slothy.domain.repository.ActivityRepository
import com.slothy.domain.repository.GoalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

@HiltViewModel
class GoalsViewModel @Inject constructor(
    private val activityRepository: ActivityRepository,
    private val goalRepository: GoalRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(GoalsUiState())
    val uiState: StateFlow<GoalsUiState> = _uiState.asStateFlow()

    init {
        loadGoals()
    }

    fun loadGoals() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                val goals = goalRepository.getGoals().first()
                val achievements = goalRepository.getAchievements().first()

                val today = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)
                val activities = activityRepository.getAllActivities().first()
                val todaySteps = activities.find { it.date == today }?.steps
                    ?: activities.firstOrNull()?.steps ?: 0

                _uiState.value = GoalsUiState(
                    goals = goals,
                    achievements = achievements,
                    todaySteps = todaySteps,
                    isLoading = false,
                    selectedGoalOption = goals.dailyStepsGoal
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
        }
    }

    fun selectGoal(steps: Int) {
        viewModelScope.launch {
            goalRepository.updateDailyGoal(steps)
            _uiState.value = _uiState.value.copy(selectedGoalOption = steps)
            loadGoals()
        }
    }

    fun updateTodaySteps(steps: Int) {
        _uiState.value = _uiState.value.copy(todaySteps = steps)
    }
}
