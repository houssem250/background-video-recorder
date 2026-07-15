package dev.houssemlgh.backgroundvideorecorder.domain.model

/**
 * Information about a video recording session.
 *
 * This data class is used to track the lifecycle and metadata of a specific recording,
 * including its current status and where the file is being stored.
 *
 * @property sessionId Unique identifier for the recording session.
 * @property startTime The system time in milliseconds when the recording started.
 * @property status The current state of the session (e.g., RECORDING, IDLE).
 * @property outputPath The absolute file path where the video is being saved.
 */
data class RecordingSession(
    val sessionId: String,
    val startTime: Long,
    val status: RecordingStatus,
    val outputPath: String
)
