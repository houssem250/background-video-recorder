package dev.houssemlgh.backgroundvideorecorder.features.settings.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import dev.houssemlgh.backgroundvideorecorder.ui.theme.BackgroundVideoRecorderTheme
import dev.houssemlgh.backgroundvideorecorder.ui.theme.TextSecondary

@Composable
fun SettingItem(
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SettingItemPreview() {
    BackgroundVideoRecorderTheme {
        SettingItem(
            title = "Video Quality",
            subtitle = "High (1080p)"
        ) {}
    }
}
