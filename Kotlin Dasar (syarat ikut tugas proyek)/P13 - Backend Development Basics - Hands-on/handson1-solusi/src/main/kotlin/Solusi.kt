import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress

// Hands-on 1: HTTP Server Sederhana
// Tugas: Buat HTTP server (pakai HttpServer bawaan JDK, tanpa framework)
// yang listen di port 8080 dan merespon GET /hello dengan teks
// "Hello, Kotlin Backend!" serta status code 200 OK.

fun main() {
    // TODO 1: Buat instance HttpServer yang listen di 0.0.0.0 port 8080
    val server = HttpServer.create(InetSocketAddress("0.0.0.0", 8080), 0)

    // TODO 2: Daftarkan context "/hello" dengan handler yang:
    //   - menyiapkan response body "Hello, Kotlin Backend!" (dalam bytes)
    //   - memanggil exchange.sendResponseHeaders(200, body.size.toLong())
    //   - menulis body ke exchange.responseBody, lalu menutup stream-nya
    server.createContext("/hello") { exchange ->
        val responseText = "Hello, Kotlin Backend!"
        val responseBytes = responseText.toByteArray()
        exchange.sendResponseHeaders(200, responseBytes.size.toLong())
        exchange.responseBody.use { outputStream ->
            outputStream.write(responseBytes)
        }
    }

    // TODO 3: Jalankan server dengan server.start(), lalu print pesan
    // bahwa server sudah berjalan di port 8080
    server.start()
    println("Server berjalan di port 8080")

    // Server sengaja dibuat berhenti otomatis setelah 10 detik supaya
    // proses tidak menggantung saat dijalankan lewat tombol Run di IDE.
    // Setelah TODO di atas selesai, uncomment baris di bawah ini:
    Thread.sleep(10_000)
    server.stop(0)
    println("Server dihentikan")
}

// === Penjelasan ===
// TODO 1:
// Membuka dan menginisialisasi HTTP server bawaan JDK menggunakan HttpServer.create(InetSocketAddress("0.0.0.0", 8080), 0). Server ini diset untuk listen pada IP 0.0.0.0 port 8080.

// TODO 2:
// Membuat context endpoint /hello menggunakan server.createContext("/hello"). Di dalam handler-nya:
// i. Menyiapkan string "Hello, Kotlin Backend!" dan mengonversinya menjadi byte array (toByteArray()).
// ii. Mengirim header HTTP response dengan kode 200 (OK) dan ukuran body response via sendResponseHeaders(200, responseBytes.size.toLong()).
// iii. Menulis byte data ke stream exchange.responseBody dan menutup stream tersebut secara otomatis menggunakan fungsi ekstensi .use { ... }.

// TODO 3:
// Memanggil server.start() untuk menjalankan server HTTP, kemudian meng-uncomment baris penghentian otomatis setelah 10 detik (Thread.sleep(10_000) dan server.stop(0)).