package com.slothy.data.repository

import com.slothy.core.database.dao.GoalDao
import com.slothy.core.database.entity.GoalEntity
import com.slothy.domain.model.Achievement
import com.slothy.domain.model.AchievementType
import com.slothy.domain.model.UserGoals
import com.slothy.domain.repository.GoalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GoalRepositoryImpl @Inject constructor(
    private val goalDao: GoalDao
) : GoalRepository {

    override fun getGoals(): Flow<UserGoals> {
        return goalDao.getGoal().map { entity ->
            entity?.let {
                UserGoals(
                    dailyStepsGoal = it.dailyStepsGoal,
                    weeklyStepsGoal = it.weeklyStepsGoal,
                    currentStreak = it.currentStreak,
                    longestStreak = it.longestStreak,
                    totalGoalsCompleted = it.totalGoalsCompleted
                )
            } ?: UserGoals.DEFAULT
        }
    }

    override suspend fun updateDailyGoal(steps: Int) {
        ensureGoalExists()
        goalDao.updateDailyGoal(steps)
    }

    override suspend fun updateStreak(streak: Int) {
        ensureGoalExists()
        goalDao.updateStreak(streak)
        val current = goalDao.getGoalSync()
        if (current != null && streak > current.longestStreak) {
            goalDao.updateLongestStreak(streak)
        }
    }

    override suspend fun incrementGoalsCompleted() {
        ensureGoalExists()
        goalDao.incrementGoalsCompleted()
    }

    override suspend fun resetGoals() {
        goalDao.insert(GoalEntity())
    }

    override suspend fun checkAndUpdateAchievements(todaySteps: Int): List<Achievement> {
        val newAchievements = mutableListOf<Achievement>()

        AchievementType.entries.forEach { type ->
            val progress = when (type) {
                AchievementType.FIRST_STEPS -> minOf(todaySteps, type.maxProgress)
                AchievementType.DAILY_WALKER -> minOf(todaySteps, type.maxProgress)
                AchievementType.ACTIVE_WALKER -> minOf(todaySteps, type.maxProgress)
                AchievementType.FITNESS_ENTHUSIAST -> minOf(todaySteps, type.maxProgress)
                AchievementType.CHAMPION_WALKER -> minOf(todaySteps, type.maxProgress)
                else -> 0
            }

            val isUnlocked = progress >= type.maxProgress

            newAchievements.add(
                Achievement(
                    id = type.ordinal,
                    title = type.title,
                    description = type.description,
                    icon = type.name.lowercase(),
                    isUnlocked = isUnlocked,
                    progress = minOf(progress, type.maxProgress),
                    maxProgress = type.maxProgress
                )
            )
        }

        return newAchievements
    }

    override fun getAchievements(): Flow<List<Achievement>> {
        return goalDao.getGoal().map { entity ->
            generateAchievements(entity?.totalGoalsCompleted ?: 0)
        }
    }

    override suspend fun initializeDefaultAchievements() {
        ensureGoalExists()
    }

    private suspend fun ensureGoalExists() {
        val current = goalDao.getGoalSync()
        if (current == null) {
            goalDao.insert(GoalEntity())
        }
    }

    private fun generateAchievements(goalsCompleted: Int): List<Achievement> {
        return AchievementType.entries.map { type ->
            val isUnlocked = when (type) {
                AchievementType.GOAL_CRUSHER -> goalsCompleted >= 10
                AchievementType.WEEKLY_WARRIOR -> goalsCompleted >= 7
                else -> goalsCompleted > 0 && type.maxProgress <= goalsCompleted * 1000
            }

            Achievement(
                id = type.ordinal,
                title = type.title,
                description = type.description,
                icon = type.name.lowercase(),
                isUnlocked = isUnlocked,
                progress = if (isUnlocked) type.maxProgress else minOf(goalsCompleted, type.maxProgress),
                maxProgress = type.maxProgress
            )
        }
    }
}
