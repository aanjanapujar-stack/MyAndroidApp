package com.manekelsa.domain.repository

import android.app.Activity
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val currentUser: FirebaseUser?
    fun observeAuthState(): Flow<FirebaseUser?>
    suspend fun startPhoneLogin(activity: Activity, phoneNumber: String)
    suspend fun verifyOtp(otp: String): Result<Unit>
    suspend fun logout()
}
