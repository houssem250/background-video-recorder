package dev.houssemlgh.backgroundvideorecorder.domain.repository

import dev.houssemlgh.backgroundvideorecorder.domain.model.VideoItem

/**
 * Repository for accessing video recordings.
 */
interface VideoRepository {
    /**
     * Retrieves all videos recorded by the application.
     */
    suspend fun getVideos(): List<VideoItem>
}
