package dev.houssemlgh.backgroundvideorecorder.features.recorder.recording

import android.content.ContentValues
import android.content.Context
import android.os.Build
import android.provider.MediaStore
import androidx.camera.video.MediaStoreOutputOptions

/**
 * Factory for creating [MediaStoreOutputOptions] for video recording.
 */
object MediaStoreOutputFactory {

    fun create(
        context: Context,
        fileName: String
    ): MediaStoreOutputOptions {

        val values = ContentValues().apply {
            put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
            put(MediaStore.MediaColumns.MIME_TYPE, "video/mp4")

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                put(MediaStore.Video.Media.RELATIVE_PATH, "Movies/BackgroundRecorder")
            }
        }

        return MediaStoreOutputOptions
            .Builder(
                context.contentResolver,
                MediaStore.Video.Media.EXTERNAL_CONTENT_URI
            )
            .setContentValues(values)
            .build()
    }
}
