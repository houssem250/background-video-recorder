package dev.houssemlgh.backgroundvideorecorder.di

import android.content.Context
import dev.houssemlgh.backgroundvideorecorder.core.permissions.RecorderPermissionManager
import dev.houssemlgh.backgroundvideorecorder.data.repository.MediaStoreVideoRepository
import dev.houssemlgh.backgroundvideorecorder.domain.usecase.GetVideosUseCase
import dev.houssemlgh.backgroundvideorecorder.domain.usecase.PauseRecordingUseCase
import dev.houssemlgh.backgroundvideorecorder.domain.usecase.ResumeRecordingUseCase
import dev.houssemlgh.backgroundvideorecorder.domain.usecase.StartRecordingUseCase
import dev.houssemlgh.backgroundvideorecorder.domain.usecase.StopRecordingUseCase
import dev.houssemlgh.backgroundvideorecorder.features.recorder.camera.PreviewController
import dev.houssemlgh.backgroundvideorecorder.features.recorder.camera.RecordingController
import dev.houssemlgh.backgroundvideorecorder.features.recorder.recording.RecordingManager
import dev.houssemlgh.backgroundvideorecorder.features.recorder.recording.RecordingSessionManager
import dev.houssemlgh.backgroundvideorecorder.services.recording.RecordingServiceController

/**
 * Manual dependency injection container for the application.
 */
class AppContainer(private val context: Context) {

    private val serviceController = RecordingServiceController(context)

    val recordingSessionManager = RecordingSessionManager()
    val previewController = PreviewController(context)
    val recordingController = RecordingController(context)

    val recordingManager = RecordingManager(
        serviceController,
        recordingSessionManager
    )

    val permissionManager = RecorderPermissionManager(context)

    private val videoRepository = MediaStoreVideoRepository(context)
    val getVideosUseCase = GetVideosUseCase(videoRepository)

    val startRecordingUseCase = StartRecordingUseCase(recordingManager)
    val stopRecordingUseCase = StopRecordingUseCase(recordingManager)
    val pauseRecordingUseCase = PauseRecordingUseCase(recordingManager)
    val resumeRecordingUseCase = ResumeRecordingUseCase(recordingManager)
}
