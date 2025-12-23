package com.example.api_backend

data class LoginResponse(
    val success: Boolean,
    val user_id: Int,
    val role: String
)
