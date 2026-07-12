package dev.houssemlgh.backgroundvideorecorder.services.recording

import android.app.Service
import android.content.Intent
import android.os.IBinder
import dev.houssemlgh.backgroundvideorecorder.core.utils.Logger

/**
 * Foreground service that keeps the recording process alive when the app is in the background.
 */
class RecordingForegroundService : Service() {

    private lateinit var notificationManager: RecordingNotificationManager

    override fun onCreate() {
        super.onCreate()
        notificationManager = RecordingNotificationManager(this)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForeground(
            RecordingServiceConstants.NOTIFICATION_ID,
            notificationManager.buildRecordingNotification()
        )

        val action = intent?.getStringExtra(RecordingServiceConstants.ACTION_KEY)
        handleAction(action)

        return START_STICKY
    }

    private fun handleAction(action: String?) {
        Logger.d("Service Action = $action")

        when (action) {
            RecordingServiceAction.START.name -> {
                Logger.d("Start requested")
            }
            RecordingServiceAction.STOP.name -> {
                Logger.d("Stop requested")
                stopSelf()
            }
        }
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }
}
