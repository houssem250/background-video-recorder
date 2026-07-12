package dev.houssemlgh.backgroundvideorecorder.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Database entity representing a recorded video.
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
