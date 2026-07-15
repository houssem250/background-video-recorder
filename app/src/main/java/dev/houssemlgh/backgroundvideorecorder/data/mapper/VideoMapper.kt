package dev.houssemlgh.backgroundvideorecorder.data.mapper

import dev.houssemlgh.backgroundvideorecorder.data.local.entities.VideoEntity
import dev.houssemlgh.backgroundvideorecorder.domain.model.VideoFile

/**
 * Data mapping utilities for video records.
 *
 * These extension functions facilitate the conversion between database entities
 * and domain models, ensuring that each layer only works with the data it needs.
 */

/**
 * Converts a [VideoEntity] (Database) to a [VideoFile] (Domain).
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
 * Converts a [VideoFile] (Domain) to a [VideoEntity] (Database).
 */
fun VideoFile.toEntity() = VideoEntity(
    id = id,
    name = name,
    path = path,
    durationMillis = durationMillis,
    sizeBytes = sizeBytes,
    createdAt = createdAt
)
