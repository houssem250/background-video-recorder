package dev.houssemlgh.backgroundvideorecorder.features.recorder.ui

import android.app.Application
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.tooling.preview.Preview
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
import dev.houssemlgh.backgroundvideorecorder.features.recorder.ui.RecorderEvent
import dev.houssemlgh.backgroundvideorecorder.features.recorder.state.RecorderUiState
import dev.houssemlgh.backgroundvideorecorder.features.recorder.ui.components.PreviewContainer
import dev.houssemlgh.backgroundvideorecorder.features.recorder.ui.components.RecordButton
import dev.houssemlgh.backgroundvideorecorder.features.shared.components.AppTopBar
import dev.houssemlgh.backgroundvideorecorder.features.shared.components.RecorderTopBarActions
import dev.houssemlgh.backgroundvideorecorder.ui.theme.BackgroundVideoRecorderTheme

/**
 * CompositionLocal to provide a [RecorderUiState] for previews.
 */
val LocalRecorderUiState = compositionLocalOf<RecorderUiState?> { null }

/**
 * The main UI component for the video recorder screen.
 */
@Composable
fun RecorderScreen(
    modifier: Modifier = Modifier,
    onGalleryClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {},
    viewModel: RecorderViewModel? = null
) {
    val previewState = LocalRecorderUiState.current
    if (LocalInspectionMode.current) {
        val uiState = previewState ?: RecorderUiState()
        val context = LocalContext.current
        val previewView = remember { 
            if (uiState.permissionsGranted) PreviewView(context) else null 
        }
        
        RecorderScreenContent(
            uiState = uiState,
            previewView = previewView,
            onGalleryClick = onGalleryClick,
            onSettingsClick = onSettingsClick,
            onRecordClick = {},
            onGrantPermissionsClick = {},
            modifier = modifier
        )
        return
    }

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    
    val actualViewModel: RecorderViewModel = viewModel ?: viewModel(
        factory = RecorderViewModelFactory(context.applicationContext as Application)
    )
    
    val uiState by actualViewModel.uiState.collectAsState()
    val isRecording = uiState.recordingStatus == RecordingStatus.RECORDING ||
                     uiState.recordingStatus == RecordingStatus.PAUSED

    // Use the controllers from the AppContainer.
    val previewController = remember {
        try {
            (context.applicationContext as RecorderApplication).container.previewController
        } catch (e: Exception) {
            null
        }
    }

    // Prepare the PreviewView which will host the CameraX stream.
    val previewView = remember {
        previewController?.createPreviewView()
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
        actualViewModel.updatePermissionState(granted)

        if (granted) {
            Logger.d("Permissions granted via launcher, binding idle preview")
            if (!isRecording) {
                previewController?.bindPreviewOnly(lifecycleOwner)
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
                actualViewModel.updatePermissionState(true)
            }
            return@LaunchedEffect
        }

        when (uiState.recordingStatus) {
            RecordingStatus.RECORDING, RecordingStatus.PAUSED -> {
                Logger.d("Recording active/paused: reconnecting surface provider to Service-owned Preview")
                previewController?.setSurfaceProvider()
            }
            else -> {
                Logger.d("Recording idle: Activity binding Preview-only")
                previewController?.bindPreviewOnly(lifecycleOwner)
            }
        }
    }

    // Observe lifecycle to clean up the surface provider.
    DisposableEffect(lifecycleOwner, isRecording) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_STOP) {
                Logger.d("RecorderScreen ON_STOP: clearing surface provider")
                previewController?.clearSurfaceProvider()
            } else if (event == Lifecycle.Event.ON_START) {
                if (isRecording) {
                    Logger.d("RecorderScreen ON_START (recording): reconnecting surface provider")
                    previewController?.setSurfaceProvider()
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            Logger.d("RecorderScreen disposing: clearing surface provider")
            previewController?.clearSurfaceProvider()
        }
    }

    RecorderScreenContent(
        uiState = uiState,
        previewView = previewView,
        onGalleryClick = onGalleryClick,
        onSettingsClick = onSettingsClick,
        onRecordClick = {
            if (!isRecording) {
                actualViewModel.onEvent(RecorderEvent.StartRecording, context)
            } else {
                actualViewModel.onEvent(RecorderEvent.StopRecording)
            }
        },
        onGrantPermissionsClick = {
            permissionLauncher.launch(PermissionConstants.RECORDING_PERMISSIONS)
        },
        modifier = modifier
    )
}

@Composable
fun RecorderScreenContent(
    uiState: RecorderUiState,
    previewView: PreviewView?,
    onGalleryClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onRecordClick: () -> Unit,
    onGrantPermissionsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isRecording = uiState.recordingStatus == RecordingStatus.RECORDING ||
                     uiState.recordingStatus == RecordingStatus.PAUSED

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Background Video Recorder",
                windowInsets = WindowInsets(0, 0, 0, 0),
                actions = {
                    RecorderTopBarActions(
                        onGalleryClick = onGalleryClick,
                        onSettingsClick = onSettingsClick
                    )
                }
            )
        },
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        modifier = modifier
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
                    if (previewView != null) {
                        PreviewContainer(
                            previewView = previewView,
                            recordingStatus = uiState.recordingStatus,
                            recordingTime = uiState.recordingTime,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else if (LocalInspectionMode.current) {
                        // Placeholder for preview when PreviewView is not available
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.DarkGray),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Camera Preview Active",
                                color = Color.White
                            )
                        }
                    }
                } else {
                    // Fallback UI when permissions are missing.
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(text = "Please grant permissions to use the camera")
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = onGrantPermissionsClick) {
                            Text("Grant Permissions")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Record Button - Central Control
            RecordButton(
                isRecording = isRecording,
                onClick = onRecordClick
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RecorderScreenContentPreview() {
    BackgroundVideoRecorderTheme {
        RecorderScreenContent(
            uiState = RecorderUiState(
                permissionsGranted = true,
                recordingStatus = RecordingStatus.IDLE
            ),
            previewView = null,
            onGalleryClick = {},
            onSettingsClick = {},
            onRecordClick = {},
            onGrantPermissionsClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Permissions Granted - Idle")
@Composable
fun RecorderScreenPermissionsGrantedPreview() {
    val context = LocalContext.current
    val previewView = remember { PreviewView(context) }
    
    BackgroundVideoRecorderTheme {
        RecorderScreenContent(
            uiState = RecorderUiState(
                permissionsGranted = true,
                recordingStatus = RecordingStatus.IDLE
            ),
            previewView = previewView,
            onGalleryClick = {},
            onSettingsClick = {},
            onRecordClick = {},
            onGrantPermissionsClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Permissions Granted - Recording")
@Composable
fun RecorderScreenRecordingPreview() {
    val context = LocalContext.current
    val previewView = remember { PreviewView(context) }

    BackgroundVideoRecorderTheme {
        RecorderScreenContent(
            uiState = RecorderUiState(
                permissionsGranted = true,
                recordingStatus = RecordingStatus.RECORDING,
                recordingTime = "00:42"
            ),
            previewView = previewView,
            onGalleryClick = {},
            onSettingsClick = {},
            onRecordClick = {},
            onGrantPermissionsClick = {}
        )
    }
}
