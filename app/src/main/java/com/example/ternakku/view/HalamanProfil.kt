package com.example.ternakku.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ternakku.viewmodel.AuthViewModel

@Composable
fun HalamanProfil(
    viewModel: AuthViewModel,
    onHomeClick: () -> Unit,
    onTambahClick: () -> Unit
) {

    val username by viewModel.usernameFlow
        .collectAsStateWithLifecycle(initialValue = null)

    val email by viewModel.emailFlow
        .collectAsStateWithLifecycle(initialValue = null)

    val uiState by viewModel.uiState
        .collectAsStateWithLifecycle()

    var showLogoutDialog by remember {
        mutableStateOf(false)
    }

    val namaPengguna =
        username.orEmpty().ifBlank { "Pengguna" }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,

        bottomBar = {
            NavigasiBawahTernak(
                selected = "profil",
                onHomeClick = onHomeClick,
                onTambahClick = onTambahClick,
                onProfilClick = {}
            )
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),

            verticalArrangement =
                Arrangement.spacedBy(18.dp)
        ) {

            Text(
                text = "Profil Saya",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme
                    .colorScheme.onBackground
            )

            // Kartu profil pengguna

            Card(
                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(22.dp),

                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFF6C4CE)
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(26.dp),

                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {

                    Box(
                        modifier = Modifier
                            .size(95.dp)
                            .background(
                                Color(0xFFFFF5E6),
                                CircleShape
                            ),

                        contentAlignment =
                            Alignment.Center
                    ) {

                        Text(
                            text = namaPengguna
                                .first()
                                .uppercase(),

                            fontSize = 42.sp,

                            fontWeight =
                                FontWeight.Bold,

                            color = MaterialTheme
                                .colorScheme.primary
                        )
                    }

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )

                    Text(
                        text = namaPengguna,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF7A2635)
                    )

                    Spacer(
                        modifier = Modifier.height(5.dp)
                    )

                    Text(
                        text = email.orEmpty()
                            .ifBlank {
                                "Email belum tersedia"
                            },

                        fontSize = 14.sp,

                        color = Color(0xFF7A2635),

                        textAlign = TextAlign.Center
                    )

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    Surface(
                        shape = RoundedCornerShape(30.dp),
                        color = Color(0xFFFFF5E6)
                    ) {

                        Text(
                            text = "Pengguna TernakKU",

                            fontSize = 12.sp,

                            fontWeight =
                                FontWeight.Medium,

                            color = MaterialTheme
                                .colorScheme.primary,

                            modifier = Modifier.padding(
                                horizontal = 16.dp,
                                vertical = 8.dp
                            )
                        )
                    }
                }
            }

            // Informasi akun

            Text(
                text = "Informasi Akun",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )

            Card(
                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(16.dp),

                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    ItemInformasiProfil(
                        simbol = "U",
                        judul = "Username",
                        isi = namaPengguna
                    )

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    HorizontalDivider(
                        color = Color(0xFFF1D8DB)
                    )

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    ItemInformasiProfil(
                        simbol = "@",
                        judul = "Email",
                        isi = email.orEmpty()
                            .ifBlank {
                                "Belum tersedia"
                            }
                    )
                }
            }

            // Informasi aplikasi

            Text(
                text = "Informasi Aplikasi",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )

            Card(
                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(16.dp),

                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    ItemInformasiProfil(
                        simbol = "i",
                        judul = "TernakKU",
                        isi = "Versi 1.0"
                    )

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    Text(
                        text = "Aplikasi pengelolaan katalog " +
                                "dan penjualan hewan ternak.",

                        fontSize = 13.sp,

                        color = MaterialTheme
                            .colorScheme.onSurfaceVariant
                    )
                }
            }

            uiState.errorMessage?.let { message ->

                Text(
                    text = message,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 13.sp
                )
            }

            // Tombol logout

            Button(
                onClick = {
                    showLogoutDialog = true
                },

                enabled = !uiState.isLoading,

                shape = RoundedCornerShape(14.dp),

                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
            ) {

                if (uiState.isLoading) {

                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = Color.White,
                        strokeWidth = 2.dp
                    )

                } else {

                    Text(
                        text = "Keluar dari akun",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Text(
                text = "TernakKU © 2026",

                fontSize = 12.sp,

                color = MaterialTheme
                    .colorScheme.onSurfaceVariant,

                textAlign = TextAlign.Center,

                modifier = Modifier.fillMaxWidth()
            )
        }
    }

    // Dialog konfirmasi logout

    if (showLogoutDialog) {

        AlertDialog(
            onDismissRequest = {
                showLogoutDialog = false
            },

            title = {
                Text(
                    text = "Keluar dari akun?",
                    fontWeight = FontWeight.Bold
                )
            },

            text = {
                Text(
                    "Apakah kamu yakin ingin keluar " +
                            "dari akun TernakKU?"
                )
            },

            confirmButton = {

                Button(
                    onClick = {
                        showLogoutDialog = false
                        viewModel.logout()
                    }
                ) {
                    Text("Keluar")
                }
            },

            dismissButton = {

                TextButton(
                    onClick = {
                        showLogoutDialog = false
                    }
                ) {
                    Text("Batal")
                }
            }
        )
    }
}

@Composable
private fun ItemInformasiProfil(
    simbol: String,
    judul: String,
    isi: String
) {

    Row(
        verticalAlignment =
            Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(46.dp)
                .background(
                    Color(0xFFFCE4E8),
                    RoundedCornerShape(12.dp)
                ),

            contentAlignment = Alignment.Center
        ) {

            Text(
                text = simbol,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Spacer(
            modifier = Modifier.width(14.dp)
        )

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = judul,
                fontSize = 12.sp,

                color = MaterialTheme
                    .colorScheme.onSurfaceVariant
            )

            Spacer(
                modifier = Modifier.height(4.dp)
            )

            Text(
                text = isi,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}