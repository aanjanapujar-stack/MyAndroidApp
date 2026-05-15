package com.manekelsa.model

data class Worker(
    val id: String = "",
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
    val isAvailableToday: Boolean = false,
    val ratingAverage: Double = 0.0,
    val ratingCount: Int = 0,
    val isVerified: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
) {
    val skill: SkillCategory get() = SkillCategory.fromKey(skillKey)
}
