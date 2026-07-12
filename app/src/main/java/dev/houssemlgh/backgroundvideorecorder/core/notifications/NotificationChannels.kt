package dev.houssemlgh.backgroundvideorecorder.core.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import dev.houssemlgh.backgroundvideorecorder.services.recording.RecordingServiceConstants

/**
 * Handles the creation of notification channels for the application.
 */
object NotificationChannels {

    fun create(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            return
        }

        val channel = NotificationChannel(
            RecordingServiceConstants.CHANNEL_ID,
            RecordingServiceConstants.CHANNEL_NAME,
            NotificationManager.IMPORTANCE_LOW
        )

        val manager = context.getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(channel)
    }
}
