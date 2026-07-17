package dev.houssemlgh.backgroundvideorecorder.features.home.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import dev.houssemlgh.backgroundvideorecorder.features.gallery.ui.GalleryScreen
import dev.houssemlgh.backgroundvideorecorder.features.recorder.ui.RecorderScreen
import dev.houssemlgh.backgroundvideorecorder.features.settings.ui.SettingsScreen
import dev.houssemlgh.backgroundvideorecorder.navigation.BottomNavItem
import dev.houssemlgh.backgroundvideorecorder.navigation.Screen
import androidx.compose.runtime.CompositionLocalProvider
import dev.houssemlgh.backgroundvideorecorder.domain.model.RecordingStatus
import dev.houssemlgh.backgroundvideorecorder.features.recorder.state.RecorderUiState
import dev.houssemlgh.backgroundvideorecorder.features.recorder.ui.LocalRecorderUiState
import dev.houssemlgh.backgroundvideorecorder.ui.theme.BackgroundVideoRecorderTheme

@Composable
fun HomeScreen() {
    val navController = rememberNavController()
    HomeScreenContent(navController = navController)
}

@Composable
fun HomeScreenContent(
    navController: NavHostController
) {
    val items = listOf(
        BottomNavItem.Record,
        BottomNavItem.Gallery,
        BottomNavItem.Settings
    )

    Scaffold(
        bottomBar = {
            HomeBottomNavigation(navController = navController, items = items)
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Recorder.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Recorder.route) {
                RecorderScreen(
                    onGalleryClick = { navController.navigate(Screen.Gallery.route) },
                    onSettingsClick = { navController.navigate(Screen.Settings.route) }
                )
            }
            composable(Screen.Gallery.route) {
                GalleryScreen(
                    onBackClick = { navController.popBackStack() }
                )
            }
            composable(Screen.Settings.route) {
                SettingsScreen(
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}

@Composable
private fun HomeBottomNavigation(
    navController: NavHostController,
    items: List<BottomNavItem>
) {
    NavigationBar {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = navBackStackEntry?.destination
        items.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.title) },
                label = { Text(item.title) },
                selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    BackgroundVideoRecorderTheme {
        HomeScreen()
    }
}

@Preview(showBackground = true, name = "Home Screen - Permissions Granted")
@Composable
fun HomeScreenPermissionsGrantedPreview() {
    BackgroundVideoRecorderTheme {
        CompositionLocalProvider(
            LocalRecorderUiState provides RecorderUiState(
                permissionsGranted = true,
                recordingStatus = RecordingStatus.IDLE
            )
        ) {
            HomeScreenContent(navController = rememberNavController())
        }
    }
}
