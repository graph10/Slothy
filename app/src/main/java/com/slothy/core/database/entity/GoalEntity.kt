package com.slothy.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "goals")
data class GoalEntity(
    @PrimaryKey
    val id: Int = 1,
    val dailyStepsGoal: Int = 10000,
    val weeklyStepsGoal: Int = 70000,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val totalGoalsCompleted: Int = 0,
    val lastUpdated: Long = System.currentTimeMillis()
)
