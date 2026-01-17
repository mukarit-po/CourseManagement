package com.mukarit.payment

data class UserDto(
    val id: Long,
    val name: String,
    val phoneNum: String
)

data class CourseDto(
    val id: Long,
    val name: String,
    val price: Double,
    val userId: Long?
)

data class PaymentRequest(
    val id: Long,
    val amount: Double
)

data class BuyCourseRequest(
    val id: Long,
    val userId: Long
)

data class PaymentDto(
    val id: Long,
    val amount: Double,
    val courseId: Long,
    val userId: Long
)