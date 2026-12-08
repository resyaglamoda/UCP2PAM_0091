package com.example.ternakku.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ternakku.R
import com.example.ternakku.modeldata.Hewan
import com.example.ternakku.viewmodel.HewanViewModel
import java.text.NumberFormat
import java.util.Locale

@Composable
fun HalamanHome(
    viewModel: HewanViewModel,
    username: String,
    onTambahClick: () -> Unit,
    onDetailClick: (Int) -> Unit,
    onProfilClick: () -> Unit
) {
    val uiState by viewModel.uiState
        .collectAsStateWithLifecycle()

    var kategori by remember {
        mutableStateOf("Semua")
    }

    val daftarKategori = listOf(
        "Semua",
        "Sapi",
        "Kambing",
        "Domba",
        "Ayam",
        "Bebek",
        "Kerbau",
        "Kuda",
        "Kelinci",
        "Babi"
    )

    val daftarHewan = uiState.filteredHewan.filter {
        kategori == "Semua" ||
                it.jenis.equals(kategori, ignoreCase = true)
    }

    LaunchedEffect(Unit) {
        viewModel.getAllHewan()
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,

        bottomBar = {
            NavigasiBawahTernak(
                selected = "home",
                onHomeClick = {},
                onTambahClick = onTambahClick,
                onProfilClick = onProfilClick
            )
        }

    ) { innerPadding ->

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),

            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),

            contentPadding = PaddingValues(
                start = 18.dp,
                end = 18.dp,
                top = 18.dp,
                bottom = 24.dp
            ),

            horizontalArrangement =
                Arrangement.spacedBy(12.dp),

            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {

            // Header pengguna
            item(span = { GridItemSpan(maxLineSpan) }) {

                HeaderPengguna(
                    username = username,
                    onProfilClick = onProfilClick
                )
            }

            // Banner peternakan
            item(span = { GridItemSpan(maxLineSpan) }) {
                BannerPeternakan()
            }

            // Ringkasan ternak
            item(span = { GridItemSpan(maxLineSpan) }) {

                RingkasanHewan(
                    daftarHewan = uiState.daftarHewan
                )
            }

            // Search
            item(span = { GridItemSpan(maxLineSpan) }) {

                OutlinedTextField(
                    value = uiState.searchQuery,

                    onValueChange = {
                        viewModel.searchHewan(it)
                    },

                    placeholder = {
                        Text(
                            text = "Cari hewan ternak...",
                            fontSize = 14.sp
                        )
                    },

                    leadingIcon = {
                        Text(
                            text = "⌕",
                            fontSize = 28.sp,
                            color = MaterialTheme
                                .colorScheme.primary
                        )
                    },

                    trailingIcon = {
                        if (uiState.searchQuery.isNotEmpty()) {

                            TextButton(
                                onClick = {
                                    viewModel.searchHewan("")
                                }
                            ) {
                                Text("×", fontSize = 22.sp)
                            }
                        }
                    },

                    singleLine = true,

                    shape = RoundedCornerShape(16.dp),

                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    ),

                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Judul katalog
            item(span = { GridItemSpan(maxLineSpan) }) {

                Row(
                    modifier = Modifier.fillMaxWidth(),

                    horizontalArrangement =
                        Arrangement.SpaceBetween,

                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    Text(
                        text = "Katalog Hewan",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme
                            .colorScheme.onBackground
                    )

                    TextButton(
                        onClick = {
                            viewModel.getAllHewan()
                        },
                        enabled = !uiState.isLoading
                    ) {
                        Text("Refresh")
                    }
                }
            }

            // Filter kategori hewan
            item(span = { GridItemSpan(maxLineSpan) }) {

                LazyRow(
                    horizontalArrangement =
                        Arrangement.spacedBy(8.dp)
                ) {

                    items(daftarKategori.size) { index ->

                        val namaKategori =
                            daftarKategori[index]

                        val selected =
                            kategori == namaKategori

                        Surface(
                            shape = RoundedCornerShape(24.dp),

                            color = if (selected) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                Color(0xFFFCE4E8)
                            },

                            modifier = Modifier.clickable {
                                kategori = namaKategori
                            }
                        ) {

                            Text(
                                text = namaKategori,

                                color = if (selected) {
                                    Color.White
                                } else {
                                    Color(0xFF7A2635)
                                },

                                fontSize = 13.sp,

                                fontWeight = FontWeight.Medium,

                                modifier = Modifier.padding(
                                    horizontal = 18.dp,
                                    vertical = 10.dp
                                )
                            )
                        }
                    }
                }
            }

            when {

                uiState.isLoading -> {

                    item(
                        span = {
                            GridItemSpan(maxLineSpan)
                        }
                    ) {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(36.dp),

                            contentAlignment =
                                Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }

                uiState.errorMessage != null -> {

                    item(
                        span = {
                            GridItemSpan(maxLineSpan)
                        }
                    ) {

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),

                            horizontalAlignment =
                                Alignment.CenterHorizontally
                        ) {

                            Text(
                                text = uiState.errorMessage
                                    .orEmpty(),

                                color = MaterialTheme
                                    .colorScheme.error,

                                textAlign = TextAlign.Center
                            )

                            TextButton(
                                onClick = {
                                    viewModel.getAllHewan()
                                }
                            ) {
                                Text("Coba Lagi")
                            }
                        }
                    }
                }

                daftarHewan.isEmpty() -> {

                    item(
                        span = {
                            GridItemSpan(maxLineSpan)
                        }
                    ) {

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 24.dp),

                            horizontalAlignment =
                                Alignment.CenterHorizontally
                        ) {

                            Image(
                                painter = painterResource(
                                    R.drawable.banner_peternakan
                                ),

                                contentDescription = null,

                                contentScale = ContentScale.Crop,

                                modifier = Modifier
                                    .size(
                                        width = 150.dp,
                                        height = 100.dp
                                    )
                                    .clip(
                                        RoundedCornerShape(16.dp)
                                    )
                            )

                            Spacer(
                                modifier = Modifier.height(14.dp)
                            )

                            Text(
                                text = if (
                                    uiState.daftarHewan.isEmpty()
                                ) {
                                    "Belum ada hewan ternak"
                                } else {
                                    "Hewan tidak ditemukan"
                                },

                                fontWeight = FontWeight.Bold,
                                fontSize = 17.sp
                            )

                            Text(
                                text = if (
                                    uiState.daftarHewan.isEmpty()
                                ) {
                                    "Tambahkan data ternak pertamamu"
                                } else {
                                    "Coba kata kunci atau kategori lain"
                                },

                                fontSize = 13.sp,

                                color = MaterialTheme
                                    .colorScheme.onSurfaceVariant,

                                textAlign = TextAlign.Center
                            )

                            if (
                                uiState.daftarHewan.isEmpty()
                            ) {

                                Spacer(
                                    modifier =
                                        Modifier.height(12.dp)
                                )

                                Button(
                                    onClick = onTambahClick,

                                    shape =
                                        RoundedCornerShape(12.dp)
                                ) {
                                    Text("Tambah Hewan")
                                }
                            }
                        }
                    }
                }

                else -> {

                    items(
                        items = daftarHewan,
                        key = { it.id }
                    ) { hewan ->

                        KartuHewan(
                            hewan = hewan,
                            onClick = {
                                onDetailClick(hewan.id)
                            }
                        )
                    }
                }
            }
        }
    }
}


