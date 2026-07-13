package dev.houssemlgh.backgroundvideorecorder.features.recorder.ui

import android.app.Application
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.camera.view.PreviewView
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.houssemlgh.backgroundvideorecorder.core.permissions.PermissionConstants
import dev.houssemlgh.backgroundvideorecorder.core.permissions.RecorderPermissionManager
import dev.houssemlgh.backgroundvideorecorder.core.utils.Logger
import dev.houssemlgh.backgroundvideorecorder.core.app.RecorderApplication
import dev.houssemlgh.backgroundvideorecorder.domain.model.RecordingStatus
import dev.houssemlgh.backgroundvideorecorder.features.recorder.camera.PreviewController
import dev.houssemlgh.backgroundvideorecorder.features.recorder.camera.RecordingController
import dev.houssemlgh.backgroundvideorecorder.features.recorder.camera.CameraPreview

/**
 * The main UI component for the video recorder screen.
 *
 * This screen is responsible for:
 * 1. Initializing and managing the [PreviewController] and [RecordingController].
 * 2. Handling runtime permission requests for Camera, Audio, and Notifications.
 * 3. Displaying the live camera feed via [CameraPreview].
 * 4. Providing user controls (buttons) to start and stop video recording.
 * 5. Ensuring the UI respects system boundaries (safe area padding).
 */
@Composable
fun RecorderScreen(
    viewModel: RecorderViewModel = viewModel(
        factory = RecorderViewModelFactory(LocalContext.current.applicationContext as Application)
    )
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val uiState by viewModel.uiState.collectAsState()
    val isRecording = uiState.recordingStatus == RecordingStatus.RECORDING

    // Use the controllers from the AppContainer.
    val previewController = remember {
        (context.applicationContext as RecorderApplication).container.previewController
    }

    // Prepare the PreviewView which will host the CameraX stream.
    val previewView = remember {
        previewController.createPreviewView()
    }

    // Helper to check for existing permissions.
    val permissionManager = remember {
        RecorderPermissionManager(context)
    }

    // Launcher for requesting multiple permissions at once.
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val granted = permissions.values.all { it }
        viewModel.updatePermissionState(granted)

        if (granted) {
            Logger.d("Permissions granted via launcher")
            if (!isRecording) {
                previewController.startPreview(
                    lifecycleOwner = lifecycleOwner,
                    videoCapture = null
                )
            }
        } else {
            Logger.e("Permissions denied via launcher")
        }
    }

    // Effect that triggers on screen launch or recording status change.
    // This ensures the camera is bound to the correct lifecycle.
    LaunchedEffect(uiState.permissionsGranted, isRecording) {
        if (!uiState.permissionsGranted) {
            if (!permissionManager.hasRequiredPermissions()) {
                Logger.d("Requesting permissions...")
                permissionLauncher.launch(PermissionConstants.RECORDING_PERMISSIONS)
            } else {
                Logger.d("Permissions already granted, updating state")
                viewModel.updatePermissionState(true)
            }
            return@LaunchedEffect
        }

        if (isRecording) {
            Logger.d("Recording active, connecting preview surface")
            previewController.setSurfaceProvider()
        } else {
            Logger.d("Recording idle, starting preview on Activity lifecycle")
            previewController.startPreview(
                lifecycleOwner = lifecycleOwner,
                videoCapture = null // Do not bind VideoCapture to Activity when idle
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding() // Ensures UI doesn't overlap status/navigation bars.
            .padding(16.dp)
    ) {
        Text(text = "Background Video Recorder")

        // Display the preview feed only if permissions are granted.
        if (uiState.permissionsGranted) {
            CameraPreview(
                previewView = previewView,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(vertical = 8.dp)
            )
        } else {
            // Fallback UI when permissions are missing.
            Text(text = "Please grant permissions to use the camera")
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = {
                permissionLauncher.launch(PermissionConstants.RECORDING_PERMISSIONS)
            }) {
                Text("Grant Permissions")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Start Recording button: Routes through ViewModel to RecordingManager.
        Button(
            onClick = {
                viewModel.onEvent(RecorderEvent.StartRecording, context)
            },
            enabled = uiState.permissionsGranted && uiState.recordingStatus == RecordingStatus.IDLE
        ) {
            Text("Start Recording")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Stop Recording button: Routes through ViewModel to RecordingManager.
        Button(
            onClick = {
                viewModel.onEvent(RecorderEvent.StopRecording)
            },
            enabled = uiState.permissionsGranted && uiState.recordingStatus == RecordingStatus.RECORDING
        ) {
            Text("Stop Recording")
        }
    }
}
