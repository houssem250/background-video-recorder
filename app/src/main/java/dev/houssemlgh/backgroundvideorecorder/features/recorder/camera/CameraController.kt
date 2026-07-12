package dev.houssemlgh.backgroundvideorecorder.features.recorder.camera

import android.content.Context
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.core.UseCase
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.video.Quality
import androidx.camera.video.QualitySelector
import androidx.camera.video.Recorder
import androidx.camera.video.Recording
import androidx.camera.video.VideoCapture
import androidx.camera.video.VideoRecordEvent
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import dev.houssemlgh.backgroundvideorecorder.core.utils.Logger
import dev.houssemlgh.backgroundvideorecorder.features.recorder.recording.MediaStoreOutputFactory
import dev.houssemlgh.backgroundvideorecorder.features.recorder.recording.RecordingOutputFactory

/**
 * Real implementation of CameraController using CameraX.
 *
 * This class is the core engine for camera operations. It handles:
 * 1. Initializing and managing the [PreviewView] for live feed display.
 * 2. Configuring and binding CameraX [UseCase]s like [Preview] and [VideoCapture].
 * 3. Controlling the [Recorder] to start and stop actual video recording sessions.
 * 4. Interfacing with [MediaStoreOutputFactory] to save recordings to the device gallery.
 */
class CameraController(
    private val context: Context
) {

    private var previewView: PreviewView? = null
    private var videoCapture: VideoCapture<Recorder>? = null
    private var recording: Recording? = null

    /**
     * Creates and returns a [PreviewView] for the camera preview.
     * This view is used to display the real-time camera feed to the user.
     *
     * @return The created [PreviewView] instance.
     */
    fun createPreviewView(): PreviewView {
        Logger.d("Creating PreviewView")
        previewView = PreviewView(context)
        return previewView!!
    }

    /**
     * Starts the camera preview and prepares the video capture use case.
     *
     * It performs the following steps:
     * 1. Obtains the [ProcessCameraProvider] instance.
     * 2. Builds a [Preview] use case to display the camera feed.
     * 3. Configures a [Recorder] with HD quality and creates a [VideoCapture] use case.
     * 4. Unbinds any existing use cases and binds both [Preview] and [VideoCapture] to the [lifecycleOwner].
     *
     * @param lifecycleOwner The lifecycle that the camera will follow (usually the Fragment or Activity lifecycle).
     * @param videoCaptureToBind Optional capture use case if managed externally (currently uses internal instance).
     */
    fun startPreview(
        lifecycleOwner: LifecycleOwner,
        videoCaptureToBind: VideoCapture<Recorder>? = null
    ) {
        Logger.d("Starting camera preview")
        val providerFuture = ProcessCameraProvider.getInstance(context)

        providerFuture.addListener({
            try {
                val cameraProvider = providerFuture.get()

                // 1. Build the Preview use case
                val preview = Preview.Builder()
                    .build()

                // 2. Build the Recorder and VideoCapture use case
                val recorder = Recorder.Builder()
                    .setQualitySelector(QualitySelector.from(Quality.HD))
                    .build()

                videoCapture = VideoCapture.withOutput(recorder)

                // 3. Bind everything once the PreviewView is ready
                previewView?.post {
                    try {
                        preview.setSurfaceProvider(previewView?.surfaceProvider)

                        cameraProvider.unbindAll()

                        val useCases = mutableListOf<UseCase>(preview)
                        videoCapture?.let { useCases.add(it) }

                        cameraProvider.bindToLifecycle(
                            lifecycleOwner,
                            CameraSelector.DEFAULT_BACK_CAMERA,
                            *useCases.toTypedArray()
                        )
                        Logger.d("Camera bound successfully with ${useCases.size} use cases")
                    } catch (e: Exception) {
                        Logger.e("Camera bind failed inside post", e)
                    }
                }
            } catch (e: Exception) {
                Logger.e("Camera bind failed", e)
            }
        }, ContextCompat.getMainExecutor(context))
    }

    /**
     * Starts recording a video and saves it to the device's MediaStore (Gallery).
     *
     * This method:
     * 1. Generates a timestamped filename via [RecordingOutputFactory].
     * 2. Configures [MediaStoreOutputOptions] to save the file in "Movies/BackgroundRecorder".
     * 3. Prepares the recording with audio enabled and starts it.
     * 4. Updates logs on [VideoRecordEvent.Start] and [VideoRecordEvent.Finalize].
     *
     * @param context The context used for MediaStore operations.
     */
    @android.annotation.SuppressLint("MissingPermission")
    fun startRecording(context: Context) {
        val capture = videoCapture ?: run {
            Logger.e("VideoCapture is null, cannot start recording")
            return
        }

        val outputOptions = MediaStoreOutputFactory.create(
            context,
            RecordingOutputFactory.generateFileName()
        )

        try {
            recording = capture.output
                .prepareRecording(context, outputOptions)
                .withAudioEnabled()
                .start(ContextCompat.getMainExecutor(context)) { event ->
                    when (event) {
                        is VideoRecordEvent.Start -> {
                            Logger.d("Recording started")
                        }
                        is VideoRecordEvent.Finalize -> {
                            if (event.hasError()) {
                                Logger.e("Recording finalized with error: ${event.error}")
                            } else {
                                Logger.d("Recording finalized successfully")
                            }
                        }
                    }
                }
        } catch (e: Exception) {
            Logger.e("Failed to start recording", e)
        }
    }

    /**
     * Stops the current active recording session.
     * This triggers the [VideoRecordEvent.Finalize] callback in the startRecording block.
     */
    fun stopRecording() {
        recording?.stop()
        recording = null
        Logger.d("Recording stop requested")
    }
}
