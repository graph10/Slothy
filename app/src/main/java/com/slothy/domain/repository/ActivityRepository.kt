package com.slothy.domain.repository

import com.slothy.domain.model.ActivityDay
import com.slothy.domain.model.ActivityWeek
import com.slothy.domain.model.ActivityMonth
import kotlinx.coroutines.flow.Flow

interface ActivityRepository {

    suspend fun saveActivity(activity: ActivityDay)

    suspend fun saveActivities(activities: List<ActivityDay>)

    fun getTodayActivity(): Flow<ActivityDay?>

    fun getLast7Days(): Flow<List<ActivityDay>>

    fun getLast30Days(): Flow<List<ActivityDay>>

    fun getAllActivities(): Flow<List<ActivityDay>>

    fun getActivitiesInRange(startDate: String, endDate: String): Flow<List<ActivityDay>>

    suspend fun getWeeklyStats(): ActivityWeek

    suspend fun getMonthlyStats(): ActivityMonth

    suspend fun clearAllActivities()

    suspend fun hasData(): Boolean
}
