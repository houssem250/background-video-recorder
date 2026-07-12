package dev.houssemlgh.backgroundvideorecorder.domain.usecase

import android.content.Context
import dev.houssemlgh.backgroundvideorecorder.features.recorder.recording.RecordingManager

/**
 * Domain-level use case for initiating a new video recording.
 *
 * This use case acts as the primary entry point for starting a recording session,
 * coordinating with the [RecordingManager] to handle camera and service lifecycle.
 *
 * @property recordingManager The manager responsible for the recording implementation.
 */
class StartRecordingUseCase(
    private val recordingManager: RecordingManager
) {

    /**
     * Executes the start of a recording session.
     *
     * @param context The context required for system services and MediaStore operations.
     */
    suspend operator fun invoke(context: Context) {
        recordingManager.startRecording(context)
    }
}
