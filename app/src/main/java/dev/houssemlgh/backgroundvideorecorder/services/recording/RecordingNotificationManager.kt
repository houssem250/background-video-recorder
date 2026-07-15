package dev.houssemlgh.backgroundvideorecorder.services.recording

import android.app.Notification
import android.content.Context
import dev.houssemlgh.backgroundvideorecorder.core.notifications.NotificationFactory

/**
 * Manages notifications for the recording service.
 */
class RecordingNotificationManager(
    private val context: Context
) {

    /**
     * Builds the notification to be displayed during recording.
     */
    fun buildRecordingNotification(isPaused: Boolean = false): Notification {
        return NotificationFactory.recording(context, isPaused)
    }
}
