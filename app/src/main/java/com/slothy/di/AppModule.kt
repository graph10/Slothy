package com.slothy.di

import com.slothy.domain.repository.ActivityRepository
import android.content.Context
import com.slothy.core.datastore.PreferencesDataStore
import com.slothy.data.repository.StepCounterRepositoryImpl
import com.slothy.domain.repository.StepCounterRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providePreferencesDataStore(
        @ApplicationContext context: Context
    ): PreferencesDataStore {
        return PreferencesDataStore(context)
    }

    @Provides
    @Singleton
    fun provideStepCounterRepository(
        @ApplicationContext context: Context,
        preferencesDataStore: PreferencesDataStore,
        activityRepository: ActivityRepository
    ): StepCounterRepository {

        return StepCounterRepositoryImpl(
            context,
            preferencesDataStore,
            activityRepository
        )
    }
}
