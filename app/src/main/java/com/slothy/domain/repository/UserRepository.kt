package com.slothy.domain.repository

import com.slothy.core.common.Result
import com.slothy.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface UserRepository {

    suspend fun fetchRemoteUser(userId: Int): Result<UserProfile>

    suspend fun fetchRemoteUsers(): Result<List<UserProfile>>

    fun getLocalUser(): Flow<UserProfile?>

    suspend fun saveUser(user: UserProfile)

    suspend fun updateUserName(name: String)

    suspend fun syncUser(userId: Int): Result<UserProfile>
}
