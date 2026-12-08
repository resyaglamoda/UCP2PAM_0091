package com.example.ternakku.uicontroller

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ternakku.view.HalamanLogin
import com.example.ternakku.view.HalamanRegister
import com.example.ternakku.view.HalamanHome
import com.example.ternakku.view.HalamanProfil
import com.example.ternakku.view.HalamanEntry
import com.example.ternakku.viewmodel.AuthViewModel
import com.example.ternakku.viewmodel.HewanViewModel
import com.example.ternakku.viewmodel.PenyediaViewModel

@Composable
fun PetaNavigasi(
    authViewModel: AuthViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    )
) {

    val navController = rememberNavController()

    val token by authViewModel.tokenFlow
        .collectAsStateWithLifecycle(
            initialValue = ""
        )

    val username by authViewModel.usernameFlow
        .collectAsStateWithLifecycle(
            initialValue = null
        )

    // PENGECEKAN SESI LOGIN DAN LOGOUT

    LaunchedEffect(token) {

        if (token == null) {

            val route = navController
                .currentDestination?.route

            if (
                route != null &&
                route != DestinasiLogin.route &&
                route != DestinasiRegister.route
            ) {

                navController.navigate(
                    DestinasiLogin.route
                ) {
                    popUpTo(navController.graph.id) {
                        inclusive = true
                    }

                    launchSingleTop = true
                }
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = DestinasiLogin.route
    ) {

        // =====================================
        // HALAMAN LOGIN
        // =====================================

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

        // =====================================
        // HALAMAN REGISTER
        // =====================================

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

        // =====================================
        // HALAMAN HOME
        // =====================================

        composable(DestinasiHome.route) {

            val hewanViewModel: HewanViewModel =
                viewModel(
                    factory = PenyediaViewModel.Factory
                )

            HalamanHome(
                viewModel = hewanViewModel,

                username = username.orEmpty()
                    .ifBlank { "Pengguna" },

                onTambahClick = {

                    navController.navigate(
                        DestinasiEntry.route
                    ) {
                        launchSingleTop = true
                    }
                },

                onDetailClick = { id ->

                    navController.navigate(
                        "${DestinasiDetail.route}/$id"
                    )
                },

                onProfilClick = {

                    navController.navigate(
                        DestinasiProfil.route
                    ) {
                        launchSingleTop = true
                    }
                }
            )
        }

        // =====================================
        // HALAMAN PROFIL
        // =====================================

        composable(DestinasiProfil.route) {

            HalamanProfil(
                viewModel = authViewModel,

                onHomeClick = {

                    navController.popBackStack(
                        DestinasiHome.route,
                        inclusive = false
                    )
                },

                onTambahClick = {

                    navController.navigate(
                        DestinasiEntry.route
                    ) {
                        launchSingleTop = true
                    }
                }
            )
        }

        // =====================================
        // HALAMAN TAMBAH HEWAN
        // =====================================

        composable(DestinasiEntry.route) {

            val hewanViewModel: HewanViewModel =
                viewModel(
                    factory = PenyediaViewModel.Factory
                )

            HalamanEntry(
                viewModel = hewanViewModel,

                onBack = {

                    navController.popBackStack()
                },

                onSaveSuccess = {

                    navController.popBackStack(
                        DestinasiHome.route,
                        inclusive = false
                    )
                }
            )
        }

        // =====================================
        // HALAMAN DETAIL SEMENTARA
        // =====================================

        composable(
            route = DestinasiDetail.routeWithArgs,

            arguments = listOf(
                navArgument(
                    DestinasiDetail.itemIdArg
                ) {
                    type = NavType.IntType
                }
            )
        ) {

            HalamanSementara(
                judul = "Detail Hewan",

                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // =====================================
        // HALAMAN EDIT SEMENTARA
        // =====================================

        composable(
            route = DestinasiEdit.routeWithArgs,

            arguments = listOf(
                navArgument(
                    DestinasiEdit.itemIdArg
                ) {
                    type = NavType.IntType
                }
            )
        ) {

            HalamanSementara(
                judul = "Edit Hewan",

                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

// =====================================
// HALAMAN SEMENTARA
// =====================================

@Composable
private fun HalamanSementara(
    judul: String,
    onBack: () -> Unit
) {

    Surface(
        modifier = Modifier.fillMaxSize(),

        color = MaterialTheme.colorScheme.background
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(24.dp),

            horizontalAlignment =
                Alignment.CenterHorizontally,

            verticalArrangement =
                Arrangement.Center
        ) {

            Text(
                text = judul,

                fontSize = 26.sp,

                color = MaterialTheme.colorScheme.primary
            )

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Text("Halaman sedang disiapkan")

            Spacer(
                modifier = Modifier.height(24.dp)
            )

            Button(onClick = onBack) {
                Text("Kembali")
            }
        }
    }
}