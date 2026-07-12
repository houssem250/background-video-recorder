package dev.houssemlgh.backgroundvideorecorder.domain.repository

import dev.houssemlgh.backgroundvideorecorder.domain.model.VideoFile

/**
 * Interface defining the operations for managing video files.
 * This represents the domain layer's contract for video data access.
 */
interface VideoRepository {

    /**
     * Retrieves all recorded videos.
     */
    suspend fun getAllVideos(): List<VideoFile>

    /**
     * Retrieves a specific video by its unique identifier.
     */
    suspend fun getVideoById(id: Long): VideoFile?

    /**
     * Saves a new video file record.
     */
    suspend fun saveVideo(videoFile: VideoFile)

    /**
     * Deletes a video file record.
     */
    suspend fun deleteVideo(id: Long)

    /**
     * Renames a video file record.
     */
    suspend fun renameVideo(id: Long, newName: String)
}
