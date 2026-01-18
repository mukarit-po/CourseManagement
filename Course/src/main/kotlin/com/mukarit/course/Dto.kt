package com.mukarit.course

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.PositiveOrZero

data class CreateCourseRequest(
    @field:NotBlank(message = "Name is required")
    val name: String,
    @field:PositiveOrZero(message = "Price must be positive or zero")
    val price: Double
)

data class BuyCourseRequest(
    val id: Long,
    val userId: Long
)