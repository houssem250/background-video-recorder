package dev.houssemlgh.backgroundvideorecorder.data.mapper

import dev.houssemlgh.backgroundvideorecorder.data.local.entities.VideoEntity
import dev.houssemlgh.backgroundvideorecorder.domain.model.VideoFile

/**
 * Extension function to map VideoEntity to the domain model VideoFile.
 */
fun VideoEntity.toDomain() = VideoFile(
    id = id,
    name = name,
    path = path,
    durationMillis = durationMillis,
    sizeBytes = sizeBytes,
    createdAt = createdAt
)

/**
 * Extension function to map VideoFile domain model to VideoEntity.
 */
fun VideoFile.toEntity() = VideoEntity(
    id = id,
    name = name,
    path = path,
    durationMillis = durationMillis,
    sizeBytes = sizeBytes,
    createdAt = createdAt
)