// HEADER PENGGUNA

@Composable
fun HeaderPengguna(
    username: String,
    onProfilClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onProfilClick),

        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(58.dp)
                .background(
                    Color(0xFFF6C4CE),
                    CircleShape
                ),

            contentAlignment = Alignment.Center
        ) {

            Text(
                text = username
                    .firstOrNull()
                    ?.uppercase()
                    ?: "U",

                color = MaterialTheme.colorScheme.primary,

                fontSize = 26.sp,

                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column {

            Text(
                text = "Selamat datang,",
                fontSize = 14.sp,

                color = MaterialTheme
                    .colorScheme.onSurfaceVariant
            )

            Text(
                text = "${username.ifBlank { "Pengguna" }}!",

                fontSize = 24.sp,

                fontWeight = FontWeight.Bold,

                color = MaterialTheme
                    .colorScheme.onBackground
            )
        }
    }
}


// BANNER PETERNAKAN

@Composable
fun BannerPeternakan() {

    Card(
        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(20.dp),

        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme
                .colorScheme.primary
        )
    ) {

        Image(
            painter = painterResource(
                R.drawable.banner_peternakan
            ),

            contentDescription = "Pemandangan peternakan",

            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f),

            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Text(
                text = "Kelola ternakmu",

                color = Color.White,

                fontSize = 22.sp,

                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text =
                    "Peternakan lebih mudah bersama TernakKU.",

                color = Color(0xFFFFE9ED),

                fontSize = 13.sp
            )
        }
    }
}


// RINGKASAN DATA

