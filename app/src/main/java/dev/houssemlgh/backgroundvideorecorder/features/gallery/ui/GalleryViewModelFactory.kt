package dev.houssemlgh.backgroundvideorecorder.features.gallery.ui

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import dev.houssemlgh.backgroundvideorecorder.core.app.RecorderApplication

/**
 * Factory for creating [GalleryViewModel].
 */
class GalleryViewModelFactory(
    private val application: Application
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(GalleryViewModel::class.java)) {
            val appContainer = (application as RecorderApplication).container
            return GalleryViewModel(
                getVideosUseCase = appContainer.getVideosUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
