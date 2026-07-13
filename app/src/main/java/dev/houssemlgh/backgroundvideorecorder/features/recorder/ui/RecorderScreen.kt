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
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.graphicsLayer
import dev.houssemlgh.backgroundvideorecorder.core.permissions.PermissionConstants
import dev.houssemlgh.backgroundvideorecorder.core.permissions.RecorderPermissionManager
import dev.houssemlgh.backgroundvideorecorder.core.utils.Logger
import dev.houssemlgh.backgroundvideorecorder.core.app.RecorderApplication
import dev.houssemlgh.backgroundvideorecorder.domain.model.RecordingStatus
import dev.houssemlgh.backgroundvideorecorder.features.recorder.camera.CameraPreview

/**
 * The main UI component for the video recorder screen.
 *
 * This screen is responsible for:
 * 1. Displaying the live camera feed via [CameraPreview].
 * 2. Handling runtime permission requests for Camera, Audio, and Notifications.
 * 3. Providing user controls (buttons) to start and stop video recording.
 * 4. Managing the camera handoff between Activity (idle) and Service (recording).
 *
 * Camera ownership strategy:
 * - IDLE: Activity binds Preview-only via [PreviewController.bindPreviewOnly].
 * - RECORDING: Service owns the camera (Preview + VideoCapture).
 *   Activity only reconnects its SurfaceProvider to see the Service-produced frames.
 * - STOP: Service dies → Activity rebinds Preview-only for idle preview.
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
    //
    // When isRecording transitions:
    //   false → true:  Service already took over the camera and called setSurfaceProvider().
    //                  We just reconnect the surface provider as a safety measure.
    //   true → false:  Service died, camera is unbound.
    //                  Activity rebinds Preview-only for idle preview.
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
                // Service owns the camera. Just reconnect the surface provider
                // so the Activity's PreviewView displays the Service-produced frames.
                Logger.d("Recording active/paused: reconnecting surface provider to Service-owned Preview")
                previewController.setSurfaceProvider()
            }
            else -> {
                // Not recording: Activity owns the camera for idle preview.
                Logger.d("Recording idle: Activity binding Preview-only")
                previewController.bindPreviewOnly(lifecycleOwner)
            }
        }
    }

    // Observe lifecycle to clean up the surface provider when the Activity backgrounds (ON_STOP)
    // and reconnect it when coming back (ON_START) to prevent stale surfaces from freezing the camera pipeline.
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

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding() // Ensures UI doesn't overlap status/navigation bars.
            .padding(16.dp)
    ) {
        Text(
            text = "Background Video Recorder",
            style = androidx.compose.material3.MaterialTheme.typography.titleMedium,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // Display the preview feed only if permissions are granted.
        if (uiState.permissionsGranted) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(vertical = 8.dp)
            ) {
                CameraPreview(
                    previewView = previewView,
                    modifier = Modifier.fillMaxSize()
                )

                // Recording indicator overlay
                if (uiState.recordingStatus == RecordingStatus.RECORDING || uiState.recordingStatus == RecordingStatus.PAUSED) {
                    RecordingIndicator(
                        status = uiState.recordingStatus,
                        time = uiState.recordingTime,
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(16.dp)
                    )
                }
            }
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

        if (uiState.permissionsGranted) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)
            ) {
                when (uiState.recordingStatus) {
                    RecordingStatus.IDLE -> {
                        Button(
                            onClick = { viewModel.onEvent(RecorderEvent.StartRecording, context) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Start Recording")
                        }
                    }
                    RecordingStatus.RECORDING -> {
                        Button(
                            onClick = { viewModel.onEvent(RecorderEvent.PauseRecording) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Pause")
                        }
                        Button(
                            onClick = { viewModel.onEvent(RecorderEvent.StopRecording) },
                            modifier = Modifier.weight(1f),
                            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                containerColor = androidx.compose.ui.graphics.Color.Red
                            )
                        ) {
                            Text("Stop")
                        }
                    }
                    RecordingStatus.PAUSED -> {
                        Button(
                            onClick = { viewModel.onEvent(RecorderEvent.ResumeRecording) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Resume")
                        }
                        Button(
                            onClick = { viewModel.onEvent(RecorderEvent.StopRecording) },
                            modifier = Modifier.weight(1f),
                            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                containerColor = androidx.compose.ui.graphics.Color.Red
                            )
                        ) {
                            Text("Stop")
                        }
                    }
                    else -> {}
                }
            }
        }
    }
}

@Composable
private fun RecordingIndicator(
    status: RecordingStatus,
    time: String,
    modifier: Modifier = Modifier
) {
    val isPaused = status == RecordingStatus.PAUSED
    val infiniteTransition = rememberInfiniteTransition(label = "recording_indicator")
    val alpha by if (isPaused) {
        remember { mutableStateOf(1f) }
    } else {
        infiniteTransition.animateFloat(
            initialValue = 1f,
            targetValue = 0.2f,
            animationSpec = infiniteRepeatable(
                animation = tween(1000, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "alpha"
        )
    }

    androidx.compose.material3.Surface(
        modifier = modifier,
        shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp),
        color = androidx.compose.ui.graphics.Color.Black.copy(alpha = 0.6f),
        contentColor = androidx.compose.ui.graphics.Color.White
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)
        ) {
            // Red/Yellow dot
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .graphicsLayer(alpha = alpha)
                    .background(
                        color = if (isPaused) androidx.compose.ui.graphics.Color.Yellow else androidx.compose.ui.graphics.Color.Red,
                        shape = androidx.compose.foundation.shape.CircleShape
                    )
            )
            Text(
                text = if (isPaused) "PAUSED | $time" else "REC | $time",
                style = androidx.compose.material3.MaterialTheme.typography.bodyMedium,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            )
        }
    }
}
