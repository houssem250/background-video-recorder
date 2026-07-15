package dev.houssemlgh.backgroundvideorecorder.domain.usecase

import dev.houssemlgh.backgroundvideorecorder.features.recorder.recording.RecordingManager

/**
 * Domain-level use case to resume a paused video recording.
 */
class ResumeRecordingUseCase(
    private val recordingManager: RecordingManager
) {
    suspend operator fun invoke() {
        recordingManager.resumeRecording()
    }
}
