package com.itera.pam.p9.solusi

// Hands-on 1-Solusi: expect/actual Lanjutan — Vibrate
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
// TODO 1: import com.itera.pam.p9.vibrate
import com.itera.pam.p9.vibrate

@Composable
fun Handson1ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Getar Perangkat (expect/actual)")
        // TODO 2: Panggil vibrate() di dalam onClick tombol
        Button(onClick = { vibrate() }) {
            Text("Getar!")
        }
        // TODO 3: Tambahkan Text yang menjelaskan platform mana yang benar-benar bergetar
        Text("Catatan: Fitur getar ini benar-benar bergetar di Android & iOS, sedangkan di Desktop hanya mencetak log ke console.")
    }
}

// === Penjelasan ===
// Paket & Nama Komposable: Mengubah package menjadi com.itera.pam.p9.solusi dan fungsi menjadi Handson1ScreenSolusi agar sesuai dengan panggilannya di App.kt.
// TODO 1:
// Menambahkan import com.itera.pam.p9.vibrate. Fungsi vibrate() merupakan fungsi expect yang dideklarasikan di Platform.kt dan diimplementasikan secara spesifik (actual) pada masing-masing platform (Android, iOS, Desktop).
// TODO 2:
// Memanggil fungsi vibrate() pada event handler onClick milik Button. Ketika tombol ditekan, fungsi vibrate() akan dieksekusi.
// TODO 3:
// Menambahkan komponen Text yang memuat penjelasan bahwa fitur haptic/vibration hanya bergetar fisik di platform Android & iOS, sedangkan pada platform Desktop hanya mencetak log ke konsol (no-op).