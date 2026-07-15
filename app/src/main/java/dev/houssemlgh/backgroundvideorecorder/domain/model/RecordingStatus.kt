package dev.houssemlgh.backgroundvideorecorder.domain.model

/**
 * Represents the current state of a video recording process.
 */
enum class RecordingStatus {

    IDLE,

    RECORDING,

    PAUSED,

    STOPPED
}
