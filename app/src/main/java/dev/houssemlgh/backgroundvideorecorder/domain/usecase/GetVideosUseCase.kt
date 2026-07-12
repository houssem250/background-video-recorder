package dev.houssemlgh.backgroundvideorecorder.domain.usecase

import dev.houssemlgh.backgroundvideorecorder.domain.model.VideoFile
import dev.houssemlgh.backgroundvideorecorder.domain.repository.VideoRepository

/**
 * Use case for retrieving the list of all recorded videos.
 */
class GetVideosUseCase(
    private val videoRepository: VideoRepository
) {

    suspend operator fun invoke(): List<VideoFile> {
        return videoRepository.getAllVideos()
    }
}
