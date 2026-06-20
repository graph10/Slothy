package com.slothy.domain.model

data class UserProfile(
    val id: Int,
    val name: String,
    val username: String,
    val email: String,
    val phone: String,
    val website: String,
    val avatarUrl: String,
    val city: String
)
