package com.slothy.core.database.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "activities",
    indices = [Index(value = ["date"], unique = true)]
)
data class ActivityEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val date: String,
    val steps: Int,
    val distanceKm: Double,
    val calories: Int,
    val isGoalReached: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)
