package com.itera.pam.p9.solusi

// Hands-on 3-Solusi: Dependency Injection dengan Koin
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
// TODO 1: import org.koin.compose.koinInject
import org.koin.compose.koinInject
// TODO 2: import com.itera.pam.p9.di.GreetingRepository
import com.itera.pam.p9.di.GreetingRepository

@Composable
fun Handson3ScreenSolusi() {
    // TODO 3: Ambil instance GreetingRepository dengan koinInject<GreetingRepository>()
    val repository = koinInject<GreetingRepository>()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 3: Dependency Injection dengan Koin")
        // TODO 4: Tampilkan hasil repository.greeting() di dalam Text()
        Text(repository.greeting())
    }
}

// === Penjelasan ===
// Paket & Nama Komposable: Mengubah package menjadi com.itera.pam.p9.solusi dan fungsi menjadi Handson3ScreenSolusi.
// TODO 1 & TODO 2:
// Menambahkan import org.koin.compose.koinInject (fungsi extension Koin untuk Compose) dan com.itera.pam.p9.di.GreetingRepository (interface repository).
// TODO 3:
// Mengambil dependensi instance GreetingRepository dari Koin Service Locator menggunakan val repository = koinInject<GreetingRepository>().
// TODO 4:
// Memanggil method repository.greeting() dan menampilkannya di dalam komponen Text(repository.greeting()). Result string "Halo dari GreetingRepository (disuntik oleh Koin)!" akan dirender secara otomatis pada UI.