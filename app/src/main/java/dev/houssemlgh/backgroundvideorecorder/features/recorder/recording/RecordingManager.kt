package dev.houssemlgh.backgroundvideorecorder.features.recorder.recording

import dev.houssemlgh.backgroundvideorecorder.services.recording.RecordingServiceController

/**
 * Manages the high-level recording workflow.
 */
class RecordingManager(
    private val serviceController: RecordingServiceController
) {

    fun startRecording() {
        serviceController.start()
    }

    fun stopRecording() {
        serviceController.stop()
    }

    fun pauseRecording() {
        // To be implemented
    }

    fun resumeRecording() {
        // To be implemented
    }
}
