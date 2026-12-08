# TernakKU – UCP 2 PAM

## Identitas Mahasiswa

- **Nama:** Resya Glamoda Suhendri
- **NIM:** 20240140091
- **Program Studi:** Teknologi Informasi
- **Fakultas:** Teknik
- **Universitas:** Universitas Muhammadiyah Yogyakarta
- **Mata Kuliah:** Pengembangan Aplikasi Mobile
- **Project:** TernakKU

---

## Deskripsi Aplikasi

TernakKU merupakan aplikasi mobile berbasis Android yang digunakan untuk mengelola katalog hewan ternak. Aplikasi ini dikembangkan menggunakan Kotlin dan Jetpack Compose dengan arsitektur Model View ViewModel (MVVM) serta Navigation Compose.

Aplikasi terintegrasi dengan RESTful API berbasis Node.js dan Express.js serta menggunakan database MySQL/MariaDB yang dijalankan secara lokal melalui XAMPP.

Sistem autentikasi menggunakan JSON Web Token (JWT) untuk mengamankan akses pengguna terhadap fitur pengelolaan data hewan.

---

## Teknologi yang Digunakan

### Mobile Application

- Kotlin
- Jetpack Compose
- Material Design 3
- MVVM Architecture
- Navigation Compose
- Retrofit
- OkHttp
- Kotlin Serialization
- Preferences DataStore

### Backend

- Node.js
- Express.js
- Sequelize ORM
- JSON Web Token (JWT)
- RESTful API

### Database

- MySQL/MariaDB
- XAMPP
- phpMyAdmin

### Development Tools

- Android Studio
- Visual Studio Code
- Postman
- Git
- GitHub

---

## Fitur Aplikasi

| No | Fitur | Keterangan |
|---|---|---|
| 1 | Registrasi | Membuat akun pengguna baru |
| 2 | Login | Masuk menggunakan email dan password |
| 3 | Dashboard | Menampilkan ringkasan data hewan |
| 4 | Create | Menambahkan data hewan |
| 5 | Read | Menampilkan katalog dan detail hewan |
| 6 | Update | Memperbarui informasi hewan |
| 7 | Delete | Menghapus data hewan |
| 8 | Search | Mencari hewan berdasarkan nama atau jenis |
| 9 | Filter | Menampilkan hewan berdasarkan kategori |
| 10 | Profil | Menampilkan informasi akun pengguna |
| 11 | Logout | Menghapus sesi login pengguna |

---

## Dokumentasi Tampilan Aplikasi

### 1. Registrasi, Login, dan Beranda

Pengguna dapat membuat akun baru dan masuk menggunakan akun yang telah terdaftar. Setelah login berhasil, pengguna diarahkan menuju halaman beranda.

<table>
  <tr>
    <th>Registrasi</th>
    <th>Login</th>
    <th>Beranda</th>
  </tr>
  <tr>
    <td align="center">
      <img src="https://github.com/user-attachments/assets/d6ef2e7e-9e9c-42c2-bfc0-e108a71ce0ca" width="230" alt="Registrasi"/>
    </td>
    <td align="center">
      <img src="https://github.com/user-attachments/assets/2380810c-b981-4cb8-b821-1950d184672b" width="230" alt="Login"/>
    </td>
    <td align="center">
      <img src="https://github.com/user-attachments/assets/035d439d-b2eb-4763-809e-21389c02fe40" width="230" alt="Beranda"/>
    </td>
  </tr>
</table>

### 2. Tambah Hewan (Create)

Pengguna dapat menambahkan data hewan dengan mengisi nama hewan, jenis hewan, tanggal lahir, harga, dan status. Data yang berhasil ditambahkan akan disimpan ke database melalui REST API.

