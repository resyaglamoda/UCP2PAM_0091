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
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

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
        get() {

            val query = searchQuery.trim()

            return if (query.isBlank()) {

                daftarHewan

            } else {

                daftarHewan.filter { hewan ->

                    hewan.nama.contains(
                        query,
                        ignoreCase = true
                    ) ||

                            hewan.jenis.contains(
                                query,
                                ignoreCase = true
                            )
                }
            }
        }
}

class HewanViewModel(
    private val repository: HewanRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(HewanUiState())

    val uiState: StateFlow<HewanUiState> =
        _uiState.asStateFlow()

    // =====================================
    // READ: MENAMPILKAN SELURUH HEWAN
    // =====================================

    fun getAllHewan() {

        execute {

            val daftar = repository.getAllHewan()

            _uiState.update { state ->

                state.copy(
                    daftarHewan = daftar
                )
            }
        }
    }

    // =====================================
    // READ: MENAMPILKAN DETAIL HEWAN
    // =====================================

    fun getDetailHewan(id: Int) {

        if (_uiState.value.isLoading) return

        _uiState.update { state ->

            state.copy(
                detailHewan = null
            )
        }

        execute {

            val hewan = repository.getDetailHewan(id)

            _uiState.update { state ->

                state.copy(
                    detailHewan = hewan
                )
            }
        }
    }

    // =====================================
    // SEARCH: MENCARI HEWAN
    // =====================================

    fun searchHewan(query: String) {

        _uiState.update { state ->

            state.copy(
                searchQuery = query
            )
        }
    }

    // =====================================
    // CREATE: MENAMBAHKAN HEWAN
    // =====================================

    fun tambahHewan(
        nama: String,
        jenis: String,
        tanggalLahir: String,
        harga: String,
        status: String
    ) {

        if (_uiState.value.isLoading) return

        val request = buatRequest(
            nama = nama,
            jenis = jenis,
            tanggalLahir = tanggalLahir,
            harga = harga,
            status = status
        ) ?: return

        execute {

            val hewan = repository.tambahHewan(
                request
            )

            _uiState.update { state ->

                state.copy(
                    daftarHewan =
                        state.daftarHewan + hewan,

                    isSuccess = true,

                    successMessage =
                        "Hewan berhasil ditambahkan"
                )
            }
        }
    }

    // =====================================
    // UPDATE: MEMPERBARUI DATA HEWAN
    // =====================================

    fun updateHewan(
        id: Int,
        nama: String,
        jenis: String,
        tanggalLahir: String,
        harga: String,
        status: String
    ) {

        if (_uiState.value.isLoading) return

        val request = buatRequest(
            nama = nama,
            jenis = jenis,
            tanggalLahir = tanggalLahir,
            harga = harga,
            status = status
        ) ?: return

        execute {

            val hewanBaru = repository.updateHewan(
                id,
                request
            )

            _uiState.update { state ->

                state.copy(

                    daftarHewan =
                        state.daftarHewan.map { hewan ->

                            if (hewan.id == id) {
                                hewanBaru
                            } else {
                                hewan
                            }
                        },

                    detailHewan = hewanBaru,

                    isSuccess = true,

                    successMessage =
                        "Data hewan berhasil diperbarui"
                )
            }
        }
    }

    // =====================================
    // DELETE: MENGHAPUS HEWAN
    // =====================================

    fun hapusHewan(id: Int) {

        execute {

            val berhasil =
                repository.hapusHewan(id)

            if (!berhasil) {

                throw IllegalStateException(
                    "Hewan gagal dihapus"
                )
            }

            _uiState.update { state ->

                state.copy(

                    daftarHewan =
                        state.daftarHewan.filterNot {
                            it.id == id
                        },

                    detailHewan = null,

                    isSuccess = true,

                    successMessage =
                        "Hewan berhasil dihapus"
                )
            }
        }
    }

    // =====================================
    // VALIDASI FORMULIR HEWAN
    // =====================================

    private fun buatRequest(
        nama: String,
        jenis: String,
        tanggalLahir: String,
        harga: String,
        status: String
    ): HewanRequest? {

        val hargaInt = harga.trim().toIntOrNull()

        val tanggal = tanggalLahir.trim()

        val error = when {

            nama.isBlank() ->
                "Nama hewan wajib diisi"

            jenis.isBlank() ->
                "Jenis hewan wajib dipilih"

            tanggal.isBlank() ->
                "Tanggal lahir wajib dipilih"

            !tanggalValid(tanggal) ->
                "Tanggal lahir tidak valid atau melebihi hari ini"

            harga.isBlank() ->
                "Harga hewan wajib diisi"

            hargaInt == null ->
                "Harga harus berupa angka yang valid"

            hargaInt <= 0 ->
                "Harga harus lebih dari Rp0"

            status !in listOf(
                "tersedia",
                "terjual"
            ) ->
                "Status hewan tidak valid"

            else -> null
        }

        if (error != null) {

            _uiState.update { state ->

                state.copy(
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
            tanggalLahir = tanggal,
            harga = requireNotNull(hargaInt),
            status = status
        )
    }

    // =====================================
    // VALIDASI FORMAT TANGGAL
    // =====================================

    private fun tanggalValid(
        tanggal: String
    ): Boolean {

        if (
            !tanggal.matches(
                Regex("\\d{4}-\\d{2}-\\d{2}")
            )
        ) {
            return false
        }

        return try {

            val formatter = SimpleDateFormat(
                "yyyy-MM-dd",
                Locale.US
            ).apply {
                isLenient = false
            }

            val hasil = formatter.parse(tanggal)

            hasil != null &&

                    formatter.format(hasil) == tanggal &&

                    !hasil.after(Date())

        } catch (e: Exception) {

            false
        }
    }

    // =====================================
    // MENJALANKAN REQUEST API
    // =====================================

    private fun execute(
        block: suspend () -> Unit
    ) {

        if (_uiState.value.isLoading) return

        _uiState.update { state ->

            state.copy(
                isLoading = true,
                errorMessage = null,
                successMessage = null,
                isSuccess = false
            )
        }

        viewModelScope.launch {

            try {

                block()

            } catch (e: CancellationException) {

                throw e

            } catch (e: HttpException) {

                val pesan = when (e.code()) {

                    400 ->
                        "Data tidak valid. Periksa kembali formulir."

                    401 ->
                        "Sesi login tidak valid. Silakan login kembali."

                    403 ->
                        "Kamu tidak memiliki izin."

                    404 ->
                        "Data hewan tidak ditemukan."

                    500 ->
                        "Terjadi kesalahan pada server."

                    else ->
                        "Permintaan gagal (${e.code()})"
                }

                _uiState.update { state ->

                    state.copy(
                        errorMessage = pesan,
                        isSuccess = false
                    )
                }

            } catch (e: IOException) {

                _uiState.update { state ->

                    state.copy(

                        errorMessage =
                            "Tidak dapat terhubung ke server",

                        isSuccess = false
                    )
                }

            } catch (e: Exception) {

                _uiState.update { state ->

                    state.copy(

                        errorMessage =
                            e.message
                                ?: "Terjadi kesalahan",

                        isSuccess = false
                    )
                }

            } finally {

                _uiState.update { state ->

                    state.copy(
                        isLoading = false
                    )
                }
            }
        }
    }

    // =====================================
    // RESET PESAN
    // =====================================

    fun resetMessage() {

        _uiState.update { state ->

            state.copy(
                errorMessage = null,
                successMessage = null,
                isSuccess = false
            )
        }
    }
}