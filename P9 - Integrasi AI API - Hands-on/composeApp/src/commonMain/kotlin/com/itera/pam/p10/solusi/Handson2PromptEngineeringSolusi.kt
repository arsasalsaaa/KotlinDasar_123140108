package com.itera.pam.p10.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p10.MockAiRepository
import kotlinx.coroutines.launch

// Hands-on 2-Solusi: Prompt Engineering — System Instruction
// Tugas: lengkapi buildPrompt() agar menambahkan instruksi "system" di depan
// pertanyaan pengguna, supaya gaya jawaban AI konsisten.

fun buildPromptSolusi(userInput: String): String {
    // TODO 1: Buat systemInstruction, misalnya:
    //   "Kamu adalah asisten yang menjawab singkat, maksimal 2 kalimat, dalam Bahasa Indonesia."
    val systemInstruction = "Kamu adalah asisten yang menjawab singkat, maksimal 2 kalimat, dalam Bahasa Indonesia."

    // TODO 2: Gabungkan systemInstruction + userInput jadi satu prompt lengkap
    //         (mis. dipisah baris kosong), lalu return hasilnya.
    return "$systemInstruction\n\n$userInput"
}

private val mockRepository = MockAiRepository()

@Composable
fun Handson2ScreenSolusi() {
    var input by remember { mutableStateOf("Apa itu Kotlin Multiplatform?") }
    var promptPreview by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2 (Solusi): Prompt Engineering")
        OutlinedTextField(value = input, onValueChange = { input = it }, label = { Text("Pertanyaan") })
        Button(onClick = {
            promptPreview = buildPromptSolusi(input)
            scope.launch {
                answer = mockRepository.ask(promptPreview).getOrElse { "Error: ${it.message}" }
            }
        }) {
            Text("Kirim (dengan System Instruction)")
        }

        Text("Prompt yang dikirim ke AI:")
        Text(promptPreview.ifBlank { "(belum dikirim)" })
        Text("Jawaban AI (mock):")
        Text(answer.ifBlank { "(belum ada jawaban)" })
    }
}

// === Penjelasan ===
// Perbaikan Package & Penamaan:
// Mengubah package file menjadi package com.itera.pam.p10.solusi, memanggil fungsi buildPromptSolusi(), serta menyesuaikan Composable screen menjadi Handson2ScreenSolusi().

// TODO 1 (Instruksi Sistem):
// Mendefinisikan variabel systemInstruction berupa string konteks/peran untuk model AI, contohnya: "Kamu adalah asisten yang menjawab singkat, maksimal 2 kalimat, dalam Bahasa Indonesia.".

// TODO 2 (Penggabungan Prompt):
// Menggabungkan systemInstruction dan userInput yang dipisahkan oleh baris baru (\n\n) menggunakan String Template Kotlin ("$systemInstruction\n\n$userInput"), sehingga prompt yang terikirim memiliki format terstruktur.
