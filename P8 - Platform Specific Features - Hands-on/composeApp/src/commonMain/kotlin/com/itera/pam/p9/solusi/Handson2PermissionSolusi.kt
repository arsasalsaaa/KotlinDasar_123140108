package com.itera.pam.p9.solusi

// Hands-on 2-Solusi: Permission Check (Platform-Aware)
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
// TODO 1: import com.itera.pam.p9.hasCameraPermission
import com.itera.pam.p9.hasCameraPermission

@Composable
fun Handson2ScreenSolusi() {
    // TODO 2: Tampilkan status izin kamera memakai hasCameraPermission()
    val isGranted = hasCameraPermission()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Permission Check")
        Text("Status izin kamera: ${if (isGranted) "Diberikan (Granted)" else "Ditolak (Denied)"}")
        // TODO 3: Tampilkan pesan berbeda tergantung true/false-nya
        if (isGranted) {
            Text("Kamera siap digunakan.")
        } else {
            Text("Izin kamera belum diberikan. Silakan berikan izin di pengaturan.")
        }
        Button(onClick = { /* simulasi tombol minta izin, di luar cakupan hands-on ini */ }) {
            Text("Simulasikan Minta Izin")
        }
    }
}

// === Penjelasan ===
// Paket & Nama Komposable: Mengubah package menjadi com.itera.pam.p9.solusi dan fungsi menjadi Handson2ScreenSolusi.
// TODO 1:
// Menambahkan import com.itera.pam.p9.hasCameraPermission.
// TODO 2:
// Mengambil status izin kamera dengan memanggil hasCameraPermission() yang mengembalikan nilai Boolean. Status ini kemudian ditampilkan dalam string template (Diberikan (Granted) jika true dan Ditolak (Denied) jika false).
// TODO 3:
// Menggunakan ekspresi kondisional if (isGranted) untuk menampilkan komponen Text berbeda tergantung status permission:
//  - Jika izin diberikan (true), menampilkan "Kamera siap digunakan.".
//  - Jika izin ditolak (false), menampilkan pesan arahan "Izin kamera belum diberikan. Silakan berikan izin di pengaturan.".