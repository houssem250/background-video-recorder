package dev.houssemlgh.backgroundvideorecorder.domain.usecase

import dev.houssemlgh.backgroundvideorecorder.features.recorder.recording.RecordingManager

/**
 * Use case for starting a video recording.
 */
class StartRecordingUseCase(
    private val recordingManager: RecordingManager
) {

    suspend operator fun invoke() {
        recordingManager.startRecording()
    }
}
