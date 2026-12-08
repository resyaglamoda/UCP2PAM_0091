package com.example.ternakku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.repositori.AuthRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

data class AuthUiState(
    val isLoading: Boolean = false,
    val isLoginSuccess: Boolean = false,
    val isRegisterSuccess: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null
)

class AuthViewModel(
    private val repository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())

    val uiState: StateFlow<AuthUiState> =
        _uiState.asStateFlow()

    val tokenFlow = repository.tokenFlow

    val usernameFlow = repository.usernameFlow

    val emailFlow = repository.emailFlow

    fun login(email: String, password: String) {

        if (_uiState.value.isLoading) return

        if (email.isBlank() || password.isBlank()) {
            _uiState.value = AuthUiState(
                errorMessage = "Email dan password wajib diisi"
            )
            return
        }

        viewModelScope.launch {

            _uiState.value = AuthUiState(
                isLoading = true
            )

            try {
                val response = repository.login(
                    email = email.trim(),
                    password = password
                )

                _uiState.value = AuthUiState(
                    isLoginSuccess = true,
                    successMessage = response.message
                )

            } catch (e: CancellationException) {
                throw e

            } catch (e: HttpException) {

                _uiState.value = AuthUiState(
                    errorMessage = if (e.code() == 401) {
                        "Email atau password salah"
                    } else {
                        "Login gagal (${e.code()})"
                    }
                )

            } catch (e: IOException) {

                _uiState.value = AuthUiState(
                    errorMessage = "Tidak dapat terhubung ke server"
                )

            } catch (e: Exception) {

                _uiState.value = AuthUiState(
                    errorMessage = e.message ?: "Login gagal"
                )
            }
        }
    }

    fun register(
        username: String,
        email: String,
        password: String
    ) {

        if (_uiState.value.isLoading) return

        val error = when {
            username.isBlank() ||
                    email.isBlank() ||
                    password.isBlank() ->
                "Semua kolom wajib diisi"

            username.trim().length < 3 ->
                "Username minimal 3 karakter"

            username.trim().any { it.isWhitespace() } ->
                "Username tidak boleh mengandung spasi"

            !android.util.Patterns.EMAIL_ADDRESS
                .matcher(email.trim()).matches() ->
                "Format email tidak valid"

            password.length < 8 ->
                "Password minimal 8 karakter"

            else -> null
        }

        if (error != null) {
            _uiState.value = AuthUiState(
                errorMessage = error
            )
            return
        }

        viewModelScope.launch {

            _uiState.value = AuthUiState(
                isLoading = true
            )

            try {
                val response = repository.register(
                    username = username.trim(),
                    email = email.trim(),
                    password = password
                )

                _uiState.value = AuthUiState(
                    isRegisterSuccess = true,
                    successMessage = response.message
                )

            } catch (e: CancellationException) {
                throw e

            } catch (e: HttpException) {

                _uiState.value = AuthUiState(
                    errorMessage = "Registrasi gagal (${e.code()}). Periksa data akun."
                )

            } catch (e: IOException) {

                _uiState.value = AuthUiState(
                    errorMessage = "Tidak dapat terhubung ke server"
                )

            } catch (e: Exception) {

                _uiState.value = AuthUiState(
                    errorMessage = e.message ?: "Registrasi gagal"
                )
            }
        }
    }

    fun logout() {

        if (_uiState.value.isLoading) return

        viewModelScope.launch {

            _uiState.value = AuthUiState(
                isLoading = true
            )

            try {
                repository.logout()
                _uiState.value = AuthUiState()

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {

                _uiState.value = AuthUiState(
                    errorMessage = "Logout gagal"
                )
            }
        }
    }

    fun resetState() {
        _uiState.value = AuthUiState()
    }
}