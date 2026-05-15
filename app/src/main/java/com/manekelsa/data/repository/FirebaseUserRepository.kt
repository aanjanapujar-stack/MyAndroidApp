package com.manekelsa.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.manekelsa.data.firebase.FirebaseCollections
import com.manekelsa.domain.repository.UserRepository
import com.manekelsa.model.UserProfile
import com.manekelsa.model.UserRole
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseUserRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) : UserRepository {
    override fun observeCurrentProfile(): Flow<UserProfile?> = callbackFlow {
        val uid = auth.currentUser?.uid
        if (uid == null) {
            trySend(null)
            close()
            return@callbackFlow
        }
        val registration = firestore.collection(FirebaseCollections.USERS)
            .document(uid)
            .addSnapshotListener { snapshot, _ ->
                val profile = snapshot?.toObject(UserProfileDto::class.java)?.toDomain(uid)
                trySend(profile)
            }
        awaitClose { registration.remove() }
    }

    override suspend fun saveProfile(profile: UserProfile): Result<Unit> = runCatching {
        val uid = auth.currentUser?.uid ?: error("ಲಾಗಿನ್ ಅಗತ್ಯವಿದೆ")
        firestore.collection(FirebaseCollections.USERS)
            .document(uid)
            .set(UserProfileDto.fromDomain(profile.copy(id = uid)))
            .await()
    }
}

data class UserProfileDto(
    val phoneNumber: String = "",
    val displayName: String = "",
    val role: String = UserRole.Resident.name,
    val area: String = "",
    val createdAt: Long = System.currentTimeMillis()
) {
    fun toDomain(id: String) = UserProfile(
        id = id,
        phoneNumber = phoneNumber,
        displayName = displayName,
        role = runCatching { UserRole.valueOf(role) }.getOrDefault(UserRole.Resident),
        area = area,
        createdAt = createdAt
    )

    companion object {
        fun fromDomain(profile: UserProfile) = UserProfileDto(
            phoneNumber = profile.phoneNumber,
            displayName = profile.displayName,
            role = profile.role.name,
            area = profile.area,
            createdAt = profile.createdAt
        )
    }
}
