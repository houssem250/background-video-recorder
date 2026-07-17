package dev.houssemlgh.backgroundvideorecorder.features.gallery.ui

import dev.houssemlgh.backgroundvideorecorder.domain.model.VideoItem

/**
 * UI State for the Gallery screen.
 */
data class GalleryUiState(
    val videos: List<VideoItem> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
