package com.example.ternakku.modeldata

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class Hewan(
    val id: Int,
    val nama: String,
    val jenis: String,

    @SerialName("tanggal_lahir")
    val tanggalLahir: String? = null,

    val harga: Int,
    val status: String = "tersedia",
    val createdAt: String? = null,
    val updatedAt: String? = null
)

@Serializable
data class HewanRequest(
    val nama: String,
    val jenis: String,

    @SerialName("tanggal_lahir")
    val tanggalLahir: String? = null,

    val harga: Int,
    val status: String = "tersedia"
)