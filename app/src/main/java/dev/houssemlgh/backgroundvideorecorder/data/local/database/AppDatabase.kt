package dev.houssemlgh.backgroundvideorecorder.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import dev.houssemlgh.backgroundvideorecorder.data.local.dao.VideoDao
import dev.houssemlgh.backgroundvideorecorder.data.local.entities.VideoEntity

/**
 * The main Room database for the Background Video Recorder application.
 *
 * This class serves as the primary entry point to the persistent SQLite storage.
 * It manages the [VideoEntity] schema and provides access to the [VideoDao].
 */
@Database(
    entities = [VideoEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    
    /**
     * Provides the DAO for interacting with video metadata.
     */
    abstract fun videoDao(): VideoDao
}
