package dev.houssemlgh.backgroundvideorecorder.features.recorder.recording

import dev.houssemlgh.backgroundvideorecorder.domain.model.RecordingStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/**
 * Tracks the current state of a recording session.
 *
 * This class serves as the source of truth for whether the application is
 * currently recording or idle. It provides both a simple boolean check and
 * a reactive [StateFlow] for UI updates.
 */
class RecordingSessionManager {

    private val _status = MutableStateFlow(RecordingStatus.IDLE)
    /**
     * Observable flow of the current [RecordingStatus].
     */
    val status: StateFlow<RecordingStatus> = _status

    /**
     * Simple boolean flag indicating if a recording is active.
     */
    var isRecording = false
        private set

    /**
     * Marks the session as active and updates the status flow.
     */
    fun start() {
        isRecording = true
        _status.value = RecordingStatus.RECORDING
    }

    /**
     * Marks the session as idle and updates the status flow.
     */
    fun stop() {
        isRecording = false
        _status.value = RecordingStatus.IDLE
    }
}
