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

    fun recording(context: Context, isPaused: Boolean = false): Notification {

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

        val pauseResumeIntent = Intent(
            context,
            RecordingActionReceiver::class.java
        ).apply {
            action = if (isPaused) {
                RecordingServiceConstants.ACTION_RESUME_RECORDING
            } else {
                RecordingServiceConstants.ACTION_PAUSE_RECORDING
            }
        }

        val pauseResumePendingIntent = PendingIntent.getBroadcast(
            context,
            101,
            pauseResumeIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or
                    PendingIntent.FLAG_IMMUTABLE
        )

        val pauseResumeTitle = if (isPaused) "RESUME" else "PAUSE"
        val pauseResumeIcon = if (isPaused) android.R.drawable.ic_media_play else android.R.drawable.ic_media_pause
        val contentText = if (isPaused) "Recording paused" else "Video recording in progress"

        return NotificationCompat.Builder(
            context,
            RecordingServiceConstants.CHANNEL_ID
        )
            .setContentTitle("Recording")
            .setContentText(contentText)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .addAction(
                pauseResumeIcon,
                pauseResumeTitle,
                pauseResumePendingIntent
            )
            .addAction(
                android.R.drawable.ic_menu_close_clear_cancel,
                "STOP",
                stopPendingIntent
            )
            .build()
    }
}