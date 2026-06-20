package com.slothy.domain.model

data class UserGoals(
    val dailyStepsGoal: Int,
    val weeklyStepsGoal: Int,
    val currentStreak: Int,
    val longestStreak: Int,
    val totalGoalsCompleted: Int
) {
    companion object {
        val DEFAULT = UserGoals(
            dailyStepsGoal = 10000,
            weeklyStepsGoal = 70000,
            currentStreak = 0,
            longestStreak = 0,
            totalGoalsCompleted = 0
        )
    }
}
