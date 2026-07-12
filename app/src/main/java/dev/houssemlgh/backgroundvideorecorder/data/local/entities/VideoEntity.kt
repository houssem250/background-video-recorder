package dev.houssemlgh.backgroundvideorecorder.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room database entity representing a recorded video record.
 *
 * This class defines the schema for the "videos" table in the local SQLite database.
 * It stores metadata about each recording for persistence across app restarts.
 *
 * @property id Unique auto-generated ID (Primary Key).
 * @property name The filename or display name of the video.
 * @property path The absolute filesystem path to the file.
 * @property durationMillis Total length of the video in milliseconds.
 * @property sizeBytes Total file size in bytes.
 * @property createdAt Timestamp of when the recording was finalized.
 */
@Entity(tableName = "videos")
data class VideoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val path: String,
    val durationMillis: Long,
    val sizeBytes: Long,
    val createdAt: Long
)
