package com.slothy.core.network

import com.slothy.core.network.dto.AchievementDto
import com.slothy.core.network.dto.UserDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    // User endpoints
    @GET("users/{id}")
    suspend fun getUser(@Path("id") id: Int): UserDto

    @GET("users")
    suspend fun getUsers(): List<UserDto>

    // Posts used as achievements/motivational content
    @GET("posts/{id}")
    suspend fun getPost(@Path("id") id: Int): AchievementDto

    @GET("posts")
    suspend fun getPosts(@Query("userId") userId: Int? = null): List<AchievementDto>

    // Comments used as motivational quotes
    @GET("comments")
    suspend fun getComments(@Query("postId") postId: Int? = null): List<AchievementDto>
}
