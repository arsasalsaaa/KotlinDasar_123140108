package com.itera.pam.p11.solusi

import com.itera.pam.p11.Counter
import com.itera.pam.p11.SessionLogger
import com.itera.pam.p11.di.appModule
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.test.KoinTest
import org.koin.test.inject
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertNotNull

// Solusi Hands-on 3: Koin DI Module
class KoinModuleTestSolusi : KoinTest {

    // TODO 1: deklarasikan 2 property inject
    private val counter: Counter by inject()
    private val sessionLogger: SessionLogger by inject()

    @BeforeTest
    fun setup() {
        // TODO 2: startKoin { modules(appModule) }
        startKoin {
            modules(appModule)
        }
    }

    @AfterTest
    fun tearDown() {
        stopKoin()
    }

    @Test
    fun semuaDependencyDiAppModuleBerhasilDiResolve() {
        // TODO 3: assertNotNull(counter) dan assertNotNull(sessionLogger)
        assertNotNull(counter)
        assertNotNull(sessionLogger)
    }
}

// === Penjelasan ===
// TODO 1 (Delegasi Interface Fake Clock)
// - val source: TestTimeSource = TestTimeSource(): Membuat atribut source bertipe TestTimeSource (jam palsu bawaan kotlin.time yang waktunya bisa dimajukan secara manual).
// - : ClockProvider, TimeSource by source: Mengimplementasikan interface ClockProvider. Dengan menambahkan TimeSource by source (Kotlin Interface Delegation), seluruh
// pemanggilan metode waktu (seperti markNow()) pada FakeClockProvider otomatis diteruskan langsung ke objek source tanpa perlu menulis @Override fun markNow() secara manual.

// TODO 2 (Inisialisasi Fake Clock)
// Membuat instance FakeClockProvider baru yang berisi objek TestTimeSource internal.

// TODO 3 (Inisialisasi SessionLogger & Start Session)
// Baris 1 (val logger = SessionLogger(fakeClock)): Menginjeksi fakeClock ke dalam kelas SessionLogger (Dependency Injection).
// Baris 2 (logger.startSession()): Memanggil startSession(), yang mencatat penanda waktu awal (startMark = clock.markNow()) menggunakan jam palsu.

// TODO 4 (Majukan Waktu Palsu)
// Baris 1: Memajukan waktu virtual pada fakeClock.source sebesar 5 detik secara eksplisit/manual (tanpa menunggu waktu nyata berlalu).

// TODO 5 (Assert Elapsed Time)
// Baris 1: logger.endSession() menghitung selisih waktu dari penanda awal. assertEquals memverifikasi bahwa selisih durasi yang dikembalikan persis 5.seconds.

// SessionLoggerTest — Menguji Pencatat Waktu pakai "Jam Palsu" (Test Double)
// • Tujuan: Menguji kelas penghitung durasi waktu (SessionLogger).
// • Mengapa Butuh Jam Palsu (FakeClockProvider)?: Jika dites pakai jam asli HP, test Anda harus menunggu 5 detik beneran di dunia nyata (dan hasilnya bisa beda-beda tipis tergantung kecepatan laptop/HP ➔ flaky test).
// • Yang Dites: Dengan jam palsu, kita bisa "memajukan" waktu 5 detik secara instant di dalam kode, lalu memverifikasi apakah SessionLogger menghitung durasi 5 detik tersebut dengan akurat.