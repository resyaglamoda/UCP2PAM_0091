package com.example.ternakku.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class HewanListResponse(
    val success: Boolean,
    val message: String,
    val data: List<Hewan> = emptyList()
)

@Serializable
data class HewanDetailResponse(
    val success: Boolean,
    val message: String,
    val data: Hewan
)

@Serializable
data class DeleteResponse(
    val success: Boolean,
    val message: String
)