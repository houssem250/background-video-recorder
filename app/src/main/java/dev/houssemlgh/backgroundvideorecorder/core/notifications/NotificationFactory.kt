package dev.houssemlgh.backgroundvideorecorder.core.notifications

import android.app.Notification
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import dev.houssemlgh.backgroundvideorecorder.R
import dev.houssemlgh.backgroundvideorecorder.services.recording.RecordingActionReceiver
import dev.houssemlgh.backgroundvideorecorder.services.recording.RecordingServiceConstants

/**
 * Factory for creating notifications used in the application.
 */
object NotificationFactory {

    fun recording(context: Context): Notification {

        val stopIntent = Intent(
            context,
            RecordingActionReceiver::class.java
        ).apply {
            action = RecordingServiceConstants.ACTION_STOP_RECORDING
        }

        val stopPendingIntent = PendingIntent.getBroadcast(
            context,
            100,
            stopIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or
                    PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(
            context,
            RecordingServiceConstants.CHANNEL_ID
        )
            .setContentTitle("Recording")
            .setContentText("Video recording in progress")
            .setSmallIcon(R.mipmap.ic_launcher)
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)

            .addAction(
                android.R.drawable.ic_media_pause,
                "STOP",
                stopPendingIntent
            )

            .build()
    }
}