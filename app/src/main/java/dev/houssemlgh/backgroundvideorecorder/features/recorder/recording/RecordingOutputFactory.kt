package dev.houssemlgh.backgroundvideorecorder.features.recorder.recording

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object RecordingOutputFactory {

    fun generateFileName(): String {
        val timestamp = SimpleDateFormat(
            "yyyyMMdd_HHmmss",
            Locale.US
        ).format(Date())

        return "VID_$timestamp.mp4"
    }
}