<table>
  <tr>
    <th>Form Tambah Hewan</th>
    <th>Pengisian Data</th>
    <th>Hasil Tambah Hewan</th>
  </tr>
  <tr>
    <td align="center">
      <img src="https://github.com/user-attachments/assets/c664b770-7307-41ba-af20-c037cb085aa7" width="230" alt="Tambah Hewan"/>
    </td>
    <td align="center">
      <img src="https://github.com/user-attachments/assets/e3a4028d-49a0-4eea-8200-45131783b6b4" width="230" alt="Pengisian Data Hewan"/>
    </td>
    <td align="center">
      <img src="https://github.com/user-attachments/assets/cdb1af40-6cb6-40a9-93b6-2fc6ccc79f99" width="230" alt="Hasil Tambah Hewan"/>
    </td>
  </tr>
</table>

### 3. Detail Hewan (Read)

Pengguna dapat melihat informasi lengkap mengenai hewan yang dipilih, meliputi foto referensi, nama, jenis, tanggal lahir, harga, dan status hewan.

<table>
  <tr>
    <th>Detail Hewan</th>
    <th>Informasi Hewan</th>
  </tr>
  <tr>
    <td align="center">
      <img src="https://github.com/user-attachments/assets/e79f3280-7b1a-4343-bf47-0ea0a1877400" width="230" alt="Detail Hewan"/>
    </td>
    <td align="center">
      <img src="https://github.com/user-attachments/assets/d7226c9a-f20b-4f12-ac60-1991a181bfb2" width="230" alt="Informasi Hewan"/>
    </td>
  </tr>
</table>

### 4. Edit Hewan (Update)

Pengguna dapat memperbarui informasi hewan yang telah tersimpan. Formulir edit secara otomatis menampilkan data sebelumnya sehingga pengguna dapat melakukan perubahan dengan mudah.

<table>
  <tr>
    <th>Form Edit Hewan</th>
    <th>Simpan Perubahan</th>
  </tr>
  <tr>
    <td align="center">
      <img src="https://github.com/user-attachments/assets/f8861a69-6f65-4b8a-b9f5-61b08ff91ffb" width="230" alt="Edit Hewan"/>
    </td>
    <td align="center">
      <img src="https://github.com/user-attachments/assets/c3ba0226-59e0-4364-8c41-ae2eba5320f7" width="230" alt="Simpan Perubahan"/>
    </td>
  </tr>
</table>

### 5. Hapus Hewan (Delete)

Pengguna dapat menghapus data hewan melalui halaman detail. Sebelum penghapusan dilakukan, aplikasi menampilkan dialog konfirmasi untuk menghindari penghapusan data secara tidak sengaja.

<table>
  <tr>
    <th>Konfirmasi Hapus</th>
    <th>Hasil Penghapusan</th>
  </tr>
  <tr>
    <td align="center">
      <img src="https://github.com/user-attachments/assets/2a77ec0a-9db0-4655-84c8-2c8d5b112fa1" width="230" alt="Konfirmasi Hapus Hewan"/>
    </td>
    <td align="center">
      <img src="https://github.com/user-attachments/assets/56f0e16e-d102-4fc6-bf7e-263c61e96036" width="230" alt="Hasil Penghapusan"/>
    </td>
  </tr>
</table>

### 6. Pencarian dan Filter Hewan (Search)

Fitur pencarian digunakan untuk mencari hewan berdasarkan nama atau jenis. Pengguna juga dapat menggunakan filter kategori untuk menampilkan jenis hewan tertentu.

<table>
  <tr>
    <th>Pencarian Hewan</th>
    <th>Filter Jenis Hewan</th>
  </tr>
  <tr>
    <td align="center">
      <img src="https://github.com/user-attachments/assets/28b15adf-4afd-480c-b1a4-04c652d574b1" width="230" alt="Pencarian Hewan"/>
    </td>
    <td align="center">
      <img src="https://github.com/user-attachments/assets/564d3ac5-120b-4009-b3ee-5ed71f9f81fe" width="230" alt="Filter Hewan"/>
    </td>
  </tr>
</table>

