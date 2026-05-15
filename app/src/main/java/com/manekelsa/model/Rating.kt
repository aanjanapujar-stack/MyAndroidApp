package com.manekelsa.model

data class Rating(
    val id: String = "",
    val workerId: String = "",
    val residentId: String = "",
    val score: Int = 5,
    val comment: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
