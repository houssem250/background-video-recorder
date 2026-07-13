package dev.houssemlgh.backgroundvideorecorder.domain.usecase

import dev.houssemlgh.backgroundvideorecorder.features.recorder.recording.RecordingManager

/**
 * Domain-level use case to pause the active video recording.
 */
class PauseRecordingUseCase(
    private val recordingManager: RecordingManager
) {
    suspend operator fun invoke() {
        recordingManager.pauseRecording()
    }
}
