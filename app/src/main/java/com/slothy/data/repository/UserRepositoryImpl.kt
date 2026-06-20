package com.slothy.data.repository

import com.slothy.core.common.Result
import com.slothy.core.database.dao.UserDao
import com.slothy.core.network.ApiService
import com.slothy.core.network.NetworkResult
import com.slothy.core.network.handleApi
import com.slothy.data.mapper.toDomain
import com.slothy.data.mapper.toEntity
import com.slothy.domain.model.UserProfile
import com.slothy.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val userDao: UserDao
) : UserRepository {

    override suspend fun fetchRemoteUser(userId: Int): Result<UserProfile> {
        return when (val result = handleApi { apiService.getUser(userId) }) {
            is NetworkResult.Success -> Result.Success(result.data.toDomain())
            is NetworkResult.Error -> Result.Error("HTTP ${result.code}: ${result.message}")
            is NetworkResult.Exception -> Result.Error(
                result.throwable.localizedMessage ?: "Network error"
            )
        }
    }

    override suspend fun fetchRemoteUsers(): Result<List<UserProfile>> {
        return when (val result = handleApi { apiService.getUsers() }) {
            is NetworkResult.Success -> Result.Success(result.data.map { it.toDomain() })
            is NetworkResult.Error -> Result.Error("HTTP ${result.code}: ${result.message}")
            is NetworkResult.Exception -> Result.Error(
                result.throwable.localizedMessage ?: "Network error"
            )
        }
    }

    override fun getLocalUser(): Flow<UserProfile?> {
        return userDao.getUser().map { it?.toDomain() }
    }

    override suspend fun saveUser(user: UserProfile) {
        userDao.insert(user.toEntity())
    }

    override suspend fun updateUserName(name: String) {
        val current = userDao.getUserSync()
        if (current != null) {
            userDao.insert(current.copy(name = name))
        }
    }

    override suspend fun syncUser(userId: Int): Result<UserProfile> {
        return when (val result = handleApi { apiService.getUser(userId) }) {
            is NetworkResult.Success -> {
                val user = result.data.toDomain()
                saveUser(user)
                Result.Success(user)
            }
            is NetworkResult.Error -> Result.Error("HTTP ${result.code}: ${result.message}")
            is NetworkResult.Exception -> {
                val localUser = userDao.getUserSync()
                if (localUser != null) {
                    Result.Success(localUser.toDomain())
                } else {
                    Result.Error(result.throwable.localizedMessage ?: "Network error")
                }
            }
        }
    }
}
