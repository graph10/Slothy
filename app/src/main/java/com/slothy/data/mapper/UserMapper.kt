package com.slothy.data.mapper

import com.slothy.core.database.entity.UserEntity
import com.slothy.core.network.dto.UserDto
import com.slothy.domain.model.UserProfile

fun UserDto.toDomain(): UserProfile = UserProfile(
    id = this.id,
    name = this.name,
    username = this.username,
    email = this.email,
    phone = this.phone ?: "",
    website = this.website ?: "",
    avatarUrl = generateAvatarUrl(this.id),
    city = this.address?.city ?: ""
)

fun UserProfile.toEntity(): UserEntity = UserEntity(
    id = this.id,
    name = this.name,
    username = this.username,
    email = this.email,
    phone = this.phone,
    website = this.website,
    avatarUrl = this.avatarUrl,
    isSynced = true
)

fun UserEntity.toDomain(): UserProfile = UserProfile(
    id = this.id,
    name = this.name,
    username = this.username,
    email = this.email,
    phone = this.phone,
    website = this.website,
    avatarUrl = this.avatarUrl,
    city = ""
)

private fun generateAvatarUrl(userId: Int): String {
    return "https://i.pravatar.cc/300?img=$userId"
}
