package com.slothy.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.slothy.R

class StepForegroundService : Service() {

    companion object {

        const val CHANNEL_ID = "step_counter_channel"
        const val NOTIFICATION_ID = 1001

        const val EXTRA_STEPS = "steps"
        const val EXTRA_DISTANCE = "distance"
        const val EXTRA_CALORIES = "calories"
    }

    override fun onCreate() {
        super.onCreate()

        createChannel()

	android.util.Log.d(
            "SLOTHY",
            "FOREGROUND SERVICE CREATED"
	)

        startForeground(
            NOTIFICATION_ID,
            createNotification(
                0,
                0.0,
                0
            )
        )
    }

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int
    ): Int {

	android.util.Log.d(
 	    "SLOTHY",
            "FOREGROUND SERVICE STARTED"
	)

        val steps =
            intent?.getIntExtra(
                EXTRA_STEPS,
                0
            ) ?: 0

        val distance =
            intent?.getDoubleExtra(
                EXTRA_DISTANCE,
                0.0
            ) ?: 0.0

        val calories =
            intent?.getIntExtra(
                EXTRA_CALORIES,
                0
            ) ?: 0

        val manager =
            getSystemService(
                NotificationManager::class.java
            )

        manager.notify(
            NOTIFICATION_ID,
            createNotification(
                steps,
                distance,
                calories
            )
        )

        return START_STICKY
    }

    private fun createNotification(
        steps: Int,
        distance: Double,
        calories: Int
    ): Notification {

        return NotificationCompat.Builder(
            this,
            CHANNEL_ID
        )
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle("🏃 Slothy")
            .setContentText("$steps шагов сегодня")
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText(
                        """
                        🚶 Шаги: $steps
                        📏 Дистанция: ${"%.2f".format(distance)} км
                        🔥 Калории: $calories ккал
                        """.trimIndent()
                    )
            )
            .setOngoing(true)
            .setOnlyAlertOnce(true)
    }

    private fun createChannel() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            val channel =
                NotificationChannel(
                    CHANNEL_ID,
                    "Step Counter",
                    NotificationManager.IMPORTANCE_LOW
                )

            val manager =
                getSystemService(
                    NotificationManager::class.java
                )

            manager.createNotificationChannel(channel)
        }
    }

    override fun onBind(
        intent: Intent?
    ): IBinder? = null
}
