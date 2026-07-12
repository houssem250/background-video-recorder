package dev.houssemlgh.backgroundvideorecorder.data.repository

import dev.houssemlgh.backgroundvideorecorder.data.local.dao.VideoDao
import dev.houssemlgh.backgroundvideorecorder.data.mapper.toDomain
import dev.houssemlgh.backgroundvideorecorder.data.mapper.toEntity
import dev.houssemlgh.backgroundvideorecorder.domain.model.VideoFile
import dev.houssemlgh.backgroundvideorecorder.domain.repository.VideoRepository

/**
 * Implementation of VideoRepository using Room database.
 */
class VideoRepositoryImpl(
    private val videoDao: VideoDao
) : VideoRepository {

    override suspend fun getAllVideos(): List<VideoFile> {
        return videoDao.getAll().map { it.toDomain() }
    }

    override suspend fun getVideoById(id: Long): VideoFile? {
        return videoDao.getById(id)?.toDomain()
    }

    override suspend fun saveVideo(videoFile: VideoFile) {
        videoDao.insert(videoFile.toEntity())
    }

    override suspend fun deleteVideo(id: Long) {
        // Implementation for deletion will be completed later
        // Typically involves fetching the entity then deleting it
    }

    override suspend fun renameVideo(id: Long, newName: String) {
        // Implementation for renaming will be completed later
    }
}
