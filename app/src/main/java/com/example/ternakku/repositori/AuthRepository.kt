package com.example.ternakku.repositori

import com.example.ternakku.apiservice.AuthApiService
import com.example.ternakku.modeldata.LoginRequest
import com.example.ternakku.modeldata.LoginResponse
import com.example.ternakku.modeldata.RegisterRequest
import com.example.ternakku.modeldata.RegisterResponse
import com.example.ternakku.utils.TokenManager

class AuthRepository(
    private val apiService: AuthApiService,
    private val tokenManager: TokenManager
) {

    val tokenFlow = tokenManager.tokenFlow

    val usernameFlow = tokenManager.usernameFlow

    val emailFlow = tokenManager.emailFlow

    suspend fun login(
        email: String,
        password: String
    ): LoginResponse {

        val response = apiService.login(
            LoginRequest(
                email = email,
                password = password
            )
        )

        tokenManager.saveSession(
            token = response.token,
            username = response.user.username,
            email = response.user.email ?: email.trim()
        )

        return response
    }

    suspend fun register(
        username: String,
        email: String,
        password: String
    ): RegisterResponse {

        return apiService.register(
            RegisterRequest(
                username = username,
                email = email,
                password = password
            )
        )
    }

    suspend fun logout() {
        tokenManager.clearSession()
    }

    suspend fun getToken(): String? {
        return tokenManager.getToken()
    }
}