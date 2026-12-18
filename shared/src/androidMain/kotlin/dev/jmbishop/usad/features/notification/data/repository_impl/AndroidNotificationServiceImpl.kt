package dev.jmbishop.usad.features.notification.data.repository_impl

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import dev.jmbishop.usad.features.notification.domain.model.AppNotificationModel
import dev.jmbishop.usad.features.notification.domain.model.NotificationIntentKeys
import dev.jmbishop.usad.features.notification.domain.repository.AppNotificationService
import dev.jmbishop.usad.shared.R

class AndroidNotificationService(
    private val context: Context
) : AppNotificationService {

    companion object {
        private const val CHANNEL_ID = "usad_notifications"
        private const val CHANNEL_NAME = "Usad Notifications"
    }

    init {
        createNotificationChannel()
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    override fun sendNotification(
        notification: AppNotificationModel
    ) {
        val intent = Intent().apply {
            setClassName(
                context,
                "dev.jmbishop.usad.MainActivity"
            )

            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or
                    Intent.FLAG_ACTIVITY_SINGLE_TOP

            putExtra(
                NotificationIntentKeys.EXTRA_MAINTENANCE_ID,
                notification.maintenanceId
            )
            putExtra(
                NotificationIntentKeys.EXTRA_VEHICLE_ID,
                notification.vehicleId
            )
        }

        val pendingIntent = PendingIntent.getActivity(
            context,
            notification.id,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or
                    PendingIntent.FLAG_IMMUTABLE
        )

        val builder = NotificationCompat.Builder(
            context,
            CHANNEL_ID
        )
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(notification.title)
            .setContentText(notification.message)
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText(notification.message)
            )
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)

        if (
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            NotificationManagerCompat
                .from(context)
                .notify(notification.id, builder.build())
        }
    }

    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            CHANNEL_ID,
            CHANNEL_NAME,
            NotificationManager.IMPORTANCE_DEFAULT
        )

        val manager = context.getSystemService(
            NotificationManager::class.java
        )

        manager.createNotificationChannel(channel)
    }
}