package com.manekelsa.domain.repository

import com.manekelsa.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun observeCurrentProfile(): Flow<UserProfile?>
    suspend fun saveProfile(profile: UserProfile): Result<Unit>
}
