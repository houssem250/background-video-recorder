package dev.houssemlgh.backgroundvideorecorder.domain.repository

import dev.houssemlgh.backgroundvideorecorder.domain.model.VideoFile

/**
 * Interface defining the domain-level contract for video data management.
 *
 * This repository abstracts the source of video metadata (e.g., Room database, MediaStore)
 * and provides a clean API for the UI and Use Cases to interact with recorded videos.
 */
interface VideoRepository {

    /**
     * Retrieves all recorded videos from the repository.
     * @return A list of [VideoFile] domain models.
     */
    suspend fun getAllVideos(): List<VideoFile>

    /**
     * Retrieves a specific video by its unique identifier.
     * @param id The ID of the video to fetch.
     * @return The [VideoFile] if found, otherwise null.
     */
    suspend fun getVideoById(id: Long): VideoFile?

    /**
     * Persists a new video file record in the storage.
     * @param videoFile The domain model containing video metadata.
     */
    suspend fun saveVideo(videoFile: VideoFile)

    /**
     * Removes a video record and its metadata from the storage.
     * @param id The unique identifier of the video to delete.
     */
    suspend fun deleteVideo(id: Long)

    /**
     * Updates the name of an existing video record.
     * @param id The identifier of the video to modify.
     * @param newName The new display name for the video.
     */
    suspend fun renameVideo(id: Long, newName: String)
}
