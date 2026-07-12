package dev.houssemlgh.backgroundvideorecorder.di

import android.content.Context
import dev.houssemlgh.backgroundvideorecorder.core.permissions.RecorderPermissionManager
import dev.houssemlgh.backgroundvideorecorder.domain.usecase.StartRecordingUseCase
import dev.houssemlgh.backgroundvideorecorder.domain.usecase.StopRecordingUseCase
import dev.houssemlgh.backgroundvideorecorder.features.recorder.camera.CameraController
import dev.houssemlgh.backgroundvideorecorder.features.recorder.recording.RecordingManager
import dev.houssemlgh.backgroundvideorecorder.features.recorder.recording.RecordingSessionManager
import dev.houssemlgh.backgroundvideorecorder.services.recording.RecordingServiceController

/**
 * Manual dependency injection container for the application.
 */
class AppContainer(private val context: Context) {

    private val serviceController = RecordingServiceController(context)

    val recordingSessionManager = RecordingSessionManager()
    val cameraController = CameraController(context)

    val recordingManager = RecordingManager(
        serviceController,
        recordingSessionManager,
        cameraController
    )

    val permissionManager = RecorderPermissionManager(context)

    val startRecordingUseCase = StartRecordingUseCase(recordingManager)
    val stopRecordingUseCase = StopRecordingUseCase(recordingManager)
}
