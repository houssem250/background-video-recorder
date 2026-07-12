package dev.houssemlgh.backgroundvideorecorder.features.recorder.recording

import android.content.Context
import dev.houssemlgh.backgroundvideorecorder.domain.model.RecordingStatus
import dev.houssemlgh.backgroundvideorecorder.features.recorder.camera.CameraController
import dev.houssemlgh.backgroundvideorecorder.services.recording.RecordingServiceController

/**
 * Manages the high-level recording workflow of the application.
 *
 * This class acts as a coordinator between:
 * 1. [CameraController]: To trigger actual start/stop capture logic.
 * 2. [RecordingServiceController]: To manage the lifecycle of the foreground service.
 * 3. [RecordingSessionManager]: To track the current recording state (Recording vs. Idle).
 */
class RecordingManager(
    private val serviceController: RecordingServiceController,
    private val sessionManager: RecordingSessionManager,
    private val cameraController: CameraController
) {

    /**
     * Initiates a new video recording session.
     *
     * It ensures a recording isn't already active, then:
     * 1. Tells [CameraController] to begin saving the video to MediaStore.
     * 2. Starts the [RecordingForegroundService] via the [serviceController].
     * 3. Updates the internal session status to true.
     *
     * @param context Required for MediaStore and service operations.
     */
    fun startRecording(context: Context) {
        if (sessionManager.isRecording) return

        cameraController.startRecording(context)
        serviceController.start()
        sessionManager.start()
    }

    /**
     * Ends the current video recording session.
     *
     * 1. Signals [CameraController] to finalize the MP4 file.
     * 2. Stops the foreground service.
     * 3. Resets the internal session status.
     */
    fun stopRecording() {
        if (!sessionManager.isRecording) return

        cameraController.stopRecording()
        serviceController.stop()
        sessionManager.stop()
    }

    fun pauseRecording() {
        // Future implementation: CameraX supports pausing recordings.
    }

    fun resumeRecording() {
        // Future implementation: CameraX supports resuming recordings.
    }

    /**
     * Checks if a recording is currently in progress.
     */
    fun isRecording() = sessionManager.isRecording

    /**
     * Returns a flow of the current recording status.
     */
    fun getStatus() = sessionManager.status
}
