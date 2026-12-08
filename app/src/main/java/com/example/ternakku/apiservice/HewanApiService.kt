package com.example.ternakku.apiservice

import com.example.ternakku.modeldata.DeleteResponse
import com.example.ternakku.modeldata.HewanDetailResponse
import com.example.ternakku.modeldata.HewanListResponse
import com.example.ternakku.modeldata.HewanRequest
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface HewanApiService {

    @GET("hewan")
    suspend fun getAllHewan(
        @Header("Authorization") token: String
    ): HewanListResponse

    @GET("hewan/{id}")
    suspend fun getDetailHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): HewanDetailResponse

    @POST("hewan")
    suspend fun tambahHewan(
        @Header("Authorization") token: String,
        @Body request: HewanRequest
    ): HewanDetailResponse

    @PUT("hewan/{id}")
    suspend fun updateHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body request: HewanRequest
    ): HewanDetailResponse

    @DELETE("hewan/{id}")
    suspend fun hapusHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): DeleteResponse
}