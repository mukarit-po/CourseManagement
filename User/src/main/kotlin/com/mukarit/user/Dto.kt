package com.mukarit.user

data class CreateUserRequest(
    val name: String,
    val phoneNum: String
)

data class TopUpRequest(
    val id: Long,
    val amount: Double
)

data class UserDto(
    val id: Long?,
    val name: String,
    val phoneNum: String
)