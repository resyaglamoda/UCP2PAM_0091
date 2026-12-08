package com.example.ternakku.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: String,
    val username: String,
    val email: String? = null
)

@Serializable
data class LoginResponse(
    val message: String,
    val token: String,
    val user: User
)

@Serializable
data class RegisterResponse(
    val message: String,
    val data: User
)

@Serializable
data class ErrorResponse(
    val message: String
)