package dev.houssemlgh.backgroundvideorecorder.data.repository

import dev.houssemlgh.backgroundvideorecorder.data.local.dao.VideoDao
import dev.houssemlgh.backgroundvideorecorder.data.mapper.toDomain
import dev.houssemlgh.backgroundvideorecorder.data.mapper.toEntity
import dev.houssemlgh.backgroundvideorecorder.domain.model.VideoFile
import dev.houssemlgh.backgroundvideorecorder.domain.repository.VideoRepository

/**
 * Concrete implementation of [VideoRepository] using a Room database backend.
 *
 * This class handles the mapping between domain [VideoFile] models and
 * database-specific entities, providing a clean data stream to the domain layer.
 *
 * @property videoDao The Data Access Object used for SQLite operations.
 */
class VideoRepositoryImpl(
    private val videoDao: VideoDao
) : VideoRepository {

    /**
     * Fetches all video records and maps them to domain models.
     */
    override suspend fun getAllVideos(): List<VideoFile> {
        return videoDao.getAll().map { it.toDomain() }
    }

    /**
     * Fetches a single video by ID and maps it to a domain model.
     */
    override suspend fun getVideoById(id: Long): VideoFile? {
        return videoDao.getById(id)?.toDomain()
    }

    /**
     * Maps a domain model to an entity and inserts it into the database.
     */
    override suspend fun saveVideo(videoFile: VideoFile) {
        videoDao.insert(videoFile.toEntity())
    }

    /**
     * Deletes a video record from the database.
     * (Full implementation including file deletion pending).
     */
    override suspend fun deleteVideo(id: Long) {
        // Implementation for deletion will be completed later
    }

    /**
     * Updates a video name in the database.
     */
    override suspend fun renameVideo(id: Long, newName: String) {
        // Implementation for renaming will be completed later
    }
}
