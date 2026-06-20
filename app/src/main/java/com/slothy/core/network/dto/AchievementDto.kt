package com.slothy.core.network.dto

import kotlinx.serialization.Serializable

@Serializable
data class AchievementDto(
    val id: Int,
    val userId: Int,
    val title: String,
    val body: String
)
