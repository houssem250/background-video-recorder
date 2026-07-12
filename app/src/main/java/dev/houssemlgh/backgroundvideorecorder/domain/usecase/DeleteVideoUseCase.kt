package dev.houssemlgh.backgroundvideorecorder.domain.usecase

import dev.houssemlgh.backgroundvideorecorder.domain.repository.VideoRepository

/**
 * Domain-level use case for deleting a video from the system.
 *
 * This class encapsulates the business logic for video removal, ensuring that
 * both the metadata in the repository and (eventually) the physical file are handled.
 *
 * @property videoRepository The repository used to perform the deletion.
 */
class DeleteVideoUseCase(
    private val videoRepository: VideoRepository
) {

    /**
     * Executes the deletion of a video record.
     * @param videoId The unique ID of the video to be removed.
     */
    suspend operator fun invoke(videoId: Long) {
        videoRepository.deleteVideo(videoId)
    }
}
