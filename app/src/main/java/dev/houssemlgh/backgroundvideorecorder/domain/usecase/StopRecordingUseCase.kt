package dev.houssemlgh.backgroundvideorecorder.domain.usecase

import dev.houssemlgh.backgroundvideorecorder.features.recorder.recording.RecordingManager

/**
 * Use case for stopping the current video recording.
 */
class StopRecordingUseCase(
    private val recordingManager: RecordingManager
) {

    suspend operator fun invoke() {
        recordingManager.stopRecording()
    }
}
