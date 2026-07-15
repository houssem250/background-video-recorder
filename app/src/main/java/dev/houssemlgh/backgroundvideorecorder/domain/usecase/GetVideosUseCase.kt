package dev.houssemlgh.backgroundvideorecorder.domain.usecase

import dev.houssemlgh.backgroundvideorecorder.domain.model.VideoFile
import dev.houssemlgh.backgroundvideorecorder.domain.repository.VideoRepository

/**
 * Domain-level use case for retrieving all recorded videos.
 *
 * This class provides a clean way for the UI layer to request the full list
 * of available recordings without knowledge of the underlying data sources.
 *
 * @property videoRepository The repository used to fetch video data.
 */
class GetVideosUseCase(
    private val videoRepository: VideoRepository
) {

    /**
     * Executes the retrieval of all video records.
     * @return A list of [VideoFile] objects representing all recordings.
     */
    suspend operator fun invoke(): List<VideoFile> {
        return videoRepository.getAllVideos()
    }
}
