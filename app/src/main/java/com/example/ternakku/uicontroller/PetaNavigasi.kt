package com.example.ternakku.uicontroller

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ternakku.view.HalamanLogin
import com.example.ternakku.view.HalamanRegister
import com.example.ternakku.viewmodel.AuthViewModel
import com.example.ternakku.viewmodel.PenyediaViewModel

@Composable
fun PetaNavigasi(
    authViewModel: AuthViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    )
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = DestinasiLogin.route
    ) {

        composable(DestinasiLogin.route) {

            HalamanLogin(
                viewModel = authViewModel,

                onLoginSuccess = {
                    navController.navigate(
                        DestinasiHome.route
                    ) {
                        popUpTo(DestinasiLogin.route) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },

                onRegisterClick = {
                    navController.navigate(
                        DestinasiRegister.route
                    )
                }
            )
        }

        composable(DestinasiRegister.route) {

            HalamanRegister(
                viewModel = authViewModel,

                onRegisterSuccess = {
                    navController.popBackStack()
                },

                onLoginClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(DestinasiHome.route) {

            val username by authViewModel.usernameFlow
                .collectAsStateWithLifecycle(
                    initialValue = null
                )

            val token by authViewModel.tokenFlow
                .collectAsStateWithLifecycle(
                    initialValue = ""
                )

            val authState by authViewModel.uiState
                .collectAsStateWithLifecycle()

            LaunchedEffect(token) {
                if (token == null) {
                    navController.navigate(
                        DestinasiLogin.route
                    ) {
                        popUpTo(DestinasiHome.route) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        MaterialTheme.colorScheme.background
                    )
                    .safeDrawingPadding()
                    .padding(24.dp),

                horizontalAlignment =
                    Alignment.CenterHorizontally,

                verticalArrangement =
                    Arrangement.Center
            ) {

                Text(
                    text = "🐄",
                    fontSize = 70.sp
                )

                Spacer(
                    modifier = Modifier.height(20.dp)
                )

                Text(
                    text = "TernakKU",
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                Text(
                    text = "Selamat datang, ${username.orEmpty()}!",
                    fontSize = 20.sp
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(
                    text = "Login berhasil!",
                    color = MaterialTheme.colorScheme.primary
                )

                authState.errorMessage?.let {
                    Text(
                        text = it,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Spacer(
                    modifier = Modifier.height(30.dp)
                )

                Button(
                    onClick = {
                        authViewModel.logout()
                    },
                    enabled = !authState.isLoading
                ) {
                    Text("Logout")
                }
            }
        }
    }
}