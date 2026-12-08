package com.example.ternakku.view

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ternakku.viewmodel.HewanViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanDetail(
    hewanId: Int,
    viewModel: HewanViewModel,
    onBack: () -> Unit,
    onEditClick: (Int) -> Unit,
    onDeleteSuccess: () -> Unit
) {

    val context = LocalContext.current

    val uiState by viewModel.uiState
        .collectAsStateWithLifecycle()

    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    // MENGAMBIL DATA HEWAN

    LaunchedEffect(hewanId) {

        viewModel.resetMessage()
        viewModel.getDetailHewan(hewanId)
    }

    // NOTIFIKASI BERHASIL MENGHAPUS HEWAN

    LaunchedEffect(uiState.isSuccess) {

        if (uiState.isSuccess) {

            Toast.makeText(
                context,
                "Hewan berhasil dihapus",
                Toast.LENGTH_SHORT
            ).show()

            viewModel.resetMessage()
            onDeleteSuccess()
        }
    }

    Scaffold(
        containerColor =
            MaterialTheme.colorScheme.background,

        topBar = {

            TopAppBar(
                title = {

                    Text(
                        text = "Detail Hewan",
                        fontWeight = FontWeight.Bold
                    )
                },

                navigationIcon = {

                    IconButton(
                        onClick = onBack,
                        enabled = !uiState.isLoading
                    ) {

                        Text(
                            text = "‹",
                            fontSize = 34.sp
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor =
                        MaterialTheme.colorScheme.background,

                    titleContentColor =
                        MaterialTheme.colorScheme.onBackground,

                    navigationIconContentColor =
                        MaterialTheme.colorScheme.primary
                )
            )
        }

    ) { innerPadding ->

        val hewan = uiState.detailHewan

        when {

            uiState.isLoading -> {

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),

                    contentAlignment = Alignment.Center
                ) {

                    CircularProgressIndicator()
                }
            }

            hewan == null -> {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(24.dp),

                    horizontalAlignment =
                        Alignment.CenterHorizontally,

                    verticalArrangement =
                        Arrangement.Center
                ) {

                    Text(
                        text = uiState.errorMessage
                            ?: "Memuat data hewan...",

                        textAlign = TextAlign.Center,

                        color = MaterialTheme
                            .colorScheme.onSurfaceVariant
                    )

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )

                    Button(
                        onClick = {
                            viewModel.getDetailHewan(hewanId)
                        }
                    ) {
                        Text("Coba Lagi")
                    }
                }
            }

            else -> {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .verticalScroll(
                            rememberScrollState()
                        )
                        .padding(20.dp),

                    verticalArrangement =
                        Arrangement.spacedBy(18.dp)
                ) {

                    // FOTO HEWAN

                    Image(
                        painter = painterResource(
                            fotoHewan(hewan.jenis)
                        ),

                        contentDescription = hewan.nama,

                        contentScale = ContentScale.Crop,

                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(4f / 3f)
                            .clip(
                                RoundedCornerShape(22.dp)
                            )
                    )

                    // KARTU NAMA DAN HARGA

                    Card(
                        modifier = Modifier.fillMaxWidth(),

                        shape = RoundedCornerShape(20.dp),

                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {

                        Column(
                            modifier = Modifier.padding(20.dp)
                        ) {

                            Text(
                                text = hewan.nama,

                                fontSize = 28.sp,

                                fontWeight = FontWeight.Bold,

                                color = Color(0xFF4A282D)
                            )

                            Spacer(
                                modifier = Modifier.height(6.dp)
                            )

                            Text(
                                text = hewan.jenis,

                                fontSize = 15.sp,

                                color = MaterialTheme
                                    .colorScheme.onSurfaceVariant
                            )

                            Spacer(
                                modifier = Modifier.height(12.dp)
                            )

                            Text(
                                text = formatRupiah(
                                    hewan.harga
                                ),

                                fontSize = 25.sp,

                                fontWeight = FontWeight.Bold,

                                color = MaterialTheme
                                    .colorScheme.primary
                            )

                            Spacer(
                                modifier = Modifier.height(14.dp)
                            )

                            Surface(
                                shape =
                                    RoundedCornerShape(24.dp),

                                color = if (
                                    hewan.status == "tersedia"
                                ) {

                                    Color(0xFFE1F0DF)

                                } else {

                                    Color(0xFFF6C4CE)
                                }
                            ) {

                                Text(
                                    text = if (
                                        hewan.status == "tersedia"
                                    ) {
                                        "Tersedia"
                                    } else {
                                        "Terjual"
                                    },

                                    color = if (
                                        hewan.status == "tersedia"
                                    ) {

                                        Color(0xFF356444)

                                    } else {

                                        Color(0xFF7A2635)
                                    },

                                    fontWeight =
                                        FontWeight.Medium,

                                    modifier = Modifier.padding(
                                        horizontal = 16.dp,
                                        vertical = 8.dp
                                    )
                                )
                            }
                        }
                    }

                    Text(
                        text = "Informasi Hewan",

                        fontSize = 21.sp,

                        fontWeight = FontWeight.Bold
                    )

                    // INFORMASI DETAIL HEWAN

                    Card(
                        modifier = Modifier.fillMaxWidth(),

                        shape = RoundedCornerShape(18.dp),

                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {

                        Column(
                            modifier = Modifier.padding(18.dp)
                        ) {

                            ItemDetailHewan(
                                judul = "Nama Hewan",
                                isi = hewan.nama
                            )

                            GarisDetail()

                            ItemDetailHewan(
                                judul = "Jenis Hewan",
                                isi = hewan.jenis
                            )

                            GarisDetail()

                            ItemDetailHewan(
                                judul = "Tanggal Lahir",
                                isi = hewan.tanggalLahir
                                    .orEmpty()
                                    .ifBlank {
                                        "Tidak tersedia"
                                    }
                            )

                            GarisDetail()

                            ItemDetailHewan(
                                judul = "Harga",
                                isi = formatRupiah(
                                    hewan.harga
                                )
                            )

                            GarisDetail()

                            ItemDetailHewan(
                                judul = "Status",

                                isi = hewan.status
                                    .replaceFirstChar {
                                        it.uppercase()
                                    }
                            )
                        }
                    }

                    // PESAN ERROR

                    uiState.errorMessage?.let { pesan ->

                        Text(
                            text = pesan,

                            color = MaterialTheme
                                .colorScheme.error,

                            fontSize = 13.sp
                        )
                    }

                    // TOMBOL EDIT

                    Button(
                        onClick = {
                            onEditClick(hewan.id)
                        },

                        enabled = !uiState.isLoading,

                        shape = RoundedCornerShape(14.dp),

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                    ) {

                        Text(
                            text = "Edit Hewan",

                            fontSize = 16.sp,

                            fontWeight = FontWeight.Bold
                        )
                    }

                    // TOMBOL HAPUS

                    OutlinedButton(
                        onClick = {
                            showDeleteDialog = true
                        },

                        enabled = !uiState.isLoading,

                        shape = RoundedCornerShape(14.dp),

                        colors = ButtonDefaults
                            .outlinedButtonColors(
                                contentColor =
                                    MaterialTheme.colorScheme.error
                            ),

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                    ) {

                        Text(
                            text = "Hapus Hewan",

                            fontSize = 16.sp,

                            fontWeight = FontWeight.Medium
                        )
                    }

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )
                }
            }
        }
    }

    // DIALOG KONFIRMASI HAPUS HEWAN

    if (showDeleteDialog) {

        AlertDialog(
            onDismissRequest = {
                showDeleteDialog = false
            },

            title = {

                Text(
                    text = "Hapus Hewan?",
                    fontWeight = FontWeight.Bold
                )
            },

            text = {

                Text(
                    "Apakah kamu yakin ingin menghapus " +
                            "${uiState.detailHewan?.nama.orEmpty()}? " +
                            "Data yang dihapus tidak dapat dikembalikan."
                )
            },

            confirmButton = {

                Button(
                    onClick = {

                        showDeleteDialog = false

                        viewModel.hapusHewan(hewanId)
                    },

                    enabled = !uiState.isLoading,

                    colors = ButtonDefaults.buttonColors(
                        containerColor =
                            MaterialTheme.colorScheme.error
                    )
                ) {

                    Text("Hapus")
                }
            },

            dismissButton = {

                TextButton(
                    onClick = {
                        showDeleteDialog = false
                    }
                ) {

                    Text("Batal")
                }
            }
        )
    }
}

// KOMPONEN INFORMASI DETAIL

@Composable
private fun ItemDetailHewan(
    judul: String,
    isi: String
) {

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {

        Text(
            text = judul,

            fontSize = 12.sp,

            color = MaterialTheme
                .colorScheme.onSurfaceVariant
        )

        Spacer(
            modifier = Modifier.height(5.dp)
        )

        Text(
            text = isi,

            fontSize = 16.sp,

            fontWeight = FontWeight.Medium,

            color = Color(0xFF4A282D)
        )
    }
}

// GARIS PEMISAH INFORMASI

@Composable
private fun GarisDetail() {

    Spacer(
        modifier = Modifier.height(12.dp)
    )

    HorizontalDivider(
        color = Color(0xFFF1D8DB)
    )

    Spacer(
        modifier = Modifier.height(12.dp)
    )
}