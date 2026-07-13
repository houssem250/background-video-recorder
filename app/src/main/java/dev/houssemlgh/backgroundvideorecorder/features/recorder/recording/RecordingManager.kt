package dev.houssemlgh.backgroundvideorecorder.features.recorder.recording

import android.content.Context
import dev.houssemlgh.backgroundvideorecorder.domain.model.RecordingStatus
import dev.houssemlgh.backgroundvideorecorder.features.recorder.camera.RecordingController
import dev.houssemlgh.backgroundvideorecorder.services.recording.RecordingServiceController
import kotlinx.coroutines.flow.StateFlow

/**
 * Manages the high-level recording workflow of the application.
 *
 * This class acts as a coordinator between:
 * 1. [RecordingController]: To trigger actual start/stop capture logic.
 * 2. [RecordingServiceController]: To manage the lifecycle of the foreground service.
 * 3. [RecordingSessionManager]: To track the current recording state (Recording vs. Idle).
 */
class RecordingManager(
    private val serviceController: RecordingServiceController,
    private val sessionManager: RecordingSessionManager
) {

    /**
     * Initiates a new video recording session.
     *
     * It ensures a recording isn't already active, then:
     * 1. Starts the [RecordingForegroundService] via the [serviceController].
     * 2. Updates the internal session status to true.
     *
     * @param context Required for service operations.
     */
    fun startRecording(context: Context) {
        if (sessionManager.isRecording) return

        serviceController.start()
    }

    /**
     * Ends the current video recording session.
     *
     * 1. Stops the foreground service (which in turn stops the recording).
     */
    fun stopRecording() {
        if (!sessionManager.isRecording) return

        serviceController.stop()
    }

    fun pauseRecording() {
        if (sessionManager.status.value != RecordingStatus.RECORDING) return
        serviceController.pause()
    }

    fun resumeRecording() {
        if (sessionManager.status.value != RecordingStatus.PAUSED) return
        serviceController.resume()
    }

    /**
     * Checks if a recording is currently in progress.
     */
    fun isRecording() = sessionManager.isRecording

    /**
     * Returns a flow of the current recording status.
     */
    fun getStatus(): StateFlow<RecordingStatus> = sessionManager.status

    /**
     * Returns a flow of the current recording elapsed time.
     */
    fun getRecordingTime(): StateFlow<String> = sessionManager.recordingTime
}
