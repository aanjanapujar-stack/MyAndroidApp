package com.manekelsa.model

data class UserProfile(
    val id: String = "",
    val phoneNumber: String = "",
    val displayName: String = "",
    val role: UserRole = UserRole.Resident,
    val area: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

enum class UserRole {
    Resident,
    Worker,
    Admin
}
