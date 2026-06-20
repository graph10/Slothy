package com.slothy.presentation.screens.analytics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.slothy.domain.model.ActivityDay
import com.slothy.domain.repository.ActivityRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class AnalyticsViewModel @Inject constructor(
    private val activityRepository: ActivityRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AnalyticsUiState())
    val uiState: StateFlow<AnalyticsUiState> = _uiState.asStateFlow()

    fun onTabSelected(tab: Int) {
        _uiState.value = _uiState.value.copy(selectedTab = tab)
    }

    fun loadAnalytics() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                val activities = activityRepository.getLast30Days().first()
                val last7Days = activities.take(7)
                val last4Weeks = groupByWeek(activities)
                val dailyData = last7Days.reversed()

                val dailySteps = dailyData.map { it.steps.toFloat() }
                val dailyLabels = dailyData.map { formatDayLabel(it.date) }

                val weeklySteps = last4Weeks.map { it.value.toFloat() }
                val weeklyLabels = last4Weeks.map { "W${it.key}" }

                val monthlySteps = activities.reversed().map { it.steps.toFloat() }
                val monthlyLabels = activities.reversed().map { formatShortDate(it.date) }

                val totalSteps = activities.sumOf { it.steps }
                val averageSteps = if (activities.isNotEmpty()) totalSteps / activities.size else 0
                val bestSteps = activities.maxOfOrNull { it.steps } ?: 0
                val totalDistance = activities.sumOf { it.distanceKm }
                val totalCalories = activities.sumOf { it.calories }

                _uiState.value = AnalyticsUiState(
                    selectedTab = _uiState.value.selectedTab,
                    dailySteps = dailySteps,
                    dailyLabels = dailyLabels,
                    weeklySteps = weeklySteps,
                    weeklyLabels = weeklyLabels,
                    monthlySteps = monthlySteps,
                    monthlyLabels = monthlyLabels,
                    totalSteps = totalSteps,
                    averageSteps = averageSteps,
                    bestSteps = bestSteps,
                    totalDistance = totalDistance,
                    totalCalories = totalCalories,
                    isLoading = false
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
        }
    }

    private fun groupByWeek(activities: List<ActivityDay>): Map<Int, Int> {
        val weekData = mutableMapOf<Int, Int>()
        activities.forEach { activity ->
            try {
                val date = LocalDate.parse(activity.date)
                val weekOfYear = date.get(java.time.temporal.WeekFields.of(Locale.getDefault()).weekOfWeekBasedYear())
                weekData[weekOfYear] = (weekData[weekOfYear] ?: 0) + activity.steps
            } catch (_: Exception) {
                // Skip invalid dates
            }
        }
        return weekData.toSortedMap().toList().takeLast(4).toMap()
    }

    private fun formatDayLabel(dateString: String): String {
        return try {
            val date = LocalDate.parse(dateString)
            date.getDayOfWeek().getDisplayName(TextStyle.SHORT, Locale.getDefault())
        } catch (_: Exception) {
            dateString.takeLast(2)
        }
    }

    private fun formatShortDate(dateString: String): String {
        return try {
            val date = LocalDate.parse(dateString)
            date.format(DateTimeFormatter.ofPattern("MM/dd"))
        } catch (_: Exception) {
            dateString
        }
    }
}
