package dev.houssemlgh.backgroundvideorecorder.features.recorder.ui.components

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import dev.houssemlgh.backgroundvideorecorder.ui.theme.BackgroundVideoRecorderTheme

@Composable
fun StopButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Red
        )
    ) {
        Text("Stop")
    }
}

@Preview(showBackground = true)
@Composable
fun StopButtonPreview() {
    BackgroundVideoRecorderTheme {
        StopButton(onClick = {})
    }
}
