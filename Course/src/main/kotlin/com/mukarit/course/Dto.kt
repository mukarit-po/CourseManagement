package com.mukarit.course

data class CreateCourseRequest(
    val name: String,
    val price: Double
)

data class BuyCourseRequest(
    val id: Long,
    val userId: Long
)