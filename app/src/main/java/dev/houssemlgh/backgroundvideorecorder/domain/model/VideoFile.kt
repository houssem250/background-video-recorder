package dev.houssemlgh.backgroundvideorecorder.domain.model

/**
 * Represents a metadata record for a completed video recording.
 *
 * This domain model is used throughout the app to display and manage information
 * about recorded videos independently of the underlying storage mechanism.
 *
 * @property id The unique database identifier for this video record.
 * @property name The display name of the video file.
 * @property path The full filesystem path to the MP4 file.
 * @property durationMillis The length of the video in milliseconds.
 * @property sizeBytes The total size of the file in bytes.
 * @property createdAt The timestamp when the video was finalized.
 */
data class VideoFile(
    val id: Long,
    val name: String,
    val path: String,
    val durationMillis: Long,
    val sizeBytes: Long,
    val createdAt: Long
)
