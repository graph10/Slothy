package com.slothy.data.repository

import com.slothy.core.datastore.PreferencesDataStore
import com.slothy.domain.model.ActivityDay
import com.slothy.domain.repository.ActivityRepository

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import android.content.Intent
import android.os.Build
import com.slothy.service.StepForegroundService
import java.time.LocalDate
import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import com.slothy.domain.repository.StepCounterRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.sqrt

@Singleton
class StepCounterRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val preferencesDataStore: PreferencesDataStore,
    private val activityRepository: ActivityRepository
) : StepCounterRepository, SensorEventListener {

    private val sensorManager =
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager

    private val accelerometer =
        sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

    private val _steps = MutableStateFlow(0)
    override val steps: StateFlow<Int> = _steps

    private val scope = CoroutineScope(Dispatchers.IO)

    private var lastStepTime = 0L

    override fun startTracking() {

        val serviceIntent =
            Intent(
                context,
                StepForegroundService::class.java
            )

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.startForegroundService(serviceIntent)
        } else {
            context.startService(serviceIntent)
        }

        scope.launch {

            val savedSteps =
                preferencesDataStore
                    .getCurrentSteps()
                    .first()

            _steps.value = savedSteps

            val distance =
                _steps.value * 0.0008

            val calories =
                (_steps.value * 0.04).toInt()

            val notificationIntent =
                Intent(
                    context,
                    StepForegroundService::class.java
                ).apply {

                    putExtra(
                        StepForegroundService.EXTRA_STEPS,
                        _steps.value
                    )

                    putExtra(
                        StepForegroundService.EXTRA_DISTANCE,
                        distance
                    )

                    putExtra(
                        StepForegroundService.EXTRA_CALORIES,
                        calories
                    )
                }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(notificationIntent)
            } else {
                context.startService(notificationIntent)
            }
        }

        if (accelerometer == null) {
            android.util.Log.e("SLOTHY", "ACCELEROMETER NOT FOUND")
            return
        }

        val registered = sensorManager.registerListener(
            this,
            accelerometer,
            SensorManager.SENSOR_DELAY_GAME
        )

        android.util.Log.d(
            "SLOTHY",
            "ACCELEROMETER REGISTERED = $registered"
        )
    }

    override fun stopTracking() {
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent?) {

        event ?: return

        val x = event.values[0]
        val y = event.values[1]
        val z = event.values[2]

        val magnitude =
            sqrt(
                (x * x + y * y + z * z).toDouble()
            )

        val currentTime = System.currentTimeMillis()

        if (
            magnitude > 12.0 &&
            currentTime - lastStepTime > 350
        ) {

            lastStepTime = currentTime

            _steps.value += 1

            val distance =
                _steps.value * 0.0008

            val calories =
                (_steps.value * 0.04).toInt()

            val notificationIntent =
                Intent(
                    context,
                    StepForegroundService::class.java
                ).apply {

                    putExtra(
                        StepForegroundService.EXTRA_STEPS,
                        _steps.value
                    )

                    putExtra(
                        StepForegroundService.EXTRA_DISTANCE,
                        distance
                    )

                    putExtra(
                        StepForegroundService.EXTRA_CALORIES,
                        calories
                    )
                }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(
                    notificationIntent
                )
            } else {
                context.startService(
                    notificationIntent
                )
            }

            scope.launch {

                val today =
                    LocalDate.now().toString()

                activityRepository.saveActivity(
                    ActivityDay(
                        date = today,
                        steps = _steps.value,
                        distanceKm = _steps.value * 0.0008,
                        calories = (_steps.value * 0.04).toInt(),
                        isGoalReached = false
                    )
                )
            }

            scope.launch {
                preferencesDataStore.setCurrentSteps(
                    _steps.value
                )
            }

            android.util.Log.d(
                "SLOTHY",
                "STEP DETECTED: ${_steps.value}"
            )
        }
    }

    override fun onAccuracyChanged(
        sensor: Sensor?,
        accuracy: Int
    ) {}
}