@Composable
fun RingkasanHewan(
    daftarHewan: List<Hewan>
) {

    val tersedia = daftarHewan.count {
        it.status == "tersedia"
    }

    val terjual = daftarHewan.count {
        it.status == "terjual"
    }

    Row(
        modifier = Modifier.fillMaxWidth(),

        horizontalArrangement =
            Arrangement.spacedBy(10.dp)
    ) {

        KartuRingkasan(
            judul = "Total",
            jumlah = daftarHewan.size,
            warna = Color(0xFFF6C4CE),
            modifier = Modifier.weight(1f)
        )

        KartuRingkasan(
            judul = "Tersedia",
            jumlah = tersedia,
            warna = Color(0xFFFCE4E8),
            modifier = Modifier.weight(1f)
        )

        KartuRingkasan(
            judul = "Terjual",
            jumlah = terjual,
            warna = Color.White,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun KartuRingkasan(
    judul: String,
    jumlah: Int,
    warna: Color,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier,

        shape = RoundedCornerShape(16.dp),

        colors = CardDefaults.cardColors(
            containerColor = warna
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 17.dp),

            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            Text(
                text = jumlah.toString(),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,

                color = MaterialTheme
                    .colorScheme.primary
            )

            Text(
                text = judul,
                fontSize = 12.sp,
                color = Color(0xFF4A282D)
            )
        }
    }
}


// KARTU FOTO HEWAN

@Composable
fun KartuHewan(
    hewan: Hewan,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),

        shape = RoundedCornerShape(16.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Image(
            painter = painterResource(
                fotoHewan(hewan.jenis)
            ),

            contentDescription = hewan.nama,

            contentScale = ContentScale.Crop,

            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(4f / 3f)
        )

        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            Text(
                text = hewan.nama,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,

                maxLines = 1,

                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(3.dp))

            Text(
                text = hewan.jenis,

                fontSize = 12.sp,

                color = MaterialTheme
                    .colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = formatRupiah(hewan.harga),

                fontSize = 14.sp,

                fontWeight = FontWeight.Bold,

                color = MaterialTheme
                    .colorScheme.primary
            )

            Spacer(modifier = Modifier.height(10.dp))

            Surface(

                shape = RoundedCornerShape(20.dp),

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

                    fontSize = 11.sp,

                    modifier = Modifier.padding(
                        horizontal = 10.dp,
                        vertical = 5.dp
                    )
                )
            }
        }
    }
}


// BOTTOM NAVIGATION

@Composable
fun NavigasiBawahTernak(
    selected: String,
    onHomeClick: () -> Unit,
    onTambahClick: () -> Unit,
    onProfilClick: () -> Unit
) {

    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 0.dp
    ) {

        NavigationBarItem(
            selected = selected == "home",

            onClick = onHomeClick,

            icon = {
                Text("⌂", fontSize = 28.sp)
            },

            label = {
                Text("Beranda")
            },

            colors = NavigationBarItemDefaults.colors(
                indicatorColor = Color(0xFFF6C4CE),
                selectedIconColor =
                    MaterialTheme.colorScheme.primary,
                selectedTextColor =
                    MaterialTheme.colorScheme.primary
            )
        )

        NavigationBarItem(
            selected = selected == "entry",

            onClick = onTambahClick,

            icon = {

                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(
                            MaterialTheme.colorScheme.primary,
                            RoundedCornerShape(10.dp)
                        ),

                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = "+",
                        color = Color.White,
                        fontSize = 25.sp
                    )
                }
            },

            label = {
                Text("Tambah")
            }
        )

        NavigationBarItem(
            selected = selected == "profil",

            onClick = onProfilClick,

            icon = {
                androidx.compose.foundation.Canvas(
                    modifier = Modifier.size(26.dp)
                ) {
                    val warna = Color(0xFF8B6363)

                    drawCircle(
                        color = warna,
                        radius = size.width * 0.18f,
                        center = androidx.compose.ui.geometry.Offset(
                            size.width / 2f,
                            size.height * 0.25f
                        ),
                        style = androidx.compose.ui.graphics
                            .drawscope.Stroke(width = 2.dp.toPx())
                    )

                    drawArc(
                        color = warna,
                        startAngle = 180f,
                        sweepAngle = 180f,
                        useCenter = false,
                        topLeft = androidx.compose.ui.geometry.Offset(
                            size.width * 0.15f,
                            size.height * 0.55f
                        ),
                        size = androidx.compose.ui.geometry.Size(
                            size.width * 0.7f,
                            size.height * 0.6f
                        ),
                        style = androidx.compose.ui.graphics
                            .drawscope.Stroke(width = 2.dp.toPx())
                    )
                }
            },

            label = {
                Text("Profil")
            },

            colors = NavigationBarItemDefaults.colors(
                indicatorColor = Color(0xFFF6C4CE),
                selectedTextColor =
                    MaterialTheme.colorScheme.primary
            )
        )
    }
}


// PEMILIHAN FOTO BERDASARKAN JENIS HEWAN

@Composable
fun fotoHewan(jenis: String): Int {

    val context = LocalContext.current

    val namaFile = jenis
        .trim()
        .lowercase(Locale.ROOT)

    val resourceId = remember(namaFile, context) {

        context.resources.getIdentifier(
            namaFile,
            "drawable",
            context.packageName
        )
    }

    return if (resourceId != 0) {
        resourceId
    } else {
        R.drawable.banner_peternakan
    }
}


// FORMAT HARGA RUPIAH

fun formatRupiah(harga: Int): String {

    val format = NumberFormat.getNumberInstance(
        Locale("id", "ID")
    )

    return "Rp${format.format(harga)}"
}