### 7. Profil dan Logout

Halaman profil menampilkan informasi akun berupa username dan email. Pengguna dapat keluar dari akun melalui tombol Keluar dari akun. Setelah logout berhasil, sesi login dihapus dan pengguna diarahkan kembali ke halaman login.

<table>
  <tr>
    <th>Profil Pengguna</th>
    <th>Konfirmasi Logout</th>
  </tr>
  <tr>
    <td align="center">
      <img src="https://github.com/user-attachments/assets/51c33e99-10ae-494d-860f-86444c4252c6" width="230" alt="Profil Pengguna"/>
    </td>
    <td align="center">
      <img src="https://github.com/user-attachments/assets/d21ce3df-4e0c-426c-b897-a52c2afbcfab" width="230" alt="Logout"/>
    </td>
  </tr>
</table>

---

## Dokumentasi Database

Aplikasi TernakKU menggunakan database MySQL/MariaDB yang dijalankan secara lokal melalui XAMPP. Pengelolaan dan pemeriksaan data dilakukan menggunakan phpMyAdmin.

**Nama database:** `ternak`

Database memiliki dua tabel utama:

| Nama Tabel | Keterangan |
|---|---|
| accounts | Menyimpan data akun pengguna |
| hewans | Menyimpan data katalog hewan ternak |

### Struktur Tabel accounts

| Atribut | Keterangan |
|---|---|
| id | Identitas unik pengguna |
| username | Nama pengguna |
| email | Email pengguna |
| password | Password pengguna yang telah di-hash |

### Struktur Tabel hewans

| Atribut | Keterangan |
|---|---|
| id | Identitas unik hewan |
| nama | Nama hewan |
| jenis | Jenis hewan |
| tanggal_lahir | Tanggal lahir hewan |
| harga | Harga hewan |
| status | Status tersedia atau terjual |
| createdAt | Waktu pembuatan data |
| updatedAt | Waktu pembaruan data |

### Screenshot Database 1

<p align="center">
  <img src="https://github.com/user-attachments/assets/96770b56-c2b1-4c53-973c-845408600a30" width="850" alt="Dokumentasi Database 1"/>
</p>

### Screenshot Database 2

<p align="center">
  <img src="https://github.com/user-attachments/assets/3c34bdcf-42d3-4656-8a29-8b6439ffbcbf" width="850" alt="Dokumentasi Database 2"/>
</p>

---

## Arsitektur Aplikasi

Aplikasi TernakKU menggunakan arsitektur Model View ViewModel (MVVM) untuk memisahkan tampilan, pengelolaan state, dan akses data.

```text
View (Jetpack Compose)
          |
          v
       ViewModel
          |
          v
       Repository
          |
          v
    Retrofit API Service
          |
          v
    Node.js / Express.js
          |
          v
      Sequelize ORM
          |
          v
     MySQL / MariaDB
        (XAMPP)
```

### Struktur Project Android

```text
com.example.ternakku
├── apiservice
│   ├── AuthApiService.kt
│   ├── HewanApiService.kt
│   └── RetrofitClient.kt
├── modeldata
│   ├── AuthRequest.kt
│   ├── AuthResponse.kt
│   ├── Hewan.kt
│   └── HewanResponse.kt
├── repositori
│   ├── AuthRepository.kt
│   ├── HewanRepository.kt
│   └── ContainerApp.kt
├── uicontroller
│   ├── DestinasiNavigasi.kt
│   └── PetaNavigasi.kt
├── utils
│   └── TokenManager.kt
├── view
│   ├── HalamanLogin.kt
│   ├── HalamanRegister.kt
│   ├── HalamanHome.kt
│   ├── HalamanEntry.kt
│   ├── HalamanDetail.kt
│   ├── HalamanEdit.kt
│   └── HalamanProfil.kt
├── viewmodel
│   ├── AuthViewModel.kt
│   ├── HewanViewModel.kt
│   └── PenyediaViewModel.kt
├── ui.theme
├── MainActivity.kt
└── TernakApplication.kt
```

