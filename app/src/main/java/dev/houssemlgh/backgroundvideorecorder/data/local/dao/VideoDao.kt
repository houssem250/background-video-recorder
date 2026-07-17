package dev.houssemlgh.backgroundvideorecorder.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import dev.houssemlgh.backgroundvideorecorder.data.local.entities.VideoEntity

/**
 * Data Access Object (DAO) for the "videos" table.
 *
 * This interface defines the SQL operations available for managing video metadata
 * in the Room database, including retrieval, insertion, deletion, and updates.
 */
@Dao
interface VideoDao {

    /**
     * Retrieves all video records sorted by ID (effectively chronological).
     */
    @Query("SELECT * FROM videos")
    suspend fun getAll(): List<VideoEntity>

    /**
     * Finds a specific video record by its unique identifier.
     * @param id The ID to search for.
     */
    @Query("SELECT * FROM videos WHERE id = :id")
    suspend fun getById(id: Long): VideoEntity?

    /**
     * Inserts a new video record into the database.
     */
    @Insert
    suspend fun insert(video: VideoEntity)

    /**
     * Removes an existing video record from the database.
     */
    @Delete
    suspend fun delete(video: VideoEntity)

    /**
     * Updates an existing video record with new information.
     */
    @Update
    suspend fun update(video: VideoEntity)
}
