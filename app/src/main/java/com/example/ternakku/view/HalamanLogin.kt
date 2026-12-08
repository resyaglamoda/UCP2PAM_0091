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
fun HalamanLogin(
    viewModel: AuthViewModel,
    onLoginSuccess: () -> Unit,
    onRegisterClick: () -> Unit
) {

    val uiState by viewModel.uiState
        .collectAsStateWithLifecycle()

    var email by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var passwordVisible by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(uiState.isLoginSuccess) {
        if (uiState.isLoginSuccess) {
            viewModel.resetState()
            onLoginSuccess()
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

        horizontalAlignment = Alignment.CenterHorizontally,

        verticalArrangement = Arrangement.Center
    ) {

        Spacer(modifier = Modifier.height(24.dp))

        // LOGO TERNAKKU

        Image(
            painter = painterResource(
                id = R.drawable.logo_ternakku
            ),

            contentDescription = "Logo TernakKU",

            contentScale = ContentScale.Fit,

            modifier = Modifier
                .size(135.dp)
                .clip(RoundedCornerShape(28.dp))
        )

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "TernakKU",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Kelola ternak dengan mudah",
            fontSize = 15.sp,
            textAlign = TextAlign.Center,
            color = MaterialTheme
                .colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(36.dp))

        // INPUT EMAIL

        OutlinedTextField(
            value = email,

            onValueChange = {
                email = it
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

        Spacer(modifier = Modifier.height(16.dp))

        // INPUT PASSWORD

        OutlinedTextField(
            value = password,

            onValueChange = {
                password = it
            },

            label = {
                Text("Password")
            },

            placeholder = {
                Text("Masukkan password")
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

        // PESAN ERROR

        uiState.errorMessage?.let { message ->

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Text(
                text = message,
                color = MaterialTheme.colorScheme.error,
                fontSize = 13.sp,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        // TOMBOL LOGIN

        Button(
            onClick = {
                viewModel.login(email, password)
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
                    text = "Masuk",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // NAVIGASI REGISTER

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Belum punya akun?",
                fontSize = 14.sp
            )

            TextButton(
                onClick = {
                    viewModel.resetState()
                    onRegisterClick()
                },

                enabled = !uiState.isLoading
            ) {

                Text(
                    text = "Daftar",
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}