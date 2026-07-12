package dev.houssemlgh.backgroundvideorecorder.domain.usecase

import dev.houssemlgh.backgroundvideorecorder.domain.repository.VideoRepository

/**
 * Use case for deleting a specific video.
 */
class DeleteVideoUseCase(
    private val videoRepository: VideoRepository
) {

    suspend operator fun invoke(videoId: Long) {
        videoRepository.deleteVideo(videoId)
    }
}
