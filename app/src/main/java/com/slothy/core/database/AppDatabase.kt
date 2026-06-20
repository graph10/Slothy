package com.slothy.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.slothy.core.database.dao.ActivityDao
import com.slothy.core.database.dao.GoalDao
import com.slothy.core.database.dao.UserDao
import com.slothy.core.database.entity.ActivityEntity
import com.slothy.core.database.entity.GoalEntity
import com.slothy.core.database.entity.UserEntity

@Database(
    entities = [
        ActivityEntity::class,
        GoalEntity::class,
        UserEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun activityDao(): ActivityDao
    abstract fun goalDao(): GoalDao
    abstract fun userDao(): UserDao

    companion object {
        const val DATABASE_NAME = "slothy_database"
    }
}
