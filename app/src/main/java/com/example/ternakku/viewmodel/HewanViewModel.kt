package com.example.ternakku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.modeldata.Hewan
import com.example.ternakku.modeldata.HewanRequest
import com.example.ternakku.repositori.HewanRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

data class HewanUiState(
    val isLoading: Boolean = false,
    val daftarHewan: List<Hewan> = emptyList(),
    val detailHewan: Hewan? = null,
    val searchQuery: String = "",
    val errorMessage: String? = null,
    val successMessage: String? = null,
    val isSuccess: Boolean = false
) {
    val filteredHewan: List<Hewan>
        get() = if (searchQuery.isBlank()) {
            daftarHewan
        } else {
            daftarHewan.filter {
                it.nama.contains(searchQuery, ignoreCase = true) ||
                        it.jenis.contains(searchQuery, ignoreCase = true)
            }
        }
}

class HewanViewModel(
    private val repository: HewanRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HewanUiState())

    val uiState: StateFlow<HewanUiState> =
        _uiState.asStateFlow()

    fun getAllHewan() {

        execute {
            val data = repository.getAllHewan()

            _uiState.update {
                it.copy(
                    daftarHewan = data,
                    isLoading = false
                )
            }
        }
    }

    fun getDetailHewan(id: Int) {

        execute {
            _uiState.update {
                it.copy(detailHewan = null)
            }

            val data = repository.getDetailHewan(id)

            _uiState.update {
                it.copy(
                    detailHewan = data,
                    isLoading = false
                )
            }
        }
    }

    fun searchHewan(query: String) {
        _uiState.update {
            it.copy(searchQuery = query)
        }
    }

    fun tambahHewan(
        nama: String,
        jenis: String,
        tanggalLahir: String,
        harga: String,
        status: String
    ) {

        val request = validateInput(
            nama,
            jenis,
            tanggalLahir,
            harga,
            status
        ) ?: return

        execute {
            val data = repository.tambahHewan(request)

            _uiState.update {
                it.copy(
                    daftarHewan = listOf(data) +
                            it.daftarHewan,
                    isLoading = false,
                    isSuccess = true,
                    successMessage =
                        "Data hewan berhasil ditambahkan"
                )
            }
        }
    }

    fun updateHewan(
        id: Int,
        nama: String,
        jenis: String,
        tanggalLahir: String,
        harga: String,
        status: String
    ) {

        val request = validateInput(
            nama,
            jenis,
            tanggalLahir,
            harga,
            status
        ) ?: return

        execute {
            val data = repository.updateHewan(
                id = id,
                request = request
            )

            _uiState.update { state ->
                state.copy(
                    daftarHewan = state.daftarHewan.map {
                        if (it.id == id) data else it
                    },
                    detailHewan = data,
                    isLoading = false,
                    isSuccess = true,
                    successMessage =
                        "Data hewan berhasil diperbarui"
                )
            }
        }
    }

    fun hapusHewan(id: Int) {

        execute {
            val success = repository.hapusHewan(id)

            if (!success) {
                throw IllegalStateException(
                    "Data hewan gagal dihapus"
                )
            }

            _uiState.update { state ->
                state.copy(
                    daftarHewan = state.daftarHewan.filter {
                        it.id != id
                    },
                    detailHewan = null,
                    isLoading = false,
                    isSuccess = true,
                    successMessage =
                        "Data hewan berhasil dihapus"
                )
            }
        }
    }

    private fun validateInput(
        nama: String,
        jenis: String,
        tanggalLahir: String,
        harga: String,
        status: String
    ): HewanRequest? {

        if (_uiState.value.isLoading) return null

        val hargaInt = harga.toIntOrNull()

        val error = when {
            nama.isBlank() ->
                "Nama hewan wajib diisi"

            jenis.isBlank() ->
                "Jenis hewan wajib diisi"

            hargaInt == null || hargaInt <= 0 ->
                "Harga harus berupa angka lebih dari 0"

            tanggalLahir.isNotBlank() &&
                    !isValidDate(tanggalLahir.trim()) ->
                "Tanggal harus valid dengan format YYYY-MM-DD"

            status !in listOf("tersedia", "terjual") ->
                "Status hewan tidak valid"

            else -> null
        }

        if (error != null) {
            _uiState.update {
                it.copy(
                    errorMessage = error,
                    successMessage = null,
                    isSuccess = false
                )
            }

            return null
        }

        return HewanRequest(
            nama = nama.trim(),
            jenis = jenis.trim(),
            tanggalLahir = tanggalLahir.trim()
                .ifBlank { null },
            harga = hargaInt!!,
            status = status
        )
    }

    private fun isValidDate(value: String): Boolean {
        if (!value.matches(
                Regex("\\d{4}-\\d{2}-\\d{2}")
            )
        ) return false

        val format = java.text.SimpleDateFormat(
            "yyyy-MM-dd",
            java.util.Locale.US
        )

        format.isLenient = false

        return try {
            format.parse(value) != null
        } catch (e: java.text.ParseException) {
            false
        }
    }

    private fun execute(
        action: suspend () -> Unit
    ) {

        if (_uiState.value.isLoading) return

        _uiState.update {
            it.copy(
                isLoading = true,
                errorMessage = null,
                successMessage = null,
                isSuccess = false
            )
        }

        viewModelScope.launch {

            try {
                action()

            } catch (e: CancellationException) {
                throw e

            } catch (e: HttpException) {

                val message = when (e.code()) {
                    401 -> "Sesi login berakhir. Silakan login kembali."
                    403 -> "Akses tidak diizinkan"
                    404 -> "Data hewan tidak ditemukan"
                    400 -> "Data yang dimasukkan tidak valid"
                    500 -> "Terjadi kesalahan pada server"
                    else -> "Terjadi kesalahan (${e.code()})"
                }

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = message
                    )
                }

            } catch (e: IOException) {

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage =
                            "Tidak dapat terhubung ke server"
                    )
                }

            } catch (e: Exception) {

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage =
                            e.message ?: "Terjadi kesalahan"
                    )
                }
            }
        }
    }

    fun resetMessage() {
        _uiState.update {
            it.copy(
                errorMessage = null,
                successMessage = null,
                isSuccess = false
            )
        }
    }
}