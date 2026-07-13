package dev.houssemlgh.backgroundvideorecorder.features.recorder.camera

import android.annotation.SuppressLint
import android.content.Context
import androidx.camera.video.Quality
import androidx.camera.video.QualitySelector
import androidx.camera.video.Recorder
import androidx.camera.video.Recording
import androidx.camera.video.VideoCapture
import androidx.camera.video.VideoRecordEvent
import androidx.core.content.ContextCompat
import dev.houssemlgh.backgroundvideorecorder.core.utils.Logger
import dev.houssemlgh.backgroundvideorecorder.features.recorder.recording.MediaStoreOutputFactory
import dev.houssemlgh.backgroundvideorecorder.features.recorder.recording.RecordingOutputFactory

/**
 * Controller responsible for managing video recording sessions.
 * This class is independent of the UI and manages CameraX VideoCapture and Recorder.
 */
class RecordingController(
    private val context: Context
) {
    private val videoCapture: VideoCapture<Recorder>
    private var recording: Recording? = null

    init {
        val recorder = Recorder.Builder()
            .setQualitySelector(QualitySelector.from(Quality.HD))
            .build()
        videoCapture = VideoCapture.withOutput(recorder)
    }

    /**
     * Returns the current [VideoCapture] instance.
     */
    fun getVideoCapture(): VideoCapture<Recorder> = videoCapture

    /**
     * Starts recording a video and saves it to the device's MediaStore.
     */
    @SuppressLint("MissingPermission")
    fun startRecording(
        context: Context,
        onStarted: () -> Unit = {},
        onStopped: () -> Unit = {},
        onPaused: () -> Unit = {},
        onResume: () -> Unit = {},
        onDurationUpdated: (Long) -> Unit = {}
    ) {
        val capture = videoCapture

        val fileName = RecordingOutputFactory.generateFileName()
        Logger.d("Output file: $fileName")

        val outputOptions = MediaStoreOutputFactory.create(context, fileName)

        try {
            Logger.d("Preparing recording")
            recording = capture.output
                .prepareRecording(context, outputOptions)
                .withAudioEnabled()
                .start(ContextCompat.getMainExecutor(context)) { event ->
                    val durationNanos = event.recordingStats.recordedDurationNanos
                    val durationSeconds = durationNanos / 1_000_000_000L
                    onDurationUpdated(durationSeconds)

                    when (event) {
                        is VideoRecordEvent.Start -> {
                            Logger.d("Recording started")
                            onStarted()
                        }
                        is VideoRecordEvent.Pause -> {
                            Logger.d("Recording paused")
                            onPaused()
                        }
                        is VideoRecordEvent.Resume -> {
                            Logger.d("Recording resumed")
                            onResume()
                        }
                        is VideoRecordEvent.Finalize -> {
                            if (event.hasError()) {
                                Logger.e("Recording finalized with error: ${event.error}")
                            } else {
                                Logger.d("Recording finalized successfully")
                            }
                            onStopped()
                        }
                    }
                }
        } catch (e: Exception) {
            Logger.e("Failed to start recording", e)
        }
    }

    /**
     * Pauses the current active recording session.
     */
    fun pauseRecording() {
        recording?.pause()
        Logger.d("Recording pause requested")
    }

    /**
     * Resumes the current paused recording session.
     */
    fun resumeRecording() {
        recording?.resume()
        Logger.d("Recording resume requested")
    }

    /**
     * Stops the current active recording session.
     */
    fun stopRecording() {
        recording?.stop()
        recording = null
        Logger.d("Recording stop requested")
    }
}
