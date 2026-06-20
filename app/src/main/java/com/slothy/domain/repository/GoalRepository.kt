package com.slothy.domain.repository

import com.slothy.domain.model.Achievement
import com.slothy.domain.model.UserGoals
import kotlinx.coroutines.flow.Flow

interface GoalRepository {

    fun getGoals(): Flow<UserGoals>

    suspend fun updateDailyGoal(steps: Int)

    suspend fun updateStreak(streak: Int)

    suspend fun incrementGoalsCompleted()

    suspend fun resetGoals()

    suspend fun checkAndUpdateAchievements(todaySteps: Int): List<Achievement>

    fun getAchievements(): Flow<List<Achievement>>

    suspend fun initializeDefaultAchievements()
}
