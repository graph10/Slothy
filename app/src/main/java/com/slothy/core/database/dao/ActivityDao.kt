package com.slothy.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.slothy.core.database.entity.ActivityEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ActivityDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(activity: ActivityEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(activities: List<ActivityEntity>)

    @Query("SELECT * FROM activities ORDER BY date DESC")
    fun getAllActivities(): Flow<List<ActivityEntity>>

    @Query("SELECT * FROM activities WHERE date = :date LIMIT 1")
    suspend fun getActivityByDate(date: String): ActivityEntity?

    @Query("SELECT * FROM activities ORDER BY date DESC LIMIT :limit")
    fun getRecentActivities(limit: Int): Flow<List<ActivityEntity>>

    @Query("SELECT * FROM activities WHERE date >= :startDate AND date <= :endDate ORDER BY date ASC")
    fun getActivitiesInRange(startDate: String, endDate: String): Flow<List<ActivityEntity>>

    @Query("SELECT * FROM activities ORDER BY date DESC LIMIT 7")
    fun getLast7Days(): Flow<List<ActivityEntity>>

    @Query("SELECT * FROM activities ORDER BY date DESC LIMIT 30")
    fun getLast30Days(): Flow<List<ActivityEntity>>

    @Query("SELECT SUM(steps) FROM activities WHERE date >= :startDate AND date <= :endDate")
    suspend fun getTotalStepsInRange(startDate: String, endDate: String): Int?

    @Query("SELECT SUM(calories) FROM activities WHERE date >= :startDate AND date <= :endDate")
    suspend fun getTotalCaloriesInRange(startDate: String, endDate: String): Int?

    @Query("SELECT SUM(distanceKm) FROM activities WHERE date >= :startDate AND date <= :endDate")
    suspend fun getTotalDistanceInRange(startDate: String, endDate: String): Double?

    @Query("SELECT COUNT(*) FROM activities WHERE isGoalReached = 1 AND date >= :startDate AND date <= :endDate")
    suspend fun getGoalReachedCountInRange(startDate: String, endDate: String): Int?

    @Query("DELETE FROM activities")
    suspend fun deleteAll()

    @Query("SELECT COUNT(*) FROM activities")
    suspend fun getCount(): Int
}
