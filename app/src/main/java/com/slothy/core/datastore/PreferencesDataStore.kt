package com.slothy.core.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "slothy_preferences")

@Singleton
class PreferencesDataStore @Inject constructor(
    @ApplicationContext private val context: Context
) {

    private val dataStore = context.dataStore

    val CURRENT_STEPS =
        intPreferencesKey("current_steps")

    companion object {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val HAS_GENERATED_DATA = booleanPreferencesKey("has_generated_data")
        val LAST_GENERATED_TARGET = intPreferencesKey("last_generated_target")
        val USER_NAME = stringPreferencesKey("user_name")
        val SHOW_ONBOARDING = booleanPreferencesKey("show_onboarding")
        val STEP_BASE_VALUE = intPreferencesKey("step_base_value")
        val STEP_BASE_DATE = stringPreferencesKey("step_base_date")
    }

    suspend fun setThemeMode(mode: String) {
        dataStore.edit { preferences ->
            preferences[THEME_MODE] = mode
        }
    }

    fun getThemeMode(): Flow<String> {
        return dataStore.data.map { preferences ->
            preferences[THEME_MODE] ?: "system"
        }
    }

    suspend fun setHasGeneratedData(value: Boolean) {
        dataStore.edit { preferences ->
            preferences[HAS_GENERATED_DATA] = value
        }
    }

    fun hasGeneratedData(): Flow<Boolean> {
        return dataStore.data.map { preferences ->
            preferences[HAS_GENERATED_DATA] ?: false
        }
    }

    suspend fun setLastGeneratedTarget(target: Int) {
        dataStore.edit { preferences ->
            preferences[LAST_GENERATED_TARGET] = target
        }
    }

    fun getLastGeneratedTarget(): Flow<Int> {
        return dataStore.data.map { preferences ->
            preferences[LAST_GENERATED_TARGET] ?: 10000
        }
    }

    suspend fun setUserName(name: String) {
        dataStore.edit { preferences ->
            preferences[USER_NAME] = name
        }
    }

    fun getUserName(): Flow<String> {
        return dataStore.data.map { preferences ->
            preferences[USER_NAME] ?: "Walker"
        }
    }

    suspend fun setShowOnboarding(show: Boolean) {
        dataStore.edit { preferences ->
            preferences[SHOW_ONBOARDING] = show
        }
    }

    fun shouldShowOnboarding(): Flow<Boolean> {
        return dataStore.data.map { preferences ->
            preferences[SHOW_ONBOARDING] ?: true
        }
    }

    suspend fun setStepBaseValue(value: Int) {
        dataStore.edit { preferences ->
            preferences[STEP_BASE_VALUE] = value
        }
    }

    fun getStepBaseValue(): Flow<Int> {
        return dataStore.data.map { preferences ->
            preferences[STEP_BASE_VALUE] ?: -1
        }
    }

    suspend fun setStepBaseDate(date: String) {
        dataStore.edit { preferences ->
            preferences[STEP_BASE_DATE] = date
        }
    }

    fun getStepBaseDate(): Flow<String> {
        return dataStore.data.map { preferences ->
            preferences[STEP_BASE_DATE] ?: ""
        }
    }

    suspend fun clearAll() {
        dataStore.edit { preferences ->
            preferences.clear()
        }
    }

    suspend fun setCurrentSteps(value: Int) {
        dataStore.edit { preferences ->
            preferences[CURRENT_STEPS] = value
        }
    }

    fun getCurrentSteps(): Flow<Int> {
        return dataStore.data.map { preferences ->
            preferences[CURRENT_STEPS] ?: 0
        }
    }
}
