package dev.houssemlgh.backgroundvideorecorder.services.recording

/**
 * Represents the current state of the recording service.
 */
enum class RecordingServiceState {
    IDLE,
    STARTING,
    RECORDING,
    PAUSED,
    STOPPED
}
