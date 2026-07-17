package dev.houssemlgh.backgroundvideorecorder.features.settings.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import dev.houssemlgh.backgroundvideorecorder.features.settings.ui.components.SettingItem
import dev.houssemlgh.backgroundvideorecorder.features.settings.ui.components.SettingSwitch
import dev.houssemlgh.backgroundvideorecorder.features.shared.components.AppTopBar
import dev.houssemlgh.backgroundvideorecorder.ui.theme.BackgroundVideoRecorderTheme

@Composable
fun SettingsScreen(
    onBackClick: () -> Unit
) {
    var frontCamera by remember { mutableStateOf(false) }
    var floatingControl by remember { mutableStateOf(true) }
    var displayTouchActions by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Settings",
                showBack = true,
                onBackClick = onBackClick,
                windowInsets = WindowInsets(0, 0, 0, 0)
            )
        },
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            SettingSwitch(
                title = "Front camera",
                subtitle = "Display the camera when recording begins.",
                checked = frontCamera,
                onCheckedChange = { frontCamera = it }
            )

            SettingSwitch(
                title = "Floating control",
                subtitle = "On",
                checked = floatingControl,
                onCheckedChange = { floatingControl = it }
            )

            SettingItem(
                title = "Audio recording",
                subtitle = "Device & Microphone",
                onClick = { /* TODO */ }
            )

            SettingItem(
                title = "Video quality",
                subtitle = "720P",
                onClick = { /* TODO */ }
            )

            SettingItem(
                title = "Recording duration",
                subtitle = "Unlimited",
                onClick = { /* TODO */ }
            )

            SettingItem(
                title = "Direction",
                subtitle = "Auto",
                onClick = { /* TODO */ }
            )

            SettingItem(
                title = "Countdown time",
                subtitle = "3s",
                onClick = { /* TODO */ }
            )

            SettingSwitch(
                title = "Display touch actions",
                subtitle = "Off",
                checked = displayTouchActions,
                onCheckedChange = { displayTouchActions = it }
            )

            SettingItem(
                title = "Video path",
                subtitle = "Internal storage/Movies/BackgroundRecorder",
                onClick = { /* TODO */ }
            )

            SettingItem(
                title = "Share app",
                subtitle = "Share the app with your friends.",
                onClick = { /* TODO */ }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SettingsScreenPreview() {
    BackgroundVideoRecorderTheme {
        SettingsScreen(onBackClick = {})
    }
}
