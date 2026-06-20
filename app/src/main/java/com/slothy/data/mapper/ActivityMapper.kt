package com.slothy.data.mapper

import com.slothy.core.database.entity.ActivityEntity
import com.slothy.domain.model.ActivityDay
import java.time.LocalDate
import java.time.format.DateTimeFormatter

fun ActivityEntity.toDomain(): ActivityDay = ActivityDay(
    date = this.date,
    steps = this.steps,
    distanceKm = this.distanceKm,
    calories = this.calories,
    isGoalReached = this.isGoalReached
)

fun ActivityDay.toEntity(): ActivityEntity = ActivityEntity(
    date = this.date,
    steps = this.steps,
    distanceKm = this.distanceKm,
    calories = this.calories,
    isGoalReached = this.isGoalReached
)

fun List<ActivityEntity>.toDomainList(): List<ActivityDay> = this.map { it.toDomain() }

fun List<ActivityDay>.toEntityList(): List<ActivityEntity> =
    this.map { it.toEntity() }

fun calculateDistanceFromSteps(steps: Int): Double {
    return steps * 0.000762
}

fun calculateCaloriesFromSteps(steps: Int): Int {
    return (steps * 0.045).toInt()
}

fun generateDate(daysAgo: Int = 0): String {
    val date = LocalDate.now().minusDays(daysAgo.toLong())
    return date.format(DateTimeFormatter.ISO_LOCAL_DATE)
}

fun formatDateForDisplay(dateString: String): String {
    return try {
        val date = LocalDate.parse(dateString)
        val today = LocalDate.now()
        when {
            date == today -> "Today"
            date == today.minusDays(1) -> "Yesterday"
            else -> date.format(DateTimeFormatter.ofPattern("EEE, MMM d"))
        }
    } catch (_: Exception) {
        dateString
    }
}
