package dev.houssemlgh.backgroundvideorecorder.services.recording

import android.content.Context
import android.content.Intent

/**
 * Controller class to manage the [RecordingForegroundService].
 */
class RecordingServiceController(
    private val context: Context
) {

    fun start() {
        val intent = Intent(context, RecordingForegroundService::class.java).apply {
            putExtra(RecordingServiceConstants.ACTION_KEY, RecordingServiceAction.START.name)
        }
        context.startForegroundService(intent)
    }

    fun stop() {
        val intent = Intent(context, RecordingForegroundService::class.java).apply {
            putExtra(RecordingServiceConstants.ACTION_KEY, RecordingServiceAction.STOP.name)
        }
        context.startForegroundService(intent)
    }

    fun pause() {
        val intent = Intent(context, RecordingForegroundService::class.java).apply {
            putExtra(RecordingServiceConstants.ACTION_KEY, RecordingServiceAction.PAUSE.name)
        }
        context.startForegroundService(intent)
    }

    fun resume() {
        val intent = Intent(context, RecordingForegroundService::class.java).apply {
            putExtra(RecordingServiceConstants.ACTION_KEY, RecordingServiceAction.RESUME.name)
        }
        context.startForegroundService(intent)
    }
}
