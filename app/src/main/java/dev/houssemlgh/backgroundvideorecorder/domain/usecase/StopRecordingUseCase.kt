package dev.houssemlgh.backgroundvideorecorder.domain.usecase

import dev.houssemlgh.backgroundvideorecorder.features.recorder.recording.RecordingManager

/**
 * Domain-level use case for ending the current video recording.
 *
 * This class encapsulates the logic for gracefully stopping a recording session,
 * ensuring that the camera is released and the file is finalized via the [RecordingManager].
 *
 * @property recordingManager The manager responsible for the recording implementation.
 */
class StopRecordingUseCase(
    private val recordingManager: RecordingManager
) {

    /**
     * Executes the stop command for the current active recording.
     */
    suspend operator fun invoke() {
        recordingManager.stopRecording()
    }
}
