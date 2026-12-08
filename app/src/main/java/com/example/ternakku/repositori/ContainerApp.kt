package com.example.ternakku.repositori

import android.content.Context
import com.example.ternakku.apiservice.RetrofitClient
import com.example.ternakku.utils.TokenManager

interface ContainerApp {

    val authRepository: AuthRepository

    val hewanRepository: HewanRepository
}

class DefaultContainerApp(
    context: Context
) : ContainerApp {

    private val tokenManager =
        TokenManager(context.applicationContext)

    override val authRepository: AuthRepository by lazy {

        AuthRepository(
            apiService = RetrofitClient.authApiService,
            tokenManager = tokenManager
        )
    }

    override val hewanRepository: HewanRepository by lazy {

        HewanRepository(
            apiService = RetrofitClient.hewanApiService,
            tokenManager = tokenManager
        )
    }
}