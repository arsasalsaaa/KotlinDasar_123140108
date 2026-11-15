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
import com.itera.pam.p10.AiRepository
import com.itera.pam.p10.GEMINI_API_KEY
import com.itera.pam.p10.GEMINI_BASE_URL
import com.itera.pam.p10.GEMINI_MODEL
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.isSuccess
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

// Hands-on 1-Solusi: Panggil AI API Dasar (Gemini)
// Tugas: lengkapi RealAiRepository.ask() supaya benar-benar memanggil
// Gemini API lewat Ktor, lalu parsing responsnya menjadi teks jawaban.
//
// Bentuk request Gemini (POST, JSON):
//   { "contents": [ { "parts": [ { "text": "<prompt>" } ] } ] }
// Bentuk response (disederhanakan):
//   { "candidates": [ { "content": { "parts": [ { "text": "<jawaban>" } ] } } ] }

@Serializable
data class GeminiPart(val text: String)

@Serializable
data class GeminiContent(val parts: List<GeminiPart>)

@Serializable
data class GeminiRequest(val contents: List<GeminiContent>)

@Serializable
data class GeminiCandidate(val content: GeminiContent? = null)

@Serializable
data class GeminiResponse(val candidates: List<GeminiCandidate>? = null)

class RealAiRepositorySolusi(
    private val client: HttpClient = HttpClient {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }
) : AiRepository {

    override suspend fun ask(prompt: String): Result<String> = withContext(Dispatchers.IO) {
        // TODO 5: Bungkus semuanya dalam try/catch, kembalikan Result.failure(e)
        //   kalau terjadi exception (mis. HTTP error, network error)
        return@withContext try {
            // TODO 1: Buat request body:
            //   val requestBody = GeminiRequest(contents = listOf(GeminiContent(listOf(GeminiPart(prompt)))))
            val requestBody = GeminiRequest(
                contents = listOf(
                    GeminiContent(
                        parts = listOf(
                            GeminiPart(text = prompt)
                        )
                    )
                )
            )

            // TODO 2: Kirim POST ke "$GEMINI_BASE_URL/$GEMINI_MODEL:generateContent?key=$GEMINI_API_KEY"
            //   val response = client.post(url) {
            //       contentType(ContentType.Application.Json)
            //       setBody(requestBody)
            //   }
            val response = client.post("$GEMINI_BASE_URL/$GEMINI_MODEL:generateContent?key=$GEMINI_API_KEY") {
                contentType(ContentType.Application.Json)
                setBody(requestBody)
            }

            // Periksa status HTTP, jika tidak 2xx, tampilkan error pesan asli dari API
            if (!response.status.isSuccess()) {
                val errorBody = response.bodyAsText()
                return@withContext Result.failure(Exception("HTTP ${response.status.value}: $errorBody"))
            }

            // TODO 3: Ambil body sebagai GeminiResponse:
            //   val geminiResponse = response.body<GeminiResponse>()
            val geminiResponse = response.body<GeminiResponse>()

            // TODO 4: Ambil teks jawabannya:
            //   val text = geminiResponse.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
            //   Jika `text` null (mis. jawaban diblokir safety filter Gemini),
            //   kembalikan Result.failure(Exception("Tidak ada jawaban dari Gemini (mungkin kena safety filter)"))
            val text = geminiResponse.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
            if (text != null) {
                Result.success(text)
            } else {
                Result.failure(Exception("Tidak ada jawaban dari Gemini (mungkin kena safety filter)"))
            }
        } catch (e: Exception) {
            // TODO 5 (lanjutan): Tangkap exception dan kembalikan Result.failure
            Result.failure(e)
        }
    }
}

@Composable
fun Handson1ScreenSolusi() {
    var input by remember { mutableStateOf("Apa itu Kotlin Multiplatform? Jawab singkat.") }
    var result by remember { mutableStateOf("(belum ada jawaban)") }
    val scope = rememberCoroutineScope()
    val repository = remember { RealAiRepositorySolusi() }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1 (Solusi): Panggil Gemini API")
        Text("Butuh GEMINI_API_KEY asli di ApiConfig.kt — sebelum itu diisi, tombol ini akan gagal (itu wajar, lihat README bagian Troubleshooting).")
        OutlinedTextField(value = input, onValueChange = { input = it }, label = { Text("Pertanyaan") })
        Button(onClick = {
            scope.launch {
                result = repository.ask(input).fold(
                    onSuccess = { it },
                    onFailure = { "Error: ${it.message}" }
                )
            }
        }) {
            Text("Tanya AI (Real)")
        }
        Text(result)
    }
}

// === Penjelasan ===
// Perbaikan Package & Penamaan:
// Mengubah package file menjadi package com.itera.pam.p10.solusi dan menyesuaikan nama kelas RealAiRepositorySolusi
// serta Composable function Handson1ScreenSolusi agar sesuai dengan [App.kt](file:///C:/KUMPULAN TUGAS/SEMS 7/Pengembangan Aplikasi Mobile/KotlinDasar_123140108/P9 - Integrasi AI API - Hands-on/composeApp/src/commonMain/kotlin/com/itera/pam/p10/App.kt).

// TODO 1 (Membuat Request Body):
// Menginstansiasi objek GeminiRequest bertingkat yang berisi contents → GeminiContent → parts → GeminiPart(text = prompt) sesuai struktur payload JSON yang disyaratkan oleh Gemini REST API.

// TODO 2 (Mengirim Request HTTP POST):
// Memanggil client.post ke endpoint "$GEMINI_BASE_URL/$GEMINI_MODEL:generateContent?key=$GEMINI_API_KEY", menetapkan header contentType(ContentType.Application.Json), dan menyertakan requestBody melalui setBody.

// TODO 3 (Parsing Response Body):
// Mengambil dan mengonversi respons JSON menjadi instance GeminiResponse menggunakan ekstensi Ktor response.body<GeminiResponse>().

// TODO 4 (Ekstraksi Teks Jawaban):
// Mengakses teks balasan dengan navigasi aman geminiResponse.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text. Jika teks ditemukan (non-null), dikembalikan sebagai Result.success(text). Jika null (misal terblokir safety filter), dikembalikan sebagai Result.failure.

// TODO 5 (Handling Error Exception):
// Membungkus seluruh logika HTTP request di dalam blok try { ... } catch (e: Exception) agar kesalahan jaringan atau error HTTP ditangkap dan dikembalikan dalam bentuk Result.failure(e).