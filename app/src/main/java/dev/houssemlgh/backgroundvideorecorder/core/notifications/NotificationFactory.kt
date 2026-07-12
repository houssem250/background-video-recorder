package dev.houssemlgh.backgroundvideorecorder.core.notifications

import android.app.Notification
import android.content.Context
import androidx.core.app.NotificationCompat
import dev.houssemlgh.backgroundvideorecorder.R
import dev.houssemlgh.backgroundvideorecorder.services.recording.RecordingServiceConstants

/**
 * Factory for creating notifications used in the application.
 */
object NotificationFactory {

    fun recording(context: Context): Notification {
        return NotificationCompat.Builder(context, RecordingServiceConstants.CHANNEL_ID)
            .setContentTitle("Recording")
            .setContentText("Video recording in progress")
            .setSmallIcon(R.mipmap.ic_launcher)
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()
    }
}
