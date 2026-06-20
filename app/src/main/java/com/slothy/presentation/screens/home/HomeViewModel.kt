package com.slothy.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.slothy.core.datastore.PreferencesDataStore
import com.slothy.domain.model.ActivityDay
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
import com.slothy.domain.repository.StepCounterRepository


@HiltViewModel
class HomeViewModel @Inject constructor(
    private val activityRepository: ActivityRepository,
    private val goalRepository: GoalRepository,
    private val preferencesDataStore: PreferencesDataStore,
    private val stepCounterRepository: StepCounterRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val motivationalMessages = listOf(
        "Every step counts! You're amazing!",
        "Keep that energy up! You're on fire!",
        "Small steps lead to big changes!",
        "You're crushing it today!",
        "One step at a time! Keep going!",
        "Walk your way to a healthier you!",
        "You're doing great! Keep it up!",
        "Today's effort is tomorrow's result!"
    )

    init {
        stepCounterRepository.startTracking()
	
	    observeSteps()	

        loadHomeData()
    }

    private fun observeSteps() {
        viewModelScope.launch {

            stepCounterRepository.steps.collect { steps ->

                val goals = goalRepository.getGoals().first()

                val distance = steps * 0.0008
                val calories = (steps * 0.04).toInt()

                val progress =
                    (steps.toFloat() / goals.dailyStepsGoal.toFloat())
                        .coerceIn(0f, 1f)

                _uiState.value = _uiState.value.copy(
                    steps = steps,
                    distanceKm = distance,
                    calories = calories,
                    progress = progress,
                    goalSteps = goals.dailyStepsGoal
                )

                saveTodayActivity(
                    steps,
                    distance,
                    calories,
                    goals.dailyStepsGoal
                )
            }
        }
    }

    private suspend fun saveTodayActivity(
        steps: Int,
        distance: Double,
        calories: Int,
        goal: Int
    ) {

        val today =
            LocalDate.now()
                .format(DateTimeFormatter.ISO_LOCAL_DATE)

        activityRepository.saveActivity(
            ActivityDay(
                date = today,
                steps = steps,
                distanceKm = distance,
                calories = calories,
                isGoalReached = steps >= goal
            )
        )
    }

    fun loadHomeData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                val hasGenerated = preferencesDataStore.hasGeneratedData().first()
                val goals = goalRepository.getGoals().first()

                val today = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)
                val todayActivity = activityRepository.getAllActivities().first()
                    .find { it.date == today }

                if (todayActivity != null) {
                    val progress = (todayActivity.steps.toFloat() / goals.dailyStepsGoal.toFloat())
                        .coerceIn(0f, 1f)

                    _uiState.value = HomeUiState(
                        steps = todayActivity.steps,
                        distanceKm = todayActivity.distanceKm,
                        calories = todayActivity.calories,
                        goalSteps = goals.dailyStepsGoal,
                        progress = progress,
                        streak = goals.currentStreak,
                        motivationalMessage = motivationalMessages.random(),
                        isLoading = false,
                        hasGeneratedData = hasGenerated
                    )
                } else {
                    val last7Days = activityRepository.getLast7Days().first()
                    val latestSteps = last7Days.firstOrNull()?.steps ?: 0
                    val latestDistance = last7Days.firstOrNull()?.distanceKm ?: 0.0
                    val latestCalories = last7Days.firstOrNull()?.calories ?: 0
                    val progress = (latestSteps.toFloat() / goals.dailyStepsGoal.toFloat())
                        .coerceIn(0f, 1f)

                    _uiState.value = HomeUiState(
                        steps = latestSteps,
                        distanceKm = latestDistance,
                        calories = latestCalories,
                        goalSteps = goals.dailyStepsGoal,
                        progress = progress,
                        streak = goals.currentStreak,
                        motivationalMessage = motivationalMessages.random(),
                        isLoading = false,
                        hasGeneratedData = hasGenerated
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    motivationalMessage = motivationalMessages.random()
                )
            }
        }
    }

    override fun onCleared() {
        super.onCleared()

        stepCounterRepository.stopTracking()
    }
}
