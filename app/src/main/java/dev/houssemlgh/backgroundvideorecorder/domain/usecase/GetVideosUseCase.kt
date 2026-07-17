package dev.houssemlgh.backgroundvideorecorder.domain.usecase

import dev.houssemlgh.backgroundvideorecorder.domain.model.VideoItem
import dev.houssemlgh.backgroundvideorecorder.domain.repository.VideoRepository

/**
 * Use case to retrieve the list of recorded videos.
 */
class GetVideosUseCase(
    private val repository: VideoRepository
) {
    suspend operator fun invoke(): List<VideoItem> {
        return repository.getVideos()
    }
}
