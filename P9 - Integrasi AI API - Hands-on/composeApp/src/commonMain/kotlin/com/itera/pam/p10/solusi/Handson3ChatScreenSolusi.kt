package com.itera.pam.p10.solusi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p10.MockAiRepository
import kotlinx.coroutines.launch

// Hands-on 3-Solusi: AI-Powered Chat UI
// Tugas: buat UI chat sederhana: TextField input, tombol "Kirim", daftar
// bubble pesan (isUser: Boolean, text: String) yang bisa di-scroll, dan
// indikator loading saat menunggu jawaban dari AiRepository.ask()
// (pakai MockAiRepository() secara default).

data class ChatMessageSolusi(val isUser: Boolean, val text: String)

@Composable
fun Handson3ScreenSolusi() {
    // TODO 1: Buat state `messages`: remember { mutableStateOf(listOf<ChatMessageSolusi>()) }
    var messages by remember { mutableStateOf(listOf<ChatMessageSolusi>()) }

    // TODO 2: Buat state `input` (String, awalnya "") dan `isLoading` (Boolean, awalnya false)
    var input by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()
    val repository = remember { RealAiRepositorySolusi() }

    // TODO 3: Buat Column berisi:
    //   - LazyColumn yang menampilkan semua `messages` (beda alignment untuk isUser=true/false)
    //   - CircularProgressIndicator jika isLoading == true
    //   - Row berisi OutlinedTextField(input) + Button("Kirim")
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Hands-on 3 (Solusi): AI-Powered Chat UI",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // LazyColumn untuk daftar pesan chat
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(messages) { message ->
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = if (message.isUser) Alignment.CenterEnd else Alignment.CenterStart
                ) {
                    Surface(
                        color = if (message.isUser) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = message.text,
                            modifier = Modifier.padding(12.dp),
                            color = if (message.isUser) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }
        }

        // CircularProgressIndicator jika isLoading == true
        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Row berisi OutlinedTextField(input) + Button("Kirim")
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("Pesan") },
                modifier = Modifier.weight(1f),
                singleLine = true,
                enabled = !isLoading
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = {
                    if (input.isNotBlank() && !isLoading) {
                        // TODO 4: Saat "Kirim" diklik:
                        //   - tambahkan ChatMessage(isUser = true, text = input) ke `messages`
                        //   - kosongkan `input`, set isLoading = true
                        //   - di dalam rememberCoroutineScope().launch { ... }, panggil
                        //     MockAiRepository().ask(pertanyaan), lalu tambahkan hasilnya sebagai
                        //     ChatMessage(isUser = false, text = hasil) ke `messages`
                        //   - set isLoading = false setelah selesai
                        val currentInput = input
                        messages = messages + ChatMessageSolusi(isUser = true, text = currentInput)
                        input = ""
                        isLoading = true

                        scope.launch {
                            val result = repository.ask(currentInput)
                            val aiResponse = result.getOrElse { "Error: ${it.message}" }
                            messages = messages + ChatMessageSolusi(isUser = false, text = aiResponse)
                            isLoading = false
                        }
                    }
                },
                enabled = input.isNotBlank() && !isLoading
            ) {
                Text("Kirim")
            }
        }
    }
}

// === Penjelasan ===
// Perbaikan Package & Data Class: Mengubah package file menjadi package com.itera.pam.p10.solusi, mendefinisikan ChatMessageSolusi serta Composable Handson3ScreenSolusi().

// TODO 1 (State List Pesan):
// Memuat state messages menggunakan remember { mutableStateOf(listOf<ChatMessageSolusi>()) } untuk menyimpan riwayat obrolan pesan user dan AI.

// TODO 2 (State Input & Status Loading):
// Menambahkan input (mutableStateOf("")) untuk menyimpan isi teks pada kolum input, dan isLoading (mutableStateOf(false)) untuk melacak status pemanggilan AI.

// TODO 3 (Struktur Layout Chat UI):
// ◦ Mengatur susunan komponen dalam Column.
// ◦ Menggunakan LazyColumn dengan pembatas tinggi terukur (height(350.dp)) untuk menampilkan bubble chat. Tiap pesan ditampilkan dalam Box dengan alignment kanan (Alignment.CenterEnd - primaryContainer)
//   jika pengirimnya pengguna (isUser = true), atau alignment kiri (Alignment.CenterStart - secondaryContainer) jika pengirimnya AI (isUser = false).
// ◦ Menampilkan indikator pemrosesan CircularProgressIndicator saat isLoading == true.
// ◦ Menyusun bagian bawah berupa Row berisi OutlinedTextField dan Button("Kirim").

// TODO 4 (Logika Tombol Kirim):
// ◦ Ketika tombol Kirim diklik, pesan pengguna dimasukkan ke dalam daftar messages (messages + ChatMessageSolusi(isUser = true, text = input)).
// ◦ Mengosongkan variabel input dan mengubah status isLoading = true.
// ◦ Menjalankan scope.launch asynchronous untuk memanggil repository MockAiRepository().ask(...).
// ◦ Setelah respons diperoleh, menambahkan jawaban AI ke daftar messages (messages + ChatMessageSolusi(isUser = false, text = aiResponse)), kemudian mengembalikan status isLoading = false.