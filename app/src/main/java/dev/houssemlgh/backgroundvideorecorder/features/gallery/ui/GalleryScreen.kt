package dev.houssemlgh.backgroundvideorecorder.features.gallery.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.houssemlgh.backgroundvideorecorder.features.shared.components.AppTopBar
import dev.houssemlgh.backgroundvideorecorder.ui.theme.TextSecondary
import androidx.compose.ui.tooling.preview.Preview
import dev.houssemlgh.backgroundvideorecorder.ui.theme.BackgroundVideoRecorderTheme

data class FakeVideoItem(
    val id: String,
    val name: String,
    val size: String,
    val date: String,
    val duration: String
)

val fakeVideos = listOf(
    FakeVideoItem("1", "Video_260711_013134.mp4", "45.32 MB", "13:32 - 11/07/2026", "01:09"),
    FakeVideoItem("2", "Screenshot_260711_013201.png", "1.35 MB", "13:32 - 11/07/2026", ""),
    FakeVideoItem("3", "Video_260711_014000.mp4", "120.5 MB", "13:40 - 11/07/2026", "05:22")
)

@Composable
fun GalleryScreen(
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            AppTopBar(
                title = "Gallery",
                showBack = true,
                onBackClick = onBackClick,
                windowInsets = WindowInsets(0, 0, 0, 0)
            )
        },
        contentWindowInsets = WindowInsets(0, 0, 0, 0)
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            items(fakeVideos) { video ->
                VideoListItem(video = video)
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = Color.White.copy(alpha = 0.1f)
                )
            }
        }
    }
}

@Composable
fun VideoListItem(video: FakeVideoItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Thumbnail placeholder
        Box(
            modifier = Modifier
                .size(80.dp, 60.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color.Black),
            contentAlignment = Alignment.BottomStart
        ) {
            if (video.duration.isNotEmpty()) {
                Text(
                    text = video.duration,
                    color = Color.White,
                    fontSize = 10.sp,
                    modifier = Modifier.padding(4.dp)
                )
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = video.name,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                maxLines = 1
            )
            Row {
                Text(text = "720P | ", color = TextSecondary, fontSize = 12.sp)
                Text(text = video.size, color = TextSecondary, fontSize = 12.sp)
            }
            Text(text = video.date, color = TextSecondary, fontSize = 12.sp)
        }

        IconButton(onClick = { /* TODO */ }) {
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "Options",
                tint = Color.White
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GalleryScreenPreview() {
    BackgroundVideoRecorderTheme {
        GalleryScreen(onBackClick = {})
    }
}

@Preview(showBackground = true)
@Composable
fun VideoListItemPreview() {
    BackgroundVideoRecorderTheme {
        VideoListItem(video = fakeVideos[0])
    }
}
