package dev.jmbishop.usad.features.notification.data.scheduler

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import dev.jmbishop.usad.features.notification.data.worker.MaintenanceReminderWorker
import java.time.Duration
import java.time.ZonedDateTime
import java.util.concurrent.TimeUnit

object MaintenanceReminderScheduler {
    private const val UNIQUE_WORK_NAME = "maintenance_reminder_8am"

    fun scheduleDaily8Am(context: Context) {
        val delayMillis = calculateDelayUntilNext8Am()

        val request = PeriodicWorkRequestBuilder<MaintenanceReminderWorker>(
            1,
            TimeUnit.DAYS
        )
            .setInitialDelay(delayMillis, TimeUnit.MILLISECONDS)
            .build()

        WorkManager.getInstance(context)
            .enqueueUniquePeriodicWork(
                UNIQUE_WORK_NAME,
                ExistingPeriodicWorkPolicy.UPDATE,
                request
            )
    }

    private fun calculateDelayUntilNext8Am(
        now: ZonedDateTime = ZonedDateTime.now()
    ): Long {
        val today8Am = now
            .withHour(8)
            .withMinute(0)
            .withSecond(0)
            .withNano(0)

        val nextRun = if (now.isBefore(today8Am)) {
            today8Am
        } else {
            today8Am.plusDays(1)
        }

        return Duration.between(now, nextRun).toMillis()
    }
}
