package dev.houssemlgh.backgroundvideorecorder.services.recording

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import dev.houssemlgh.backgroundvideorecorder.core.utils.Logger

/**
 * Receives notification actions.
 *
 * Example:
 * Notification STOP button
 *      ↓
 * RecordingActionReceiver
 *      ↓
 * RecordingForegroundService
 */
class RecordingActionReceiver : BroadcastReceiver() {

    override fun onReceive(
        context: Context,
        intent: Intent
    ) {

        when (intent.action) {

            RecordingServiceConstants.ACTION_STOP_RECORDING -> {

                Logger.d("Notification STOP clicked")

                val serviceIntent =
                    Intent(
                        context,
                        RecordingForegroundService::class.java
                    ).apply {
                        putExtra(
                            RecordingServiceConstants.ACTION_KEY,
                            RecordingServiceAction.STOP.name
                        )
                    }

                context.startForegroundService(serviceIntent)
            }
        }
    }
}