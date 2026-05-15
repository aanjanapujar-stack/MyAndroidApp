package com.manekelsa.domain.repository

import android.net.Uri
import com.manekelsa.model.Rating
import com.manekelsa.model.SkillCategory
import com.manekelsa.model.Worker
import kotlinx.coroutines.flow.Flow

interface WorkerRepository {
    fun observeWorkers(area: String? = null, skill: SkillCategory? = null): Flow<List<Worker>>
    fun observeWorker(workerId: String): Flow<Worker?>
    fun observeAvailability(workerId: String): Flow<Boolean>
    suspend fun upsertWorker(worker: Worker, imageUri: Uri? = null): Result<String>
    suspend fun setAvailability(workerId: String, available: Boolean): Result<Unit>
    suspend fun addRating(rating: Rating): Result<Unit>
    suspend fun removeWorker(workerId: String): Result<Unit>
    suspend fun seedCategories()
}
