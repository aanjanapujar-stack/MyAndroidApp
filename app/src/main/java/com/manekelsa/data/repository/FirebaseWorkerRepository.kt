package com.manekelsa.data.repository

import android.net.Uri
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.storage.FirebaseStorage
import com.manekelsa.data.firebase.FirebaseCollections
import com.manekelsa.domain.repository.WorkerRepository
import com.manekelsa.model.Category
import com.manekelsa.model.Rating
import com.manekelsa.model.SkillCategory
import com.manekelsa.model.Worker
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseWorkerRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore,
    private val database: FirebaseDatabase,
    private val storage: FirebaseStorage
) : WorkerRepository {
    override fun observeWorkers(area: String?, skill: SkillCategory?): Flow<List<Worker>> = callbackFlow {
        var query: Query = firestore.collection(FirebaseCollections.WORKERS)
            .whereEqualTo("verified", true)
            .orderBy("createdAt", Query.Direction.DESCENDING)
        if (!area.isNullOrBlank()) query = query.whereEqualTo("area", area)
        if (skill != null) query = query.whereEqualTo("skillKey", skill.key)

        val registration = query.addSnapshotListener { snapshot, _ ->
            val workers = snapshot?.documents.orEmpty().mapNotNull { doc ->
                doc.toObject(WorkerDto::class.java)?.toDomain(doc.id)
            }
            trySend(workers)
        }
        awaitClose { registration.remove() }
    }

    override fun observeWorker(workerId: String): Flow<Worker?> = callbackFlow {
        val registration = firestore.collection(FirebaseCollections.WORKERS)
            .document(workerId)
            .addSnapshotListener { snapshot, _ ->
                trySend(snapshot?.toObject(WorkerDto::class.java)?.toDomain(workerId))
            }
        awaitClose { registration.remove() }
    }

    override fun observeAvailability(workerId: String): Flow<Boolean> = callbackFlow {
        val reference = database.getReference(FirebaseCollections.AVAILABILITY).child(workerId)
        reference.keepSynced(true)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                trySend(snapshot.child("availableToday").getValue(Boolean::class.java) ?: false)
            }

            override fun onCancelled(error: DatabaseError) {
                trySend(false)
            }
        }
        reference.addValueEventListener(listener)
        awaitClose { reference.removeEventListener(listener) }
    }

    override suspend fun upsertWorker(worker: Worker, imageUri: Uri?): Result<String> = runCatching {
        val uid = auth.currentUser?.uid ?: error("ಲಾಗಿನ್ ಅಗತ್ಯವಿದೆ")
        val workers = firestore.collection(FirebaseCollections.WORKERS)
        val document = if (worker.id.isBlank()) workers.document() else workers.document(worker.id)
        val uploadedPhotoUrl = imageUri?.let { uploadProfileImage(uid, it) } ?: worker.photoUrl
        val savedWorker = worker.copy(
            id = document.id,
            userId = uid,
            photoUrl = uploadedPhotoUrl,
            isVerified = true
        )
        document.set(WorkerDto.fromDomain(savedWorker)).await()
        setAvailability(document.id, savedWorker.isAvailableToday).getOrThrow()
        document.id
    }

    override suspend fun setAvailability(workerId: String, available: Boolean): Result<Unit> = runCatching {
        database.getReference(FirebaseCollections.AVAILABILITY)
            .child(workerId)
            .setValue(mapOf("availableToday" to available, "updatedAt" to System.currentTimeMillis()))
            .await()
        firestore.collection(FirebaseCollections.WORKERS)
            .document(workerId)
            .update("availableToday", available)
            .await()
    }

    override suspend fun addRating(rating: Rating): Result<Unit> = runCatching {
        val uid = auth.currentUser?.uid ?: error("ಲಾಗಿನ್ ಅಗತ್ಯವಿದೆ")
        val ratingDocument = firestore.collection(FirebaseCollections.RATINGS).document()
        val saved = rating.copy(id = ratingDocument.id, residentId = uid)
        ratingDocument.set(saved).await()
        recomputeWorkerRating(saved.workerId)
    }

    override suspend fun removeWorker(workerId: String): Result<Unit> = runCatching {
        firestore.collection(FirebaseCollections.WORKERS).document(workerId).delete().await()
        database.getReference(FirebaseCollections.AVAILABILITY).child(workerId).removeValue().await()
    }

    override suspend fun seedCategories() {
        SkillCategory.entries.forEach { skill ->
            firestore.collection(FirebaseCollections.CATEGORIES)
                .document(skill.key)
                .set(Category(skill.key, skill.kannadaName, skill.englishName, true))
                .await()
        }
    }

    private suspend fun uploadProfileImage(uid: String, uri: Uri): String {
        val reference = storage.reference
            .child(FirebaseCollections.PROFILE_IMAGES)
            .child(uid)
            .child("${System.currentTimeMillis()}.jpg")
        reference.putFile(uri).await()
        return reference.downloadUrl.await().toString()
    }

    private suspend fun recomputeWorkerRating(workerId: String) {
        val snapshot = firestore.collection(FirebaseCollections.RATINGS)
            .whereEqualTo("workerId", workerId)
            .get()
            .await()
        val scores = snapshot.documents.mapNotNull { it.getLong("score")?.toInt() }
        val average = if (scores.isEmpty()) 0.0 else scores.average()
        firestore.collection(FirebaseCollections.WORKERS)
            .document(workerId)
            .update(mapOf("ratingAverage" to average, "ratingCount" to scores.size))
            .await()
    }
}

data class WorkerDto(
    val userId: String = "",
    val fullName: String = "",
    val skillKey: String = SkillCategory.HouseHelp.key,
    val dailyRate: Int = 0,
    val area: String = "",
    val phoneNumber: String = "",
    val photoUrl: String = "",
    val distanceKm: Int = 0,
    val experienceYears: Int = 0,
    val descriptionKannada: String = "",
    val extraSkillsKannada: String = "",
    val availableToday: Boolean = false,
    val ratingAverage: Double = 0.0,
    val ratingCount: Int = 0,
    val verified: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
) {
    fun toDomain(id: String) = Worker(
        id = id,
        userId = userId,
        fullName = fullName,
        skillKey = skillKey,
        dailyRate = dailyRate,
        area = area,
        phoneNumber = phoneNumber,
        photoUrl = photoUrl,
        distanceKm = distanceKm,
        experienceYears = experienceYears,
        descriptionKannada = descriptionKannada,
        extraSkillsKannada = extraSkillsKannada,
        isAvailableToday = availableToday,
        ratingAverage = ratingAverage,
        ratingCount = ratingCount,
        isVerified = verified,
        createdAt = createdAt
    )

    companion object {
        fun fromDomain(worker: Worker) = WorkerDto(
            userId = worker.userId,
            fullName = worker.fullName,
            skillKey = worker.skillKey,
            dailyRate = worker.dailyRate,
            area = worker.area,
            phoneNumber = worker.phoneNumber,
            photoUrl = worker.photoUrl,
            distanceKm = worker.distanceKm,
            experienceYears = worker.experienceYears,
            descriptionKannada = worker.descriptionKannada,
            extraSkillsKannada = worker.extraSkillsKannada,
            availableToday = worker.isAvailableToday,
            ratingAverage = worker.ratingAverage,
            ratingCount = worker.ratingCount,
            verified = worker.isVerified,
            createdAt = worker.createdAt
        )
    }
}
