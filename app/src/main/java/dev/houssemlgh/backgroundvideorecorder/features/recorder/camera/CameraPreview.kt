package dev.houssemlgh.backgroundvideorecorder.features.recorder.camera

import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.viewinterop.AndroidView
import dev.houssemlgh.backgroundvideorecorder.ui.theme.BackgroundVideoRecorderTheme

/**
 * Composable that displays the real camera preview using CameraX's PreviewView.
 */
@Composable
fun CameraPreview(
    previewView: PreviewView,
    modifier: Modifier = Modifier
) {
    AndroidView(
        modifier = modifier,
        factory = {
            previewView
        }
    )
}

@Preview(showBackground = true)
@Composable
fun CameraPreviewPreview() {
    BackgroundVideoRecorderTheme {
        val context = LocalContext.current
        val previewView = remember { PreviewView(context) }
        CameraPreview(
            previewView = previewView,
            modifier = Modifier.fillMaxSize()
        )
    }
}
