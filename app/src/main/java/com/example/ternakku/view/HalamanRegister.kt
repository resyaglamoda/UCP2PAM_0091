package com.example.ternakku.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ternakku.R
import com.example.ternakku.viewmodel.AuthViewModel

@Composable
fun HalamanRegister(
    viewModel: AuthViewModel,
    onRegisterSuccess: () -> Unit,
    onLoginClick: () -> Unit
) {

    val uiState by viewModel.uiState
        .collectAsStateWithLifecycle()

    var username by remember {
        mutableStateOf("")
    }

    var email by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var confirmPassword by remember {
        mutableStateOf("")
    }

    var passwordVisible by remember {
        mutableStateOf(false)
    }

    var localError by remember {
        mutableStateOf<String?>(null)
    }

    LaunchedEffect(uiState.isRegisterSuccess) {

        if (uiState.isRegisterSuccess) {
            viewModel.resetState()
            onRegisterSuccess()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                MaterialTheme.colorScheme.background
            )
            .safeDrawingPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(28.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        // LOGO TERNAKKU

        Image(
            painter = painterResource(
                id = R.drawable.logo_ternakku
            ),

            contentDescription = "Logo TernakKU",

            contentScale = ContentScale.Fit,

            modifier = Modifier
                .size(110.dp)
                .clip(RoundedCornerShape(24.dp))
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Buat Akun",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Bergabung dengan TernakKU",
            fontSize = 14.sp,

            color = MaterialTheme
                .colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(28.dp))

        // INPUT USERNAME

        OutlinedTextField(
            value = username,

            onValueChange = {
                username = it
                localError = null
            },

            label = {
                Text("Username")
            },

            placeholder = {
                Text("Masukkan username")
            },

            singleLine = true,

            enabled = !uiState.isLoading,

            shape = RoundedCornerShape(12.dp),

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // INPUT EMAIL

        OutlinedTextField(
            value = email,

            onValueChange = {
                email = it
                localError = null
            },

            label = {
                Text("Email")
            },

            placeholder = {
                Text("Masukkan email")
            },

            singleLine = true,

            enabled = !uiState.isLoading,

            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),

            shape = RoundedCornerShape(12.dp),

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // INPUT PASSWORD

        OutlinedTextField(
            value = password,

            onValueChange = {
                password = it
                localError = null
            },

            label = {
                Text("Password")
            },

            placeholder = {
                Text("Minimal 8 karakter")
            },

            singleLine = true,

            enabled = !uiState.isLoading,

            visualTransformation =
                if (passwordVisible) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },

            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),

            trailingIcon = {

                TextButton(
                    onClick = {
                        passwordVisible = !passwordVisible
                    }
                ) {

                    Text(
                        if (passwordVisible) {
                            "Tutup"
                        } else {
                            "Lihat"
                        }
                    )
                }
            },

            shape = RoundedCornerShape(12.dp),

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // KONFIRMASI PASSWORD

        OutlinedTextField(
            value = confirmPassword,

            onValueChange = {
                confirmPassword = it
                localError = null
            },

            label = {
                Text("Konfirmasi Password")
            },

            placeholder = {
                Text("Masukkan ulang password")
            },

            singleLine = true,

            enabled = !uiState.isLoading,

            visualTransformation =
                if (passwordVisible) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },

            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),

            shape = RoundedCornerShape(12.dp),

            modifier = Modifier.fillMaxWidth()
        )

        // PESAN ERROR

        val errorMessage =
            localError ?: uiState.errorMessage

        errorMessage?.let { message ->

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Text(
                text = message,

                color = MaterialTheme
                    .colorScheme.error,

                fontSize = 13.sp,

                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(26.dp))

        // TOMBOL REGISTER

        Button(
            onClick = {

                localError = null
                viewModel.resetState()

                if (password != confirmPassword) {

                    localError =
                        "Konfirmasi password tidak sama"

                } else {

                    viewModel.register(
                        username = username,
                        email = email,
                        password = password
                    )
                }
            },

            enabled = !uiState.isLoading,

            shape = RoundedCornerShape(12.dp),

            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
        ) {

            if (uiState.isLoading) {

                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),

                    color = MaterialTheme
                        .colorScheme.onPrimary,

                    strokeWidth = 2.dp
                )

            } else {

                Text(
                    text = "Daftar",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // NAVIGASI LOGIN

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Sudah punya akun?",
                fontSize = 14.sp
            )

            TextButton(
                onClick = {
                    viewModel.resetState()
                    onLoginClick()
                },

                enabled = !uiState.isLoading
            ) {

                Text(
                    text = "Masuk",
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}