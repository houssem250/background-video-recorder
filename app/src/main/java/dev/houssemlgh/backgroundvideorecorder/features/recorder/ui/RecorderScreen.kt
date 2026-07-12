package dev.houssemlgh.backgroundvideorecorder.features.recorder.ui

import android.Manifest
import android.app.Application
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.houssemlgh.backgroundvideorecorder.core.utils.Logger
import dev.houssemlgh.backgroundvideorecorder.features.recorder.camera.CameraController
import dev.houssemlgh.backgroundvideorecorder.features.recorder.camera.CameraPreview

/**
 * The main UI component for the video recorder.
 * Now displays a live camera preview feed.
 */
@Composable
fun RecorderScreen(
    viewModel: RecorderViewModel = viewModel(
        factory = RecorderViewModelFactory(LocalContext.current.applicationContext as Application)
    )
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    val cameraController = remember {
        CameraController(context)
    }

    val previewView = remember {
        cameraController.createPreviewView()
    }

    val permissionsLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val cameraGranted = permissions[Manifest.permission.CAMERA] ?: false
        val audioGranted = permissions[Manifest.permission.RECORD_AUDIO] ?: false

        if (cameraGranted && audioGranted) {
            Logger.d("Permissions granted, starting camera preview")
            cameraController.startPreview(lifecycleOwner)
        } else {
            Logger.e("Permissions denied: Camera=$cameraGranted, Audio=$audioGranted")
        }
    }

    LaunchedEffect(Unit) {
        Logger.d("RecorderScreen launched, requesting permissions")
        permissionsLauncher.launch(
            arrayOf(
                Manifest.permission.CAMERA,
                Manifest.permission.RECORD_AUDIO
            )
        )
    }

    Column {
        Text(text = "Background Video Recorder")

        CameraPreview(previewView = previewView)

        Button(onClick = { viewModel.onEvent(RecorderEvent.StartRecording) }) {
            Text("Start Recording")
        }

        Button(onClick = { viewModel.onEvent(RecorderEvent.StopRecording) }) {
            Text("Stop Recording")
        }
    }
}
