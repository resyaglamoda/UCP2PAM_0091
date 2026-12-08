package com.example.ternakku.view

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ternakku.viewmodel.HewanViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanEdit(
    hewanId: Int,
    viewModel: HewanViewModel,
    onBack: () -> Unit,
    onUpdateSuccess: () -> Unit
) {

    val context = LocalContext.current

    val uiState by viewModel.uiState
        .collectAsStateWithLifecycle()

    var nama by rememberSaveable(hewanId) {
        mutableStateOf("")
    }

    var jenis by rememberSaveable(hewanId) {
        mutableStateOf("")
    }

    var tanggalLahir by rememberSaveable(hewanId) {
        mutableStateOf("")
    }

    var harga by rememberSaveable(hewanId) {
        mutableStateOf("")
    }

    var status by rememberSaveable(hewanId) {
        mutableStateOf("tersedia")
    }

    var dataLoaded by rememberSaveable(hewanId) {
        mutableStateOf(false)
    }

    var expanded by remember {
        mutableStateOf(false)
    }

    var showDatePicker by remember {
        mutableStateOf(false)
    }

    val daftarJenis = listOf(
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

    // MENGAMBIL DATA HEWAN

    LaunchedEffect(hewanId) {

        viewModel.resetMessage()
        viewModel.getDetailHewan(hewanId)
    }

    // MENGISI FORMULIR DENGAN DATA LAMA

    LaunchedEffect(uiState.detailHewan) {

        val hewan = uiState.detailHewan

        if (
            hewan != null &&
            hewan.id == hewanId &&
            !dataLoaded
        ) {

            nama = hewan.nama

            jenis = hewan.jenis

            tanggalLahir =
                hewan.tanggalLahir.orEmpty()

            harga = hewan.harga.toString()

            status = hewan.status

            dataLoaded = true
        }
    }

    // NOTIFIKASI BERHASIL MEMPERBARUI HEWAN

    LaunchedEffect(uiState.isSuccess) {

        if (uiState.isSuccess) {

            Toast.makeText(
                context,
                "Data hewan berhasil diperbarui",
                Toast.LENGTH_SHORT
            ).show()

            viewModel.resetMessage()
            onUpdateSuccess()
        }
    }

    Scaffold(
        containerColor =
            MaterialTheme.colorScheme.background,

        topBar = {

            TopAppBar(
                title = {

                    Text(
                        text = "Edit Hewan",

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

        if (!dataLoaded) {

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

                if (uiState.isLoading) {

                    CircularProgressIndicator()

                } else {

                    Text(
                        text = uiState.errorMessage
                            ?: "Memuat data hewan..."
                    )

                    Spacer(
                        modifier = Modifier.height(12.dp)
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

        } else {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .imePadding()
                    .verticalScroll(
                        rememberScrollState()
                    )
                    .padding(20.dp),

                verticalArrangement =
                    Arrangement.spacedBy(16.dp)
            ) {

                // FOTO HEWAN

                Card(
                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(18.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {

                    Image(
                        painter = painterResource(
                            fotoHewan(jenis)
                        ),

                        contentDescription =
                            "Foto referensi $jenis",

                        contentScale = ContentScale.Crop,

                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f)
                    )

                    Text(
                        text = "Foto referensi hewan $jenis",

                        fontSize = 12.sp,

                        color = MaterialTheme
                            .colorScheme.onSurfaceVariant,

                        modifier = Modifier.padding(12.dp)
                    )
                }

                Text(
                    text = "Edit Informasi Hewan",

                    fontSize = 21.sp,

                    fontWeight = FontWeight.Bold
                )

                // NAMA HEWAN

                OutlinedTextField(
                    value = nama,

                    onValueChange = {
                        nama = it
                    },

                    label = {
                        Text("Nama Hewan")
                    },

                    singleLine = true,

                    enabled = !uiState.isLoading,

                    shape = RoundedCornerShape(12.dp),

                    modifier = Modifier.fillMaxWidth()
                )

                // DROPDOWN JENIS HEWAN

                ExposedDropdownMenuBox(
                    expanded = expanded,

                    onExpandedChange = {

                        if (!uiState.isLoading) {
                            expanded = !expanded
                        }
                    }
                ) {

                    OutlinedTextField(
                        value = jenis,

                        onValueChange = {},

                        readOnly = true,

                        enabled = !uiState.isLoading,

                        label = {
                            Text("Jenis Hewan")
                        },

                        trailingIcon = {

                            ExposedDropdownMenuDefaults
                                .TrailingIcon(
                                    expanded = expanded
                                )
                        },

                        shape = RoundedCornerShape(12.dp),

                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(
                                ExposedDropdownMenuAnchorType
                                    .PrimaryNotEditable
                            )
                    )

                    ExposedDropdownMenu(
                        expanded = expanded,

                        onDismissRequest = {
                            expanded = false
                        }
                    ) {

                        daftarJenis.forEach { pilihan ->

                            DropdownMenuItem(
                                text = {
                                    Text(pilihan)
                                },

                                onClick = {

                                    jenis = pilihan

                                    expanded = false
                                }
                            )
                        }
                    }
                }

                // TANGGAL LAHIR

                OutlinedTextField(
                    value = tanggalLahir,

                    onValueChange = {},

                    readOnly = true,

                    enabled = !uiState.isLoading,

                    label = {
                        Text("Tanggal Lahir")
                    },

                    placeholder = {
                        Text("YYYY-MM-DD")
                    },

                    trailingIcon = {

                        TextButton(
                            onClick = {
                                showDatePicker = true
                            },

                            enabled = !uiState.isLoading
                        ) {

                            Text("Pilih")
                        }
                    },

                    shape = RoundedCornerShape(12.dp),

                    modifier = Modifier.fillMaxWidth()
                )

                // HARGA HEWAN

                OutlinedTextField(
                    value = harga,

                    onValueChange = { input ->

                        if (
                            input.all {
                                it in '0'..'9'
                            }
                        ) {
                            harga = input
                        }
                    },

                    label = {
                        Text("Harga")
                    },

                    prefix = {
                        Text("Rp ")
                    },

                    singleLine = true,

                    enabled = !uiState.isLoading,

                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),

                    shape = RoundedCornerShape(12.dp),

                    modifier = Modifier.fillMaxWidth()
                )

                // STATUS HEWAN

                Text(
                    text = "Status Hewan",

                    fontSize = 16.sp,

                    fontWeight = FontWeight.SemiBold
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),

                    horizontalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {

                    FilterChip(
                        selected = status == "tersedia",

                        onClick = {
                            status = "tersedia"
                        },

                        enabled = !uiState.isLoading,

                        label = {
                            Text("Tersedia")
                        },

                        modifier = Modifier.weight(1f),

                        colors = FilterChipDefaults
                            .filterChipColors(
                                selectedContainerColor =
                                    Color(0xFFF6C4CE),

                                selectedLabelColor =
                                    Color(0xFF7A2635)
                            )
                    )

                    FilterChip(
                        selected = status == "terjual",

                        onClick = {
                            status = "terjual"
                        },

                        enabled = !uiState.isLoading,

                        label = {
                            Text("Terjual")
                        },

                        modifier = Modifier.weight(1f),

                        colors = FilterChipDefaults
                            .filterChipColors(
                                selectedContainerColor =
                                    Color(0xFFF6C4CE),

                                selectedLabelColor =
                                    Color(0xFF7A2635)
                            )
                    )
                }

                // PESAN ERROR

                uiState.errorMessage?.let { pesan ->

                    Text(
                        text = pesan,

                        fontSize = 13.sp,

                        color = MaterialTheme
                            .colorScheme.error
                    )
                }

                // TOMBOL SIMPAN PERUBAHAN

                Button(
                    onClick = {

                        if (tanggalLahir.isBlank()) {

                            showDatePicker = true

                        } else {

                            viewModel.updateHewan(
                                id = hewanId,
                                nama = nama,
                                jenis = jenis,
                                tanggalLahir = tanggalLahir,
                                harga = harga,
                                status = status
                            )
                        }
                    },

                    enabled = !uiState.isLoading,

                    shape = RoundedCornerShape(14.dp),

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                ) {

                    if (uiState.isLoading) {

                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),

                            color = Color.White,

                            strokeWidth = 2.dp
                        )

                    } else {

                        Text(
                            text = "Simpan Perubahan",

                            fontSize = 16.sp,

                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // TOMBOL BATAL

                OutlinedButton(
                    onClick = onBack,

                    enabled = !uiState.isLoading,

                    shape = RoundedCornerShape(14.dp),

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {

                    Text("Batal")
                }

                Spacer(
                    modifier = Modifier.height(12.dp)
                )
            }
        }
    }

    // DIALOG KALENDER

    if (showDatePicker) {

        val formatter = remember {

            SimpleDateFormat(
                "yyyy-MM-dd",
                Locale.US
            ).apply {

                timeZone = TimeZone.getTimeZone("UTC")

                isLenient = false
            }
        }

        val initialDate = remember(tanggalLahir) {

            try {

                formatter.parse(tanggalLahir)?.time

            } catch (e: Exception) {

                null
            }
        }

        val datePickerState = rememberDatePickerState(

            initialSelectedDateMillis = initialDate,

            selectableDates = object : SelectableDates {

                override fun isSelectableDate(
                    utcTimeMillis: Long
                ): Boolean {

                    return utcTimeMillis <=
                            System.currentTimeMillis()
                }

                override fun isSelectableYear(
                    year: Int
                ): Boolean {

                    return year <= java.util.Calendar
                        .getInstance()
                        .get(java.util.Calendar.YEAR)
                }
            }
        )

        DatePickerDialog(
            onDismissRequest = {
                showDatePicker = false
            },

            confirmButton = {

                TextButton(
                    onClick = {

                        datePickerState.selectedDateMillis
                            ?.let { millis ->

                                tanggalLahir =
                                    formatter.format(
                                        Date(millis)
                                    )
                            }

                        showDatePicker = false
                    },

                    enabled =
                        datePickerState.selectedDateMillis != null

                ) {

                    Text("Pilih")
                }
            },

            dismissButton = {

                TextButton(
                    onClick = {
                        showDatePicker = false
                    }
                ) {

                    Text("Batal")
                }
            }
        ) {

            DatePicker(
                state = datePickerState
            )
        }
    }
}