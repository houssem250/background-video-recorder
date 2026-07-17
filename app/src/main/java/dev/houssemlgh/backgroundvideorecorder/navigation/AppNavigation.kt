package dev.houssemlgh.backgroundvideorecorder.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import dev.houssemlgh.backgroundvideorecorder.features.home.ui.HomeScreen
import dev.houssemlgh.backgroundvideorecorder.ui.theme.BackgroundVideoRecorderTheme

/**
 * Handles the application's navigation logic.
 */
@Composable
fun AppNavigation() {
    HomeScreen()
}

@Preview(showBackground = true)
@Composable
fun AppNavigationPreview() {
    BackgroundVideoRecorderTheme {
        AppNavigation()
    }
}
