package com.example.ternakku.uicontroller

import androidx.compose.runtime.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import com.example.ternakku.view.HalamanLogin
import com.example.ternakku.view.HalamanRegister
import com.example.ternakku.view.HalamanHome
import com.example.ternakku.view.HalamanProfil
import com.example.ternakku.view.HalamanEntry
import com.example.ternakku.view.HalamanDetail
import com.example.ternakku.view.HalamanEdit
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

    val backStackEntry by
    navController.currentBackStackEntryAsState()

    val currentRoute =
        backStackEntry?.destination?.route

    // PENGECEKAN SESI LOGIN DAN LOGOUT

    LaunchedEffect(token, currentRoute) {

        if (
            token == null &&
            currentRoute != null &&
            currentRoute != DestinasiLogin.route &&
            currentRoute != DestinasiRegister.route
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
                    ) {
                        launchSingleTop = true
                    }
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
                    ) {
                        launchSingleTop = true
                    }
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
        // HALAMAN DETAIL HEWAN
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

        ) { entry ->

            val hewanId = requireNotNull(
                entry.arguments
            ).getInt(DestinasiDetail.itemIdArg)

            val hewanViewModel: HewanViewModel =
                viewModel(
                    factory = PenyediaViewModel.Factory
                )

            HalamanDetail(
                hewanId = hewanId,

                viewModel = hewanViewModel,

                onBack = {
                    navController.popBackStack()
                },

                onEditClick = { id ->

                    navController.navigate(
                        "${DestinasiEdit.route}/$id"
                    ) {
                        launchSingleTop = true
                    }
                },

                onDeleteSuccess = {

                    navController.popBackStack(
                        DestinasiHome.route,
                        inclusive = false
                    )
                }
            )
        }

        // =====================================
        // HALAMAN EDIT HEWAN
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

        ) { entry ->

            val hewanId = requireNotNull(
                entry.arguments
            ).getInt(DestinasiEdit.itemIdArg)

            val hewanViewModel: HewanViewModel =
                viewModel(
                    factory = PenyediaViewModel.Factory
                )

            HalamanEdit(
                hewanId = hewanId,

                viewModel = hewanViewModel,

                onBack = {
                    navController.popBackStack()
                },

                onUpdateSuccess = {

                    navController.popBackStack(
                        DestinasiHome.route,
                        inclusive = false
                    )

                    navController.navigate(
                        "${DestinasiDetail.route}/$hewanId"
                    ) {
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}