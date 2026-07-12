package dev.houssemlgh.backgroundvideorecorder.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import dev.houssemlgh.backgroundvideorecorder.data.local.dao.VideoDao
import dev.houssemlgh.backgroundvideorecorder.data.local.entities.VideoEntity

/**
 * Main database for the application.
 */
@Database(
    entities = [VideoEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun videoDao(): VideoDao
}
