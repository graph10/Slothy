package com.slothy.presentation.screens.settings

import com.slothy.core.common.onSuccess
import com.slothy.core.common.onError
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.slothy.core.datastore.PreferencesDataStore
import com.slothy.data.mapper.calculateCaloriesFromSteps
import com.slothy.data.mapper.calculateDistanceFromSteps
import com.slothy.domain.model.ActivityDay
import com.slothy.domain.model.UserProfile
import com.slothy.domain.repository.ActivityRepository
import com.slothy.domain.repository.GoalRepository
import com.slothy.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Random
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val activityRepository: ActivityRepository,
    private val goalRepository: GoalRepository,
    private val userRepository: UserRepository,
    private val preferencesDataStore: PreferencesDataStore
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        loadSettings()
    }

    fun loadSettings() {
        viewModelScope.launch {
            val themeMode = preferencesDataStore.getThemeMode().first()
            val lastTarget = preferencesDataStore.getLastGeneratedTarget().first()
            val userName = preferencesDataStore.getUserName().first()

            _uiState.value = _uiState.value.copy(
                themeMode = themeMode,
                targetSteps = lastTarget.toString(),
                userName = userName,
                isLoading = false
            )

            // Load user profile from API
            loadUserProfile()
        }
    }

    fun loadUserProfile() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            val result = userRepository.syncUser(1)

            result
                .onSuccess { user ->
                    _uiState.value = _uiState.value.copy(
                        userProfile = user,
                        isLoading = false
                    )
                }
                .onError {
                    val localUser = userRepository
                        .getLocalUser()
                        .first()

                    _uiState.value = _uiState.value.copy(
                        userProfile = localUser,
                        isLoading = false
                    )
                }
        }
    }

    fun onTargetStepsChanged(value: String) {
        _uiState.value = _uiState.value.copy(targetSteps = value.filter { it.isDigit() })
    }

    fun onUserNameChanged(value: String) {
        _uiState.value = _uiState.value.copy(userName = value)
    }

    fun saveUserName() {
        viewModelScope.launch {
            preferencesDataStore.setUserName(_uiState.value.userName)
            showSuccess("Profile updated!")
        }
    }

    fun generateActivityData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isGenerating = true)

            try {
                val targetSteps = _uiState.value.targetSteps.toIntOrNull() ?: 10000
                val activities = generateRealisticData(targetSteps)

                activityRepository.saveActivities(activities)
                preferencesDataStore.setHasGeneratedData(true)
                preferencesDataStore.setLastGeneratedTarget(targetSteps)

                // Initialize goals if needed
                goalRepository.initializeDefaultAchievements()

                _uiState.value = _uiState.value.copy(
                    isGenerating = false,
                    showSuccessMessage = true,
                    successMessage = "Activity data generated successfully!"
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isGenerating = false,
                    showSuccessMessage = true,
                    successMessage = "Error: ${e.localizedMessage}"
                )
            }
        }
    }

    fun clearAllData() {
        viewModelScope.launch {
            activityRepository.clearAllActivities()
            goalRepository.resetGoals()
            preferencesDataStore.setHasGeneratedData(false)
            _uiState.value = _uiState.value.copy(
                showClearConfirmDialog = false,
                showSuccessMessage = true,
                successMessage = "All data cleared!"
            )
        }
    }

    fun setThemeMode(mode: String) {
        viewModelScope.launch {
            preferencesDataStore.setThemeMode(mode)
            _uiState.value = _uiState.value.copy(themeMode = mode)
        }
    }

    fun showClearDialog() {
        _uiState.value = _uiState.value.copy(showClearConfirmDialog = true)
    }

    fun dismissClearDialog() {
        _uiState.value = _uiState.value.copy(showClearConfirmDialog = false)
    }

    fun dismissSuccessMessage() {
        _uiState.value = _uiState.value.copy(showSuccessMessage = false)
    }

    private fun showSuccess(message: String) {
        _uiState.value = _uiState.value.copy(
            showSuccessMessage = true,
            successMessage = message
        )
    }

    private fun generateRealisticData(targetSteps: Int): List<ActivityDay> {
        val random = Random()
        val activities = mutableListOf<ActivityDay>()
        val today = LocalDate.now()

        for (i in 30 downTo 0) {
            val date = today.minusDays(i.toLong())
            val dayOfWeek = date.dayOfWeek.value

            // Create realistic fluctuations
            val baseFluctuation = (random.nextGaussian() * targetSteps * 0.12).toInt()
            val weekendReduction = if (dayOfWeek >= 6) -targetSteps / 5 else 0
            val trendFactor = (30 - i) * (targetSteps / 100)

            val steps = (targetSteps + baseFluctuation + weekendReduction + trendFactor / 10)
                .coerceIn((targetSteps * 0.4).toInt(), (targetSteps * 1.3).toInt())
                .coerceAtLeast(2000)

            val distanceKm = calculateDistanceFromSteps(steps)
            val calories = calculateCaloriesFromSteps(steps)

            activities.add(
                ActivityDay(
                    date = date.format(DateTimeFormatter.ISO_LOCAL_DATE),
                    steps = steps,
                    distanceKm = distanceKm,
                    calories = calories,
                    isGoalReached = steps >= targetSteps
                )
            )
        }

        return activities
    }
}
