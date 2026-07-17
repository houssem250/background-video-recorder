package dev.houssemlgh.backgroundvideorecorder.features.recorder.state

import dev.houssemlgh.backgroundvideorecorder.domain.model.RecordingStatus
import dev.houssemlgh.backgroundvideorecorder.features.recorder.camera.CameraState

/**
 * Represents the UI state for the Recorder screen.
 */
data class RecorderUiState(
    val recordingStatus: RecordingStatus = RecordingStatus.IDLE,
    val recordingTime: String = "00:00",
    val permissionUiState: PermissionUiState = PermissionUiState(),
    val permissionsGranted: Boolean = false,
    val showPreview: Boolean = true,
    val cameraState: CameraState = CameraState.CLOSED,
    val errorMessage: String? = null
)
