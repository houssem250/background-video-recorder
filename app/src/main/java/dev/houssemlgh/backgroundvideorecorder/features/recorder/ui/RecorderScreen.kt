package dev.houssemlgh.backgroundvideorecorder.features.recorder.ui

import android.app.Application
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.houssemlgh.backgroundvideorecorder.core.app.RecorderApplication
import dev.houssemlgh.backgroundvideorecorder.core.permissions.PermissionConstants
import dev.houssemlgh.backgroundvideorecorder.core.permissions.RecorderPermissionManager
import dev.houssemlgh.backgroundvideorecorder.core.utils.Logger
import dev.houssemlgh.backgroundvideorecorder.domain.model.RecordingStatus
import dev.houssemlgh.backgroundvideorecorder.features.recorder.ui.components.PreviewContainer
import dev.houssemlgh.backgroundvideorecorder.features.recorder.ui.components.RecordButton
import dev.houssemlgh.backgroundvideorecorder.features.shared.components.AppTopBar
import dev.houssemlgh.backgroundvideorecorder.features.shared.components.RecorderTopBarActions

/**
 * The main UI component for the video recorder screen.
 */
@Composable
fun RecorderScreen(
    onGalleryClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {},
    viewModel: RecorderViewModel = viewModel(
        factory = RecorderViewModelFactory(LocalContext.current.applicationContext as Application)
    )
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val uiState by viewModel.uiState.collectAsState()
    val isRecording = uiState.recordingStatus == RecordingStatus.RECORDING ||
                     uiState.recordingStatus == RecordingStatus.PAUSED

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
            Logger.d("Permissions granted via launcher, binding idle preview")
            if (!isRecording) {
                previewController.bindPreviewOnly(lifecycleOwner)
            }
        } else {
            Logger.e("Permissions denied via launcher")
        }
    }

    // Effect that handles the camera handoff based on recording state.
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

        when (uiState.recordingStatus) {
            RecordingStatus.RECORDING, RecordingStatus.PAUSED -> {
                Logger.d("Recording active/paused: reconnecting surface provider to Service-owned Preview")
                previewController.setSurfaceProvider()
            }
            else -> {
                Logger.d("Recording idle: Activity binding Preview-only")
                previewController.bindPreviewOnly(lifecycleOwner)
            }
        }
    }

    // Observe lifecycle to clean up the surface provider.
    DisposableEffect(lifecycleOwner, isRecording) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_STOP) {
                Logger.d("RecorderScreen ON_STOP: clearing surface provider")
                previewController.clearSurfaceProvider()
            } else if (event == Lifecycle.Event.ON_START) {
                if (isRecording) {
                    Logger.d("RecorderScreen ON_START (recording): reconnecting surface provider")
                    previewController.setSurfaceProvider()
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            Logger.d("RecorderScreen disposing: clearing surface provider")
            previewController.clearSurfaceProvider()
        }
    }

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Background Video Recorder",
                actions = {
                    RecorderTopBarActions(
                        onGalleryClick = onGalleryClick,
                        onSettingsClick = onSettingsClick
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Display the preview feed only if permissions are granted.
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                if (uiState.permissionsGranted) {
                    PreviewContainer(
                        previewView = previewView,
                        recordingStatus = uiState.recordingStatus,
                        recordingTime = uiState.recordingTime,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    // Fallback UI when permissions are missing.
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(text = "Please grant permissions to use the camera")
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = {
                            permissionLauncher.launch(PermissionConstants.RECORDING_PERMISSIONS)
                        }) {
                            Text("Grant Permissions")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Record Button - Central Control
            RecordButton(
                isRecording = isRecording,
                onClick = {
                    if (!isRecording) {
                        viewModel.onEvent(RecorderEvent.StartRecording, context)
                    } else {
                        viewModel.onEvent(RecorderEvent.StopRecording)
                    }
                }
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