---

## Authentication dan Authorization

Sistem keamanan aplikasi menggunakan JSON Web Token (JWT).

- Pengguna melakukan registrasi dan login.
- Backend melakukan validasi akun pengguna.
- Backend memberikan JWT setelah login berhasil.
- Token disimpan menggunakan Preferences DataStore.
- Token dikirim melalui Authorization Header pada request API katalog hewan.
- Middleware backend melakukan validasi token sebelum memberikan akses.
- Saat logout, token dan informasi sesi pengguna dihapus dari penyimpanan lokal.

---

## Struktur Repository

Repository UCP2PAM_0091 memiliki dua branch:

| Branch | Keterangan |
|---|---|
| main | Source code aplikasi Android menggunakan Kotlin dan Jetpack Compose |
| backend | Source code RESTful API menggunakan Node.js dan Express.js |

- [Branch Main](https://github.com/resyaglamoda/UCP2PAM_0091/tree/main)
- [Branch Backend](https://github.com/resyaglamoda/UCP2PAM_0091/tree/backend)

---

## Cara Menjalankan Project

### 1. Menjalankan Database

1. Buka XAMPP Control Panel.
2. Jalankan layanan MySQL.
3. Jalankan Apache apabila ingin mengakses phpMyAdmin.
4. Buka phpMyAdmin melalui browser.
5. Pastikan database `ternak` tersedia dan konfigurasi database sesuai dengan backend.

Alamat phpMyAdmin:

```text
http://localhost/phpmyadmin/
```

### 2. Menjalankan Backend

Buka source code pada branch backend menggunakan Visual Studio Code.

Instal dependencies:

```bash
npm install
```

Sesuaikan konfigurasi environment backend dengan database lokal.

Jalankan backend:

```bash
npm run dev
```

Backend berjalan pada:

```text
http://localhost:3000
```

### 3. Menjalankan Aplikasi Android

1. Buka source code pada branch main menggunakan Android Studio.
2. Lakukan Gradle Sync.
3. Pastikan database dan backend sedang berjalan.
4. Jalankan emulator Android.
5. Klik Run untuk menjalankan aplikasi TernakKU.

Base URL API yang digunakan pada emulator:

```text
http://10.0.2.2:3000/api/v1/
```

Alamat 10.0.2.2 digunakan oleh emulator Android untuk mengakses server lokal pada komputer.

---

## Pengujian Aplikasi

Pengujian dilakukan menggunakan Postman untuk REST API dan emulator Android untuk fitur aplikasi.

Fitur yang diuji meliputi:

- Registrasi dan login.
- Autentikasi JWT.
- Menambahkan data hewan.
- Menampilkan katalog dan detail hewan.
- Mengubah data hewan.
- Menghapus data hewan.
- Pencarian dan filter kategori.
- Navigasi antarhalaman.
- Sinkronisasi data dengan database.
- Profil pengguna dan logout.

---

## Penggunaan AI

Dalam proses pengembangan aplikasi TernakKU, ChatGPT digunakan sebagai alat bantu untuk memahami implementasi kode, menyusun tampilan aplikasi, memperbaiki error, serta membantu proses pengujian dan dokumentasi.

Riwayat penggunaan AI didokumentasikan secara terpisah dalam dokumen Word sesuai ketentuan UCP 2 PAM.

---

## Kesimpulan

TernakKU merupakan aplikasi pengelolaan katalog hewan ternak berbasis Android yang mengintegrasikan Kotlin, Jetpack Compose, MVVM, Navigation Compose, RESTful API, JWT, serta database MySQL/MariaDB melalui XAMPP.

Aplikasi menyediakan fitur CRUDS untuk mempermudah pengguna dalam mengelola dan mencari data hewan ternak.

---
  UCP 2 Pengembangan Aplikasi Mobile 2026
</p>
