package dev.houssemlgh.backgroundvideorecorder.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Collections
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    data object Record : BottomNavItem(
        route = Screen.Recorder.route,
        title = "Record",
        icon = Icons.Default.Videocam
    )

    data object Gallery : BottomNavItem(
        route = Screen.Gallery.route,
        title = "Gallery",
        icon = Icons.Default.Collections
    )

    data object Settings : BottomNavItem(
        route = Screen.Settings.route,
        title = "Settings",
        icon = Icons.Default.Settings
    )
}
