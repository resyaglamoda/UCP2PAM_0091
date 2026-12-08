package com.example.ternakku.repositori

import com.example.ternakku.apiservice.HewanApiService
import com.example.ternakku.modeldata.Hewan
import com.example.ternakku.modeldata.HewanRequest
import com.example.ternakku.utils.TokenManager

class HewanRepository(
    private val apiService: HewanApiService,
    private val tokenManager: TokenManager
) {

    private suspend fun getAuthorization(): String {

        val token = tokenManager.getToken()

        if (token.isNullOrBlank()) {
            throw IllegalStateException(
                "Sesi login tidak tersedia. Silakan login kembali."
            )
        }

        return "Bearer $token"
    }

    suspend fun getAllHewan(): List<Hewan> {

        return apiService.getAllHewan(
            token = getAuthorization()
        ).data
    }

    suspend fun getDetailHewan(id: Int): Hewan {

        return apiService.getDetailHewan(
            token = getAuthorization(),
            id = id
        ).data
    }

    suspend fun tambahHewan(
        request: HewanRequest
    ): Hewan {

        return apiService.tambahHewan(
            token = getAuthorization(),
            request = request
        ).data
    }

    suspend fun updateHewan(
        id: Int,
        request: HewanRequest
    ): Hewan {

        return apiService.updateHewan(
            token = getAuthorization(),
            id = id,
            request = request
        ).data
    }

    suspend fun hapusHewan(id: Int): Boolean {

        return apiService.hapusHewan(
            token = getAuthorization(),
            id = id
        ).success
    }
}