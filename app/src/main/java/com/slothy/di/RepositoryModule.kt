package com.slothy.di

import com.slothy.data.repository.ActivityRepositoryImpl
import com.slothy.data.repository.GoalRepositoryImpl
import com.slothy.data.repository.UserRepositoryImpl
import com.slothy.domain.repository.ActivityRepository
import com.slothy.domain.repository.GoalRepository
import com.slothy.domain.repository.UserRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindActivityRepository(
        impl: ActivityRepositoryImpl
    ): ActivityRepository

    @Binds
    @Singleton
    abstract fun bindGoalRepository(
        impl: GoalRepositoryImpl
    ): GoalRepository

    @Binds
    @Singleton
    abstract fun bindUserRepository(
        impl: UserRepositoryImpl
    ): UserRepository
}
