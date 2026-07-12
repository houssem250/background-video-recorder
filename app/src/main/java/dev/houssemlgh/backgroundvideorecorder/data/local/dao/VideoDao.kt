package dev.houssemlgh.backgroundvideorecorder.data.local.dao

import androidx.room.*
import dev.houssemlgh.backgroundvideorecorder.data.local.entities.VideoEntity

/**
 * Data Access Object for the videos table.
 */
@Dao
interface VideoDao {

    @Query("SELECT * FROM videos")
    suspend fun getAll(): List<VideoEntity>

    @Query("SELECT * FROM videos WHERE id = :id")
    suspend fun getById(id: Long): VideoEntity?

    @Insert
    suspend fun insert(video: VideoEntity)

    @Delete
    suspend fun delete(video: VideoEntity)

    @Update
    suspend fun update(video: VideoEntity)
}
