package com.slothy.data.repository

import com.slothy.data.mapper.toEntityList
import com.slothy.core.database.dao.ActivityDao
import com.slothy.core.database.entity.ActivityEntity
import com.slothy.data.mapper.calculateCaloriesFromSteps
import com.slothy.data.mapper.calculateDistanceFromSteps
import com.slothy.data.mapper.toDomain
import com.slothy.data.mapper.toDomainList
import com.slothy.data.mapper.toEntity
import com.slothy.domain.model.ActivityDay
import com.slothy.domain.model.ActivityMonth
import com.slothy.domain.model.ActivityWeek
import com.slothy.domain.repository.ActivityRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.WeekFields
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ActivityRepositoryImpl @Inject constructor(
    private val activityDao: ActivityDao
) : ActivityRepository {

    override suspend fun saveActivity(activity: ActivityDay) {
        activityDao.insert(activity.toEntity())
    }

    override suspend fun saveActivities(activities: List<ActivityDay>) {
        activityDao.insertAll(activities.toEntityList())
    }

    override fun getTodayActivity(): Flow<ActivityDay?> = flow {
        val today = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)
        val entity = activityDao.getActivityByDate(today)
        emit(entity?.toDomain())
    }

    override fun getLast7Days(): Flow<List<ActivityDay>> {
        return activityDao.getLast7Days().map { it.toDomainList() }
    }

    override fun getLast30Days(): Flow<List<ActivityDay>> {
        return activityDao.getLast30Days().map { it.toDomainList() }
    }

    override fun getAllActivities(): Flow<List<ActivityDay>> {
        return activityDao.getAllActivities().map { it.toDomainList() }
    }

    override fun getActivitiesInRange(startDate: String, endDate: String): Flow<List<ActivityDay>> {
        return activityDao.getActivitiesInRange(startDate, endDate).map { it.toDomainList() }
    }

    override suspend fun getWeeklyStats(): ActivityWeek {
        val today = LocalDate.now()
        val weekFields = WeekFields.of(Locale.getDefault())
        val startOfWeek = today.with(weekFields.dayOfWeek(), 1)
        val endOfWeek = today.with(weekFields.dayOfWeek(), 7)

        val startStr = startOfWeek.format(DateTimeFormatter.ISO_LOCAL_DATE)
        val endStr = endOfWeek.format(DateTimeFormatter.ISO_LOCAL_DATE)

        val activities = activityDao.getActivitiesInRange(startStr, endStr).first()
        val domainList = activities.toDomainList()

        return ActivityWeek(
            startDate = startStr,
            endDate = endStr,
            days = domainList,
            totalSteps = domainList.sumOf { it.steps },
            totalDistanceKm = domainList.sumOf { it.distanceKm },
            totalCalories = domainList.sumOf { it.calories },
            averageSteps = if (domainList.isNotEmpty()) domainList.sumOf { it.steps } / domainList.size else 0,
            bestDay = domainList.maxByOrNull { it.steps }
        )
    }

    override suspend fun getMonthlyStats(): ActivityMonth {
        val today = LocalDate.now()
        val startOfMonth = today.withDayOfMonth(1)
        val endOfMonth = today.withDayOfMonth(today.lengthOfMonth())

        val startStr = startOfMonth.format(DateTimeFormatter.ISO_LOCAL_DATE)
        val endStr = endOfMonth.format(DateTimeFormatter.ISO_LOCAL_DATE)

        val activities = activityDao.getActivitiesInRange(startStr, endStr).first()
        val domainList = activities.toDomainList()

        val weekFields = WeekFields.of(Locale.getDefault())
        val weeks = domainList.groupBy {
            val date = LocalDate.parse(it.date)
            date.get(weekFields.weekOfMonth())
        }.map { (_, days) ->
            ActivityWeek(
                startDate = days.minByOrNull { it.date }?.date ?: startStr,
                endDate = days.maxByOrNull { it.date }?.date ?: endStr,
                days = days,
                totalSteps = days.sumOf { it.steps },
                totalDistanceKm = days.sumOf { it.distanceKm },
                totalCalories = days.sumOf { it.calories },
                averageSteps = if (days.isNotEmpty()) days.sumOf { it.steps } / days.size else 0,
                bestDay = days.maxByOrNull { it.steps }
            )
        }

        return ActivityMonth(
            month = today.month.toString(),
            year = today.year,
            weeks = weeks,
            totalSteps = domainList.sumOf { it.steps },
            totalDistanceKm = domainList.sumOf { it.distanceKm },
            totalCalories = domainList.sumOf { it.calories },
            averageSteps = if (domainList.isNotEmpty()) domainList.sumOf { it.steps } / domainList.size else 0,
            activeDays = domainList.count { it.steps > 0 }
        )
    }

    override suspend fun clearAllActivities() {
        activityDao.deleteAll()
    }

    override suspend fun hasData(): Boolean {
        return activityDao.getCount() > 0
    }
}
