package com.itera.pam.p11.solusi

import com.itera.pam.p11.ClockProvider
import com.itera.pam.p11.SessionLogger
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Duration.Companion.seconds
import kotlin.time.TestTimeSource
import kotlin.time.TimeSource

// Solusi Hands-on 2: Test Double — Fake ClockProvider
// TODO 1: delegasikan seluruh kontrak TimeSource ke `source` (`TimeSource by source`)
class FakeClockProvider(val source: TestTimeSource = TestTimeSource()) : ClockProvider, TimeSource by source

class SessionLoggerTestSolusi {

    @Test
    fun endSessionMengembalikanDurasiYangDimajukanPadaFakeClock() {
        // TODO 2: buat instance FakeClockProvider()
        val fakeClock = FakeClockProvider()

        // TODO 3: buat SessionLogger(fakeClock), lalu panggil startSession()
        val logger = SessionLogger(fakeClock)
        logger.startSession()

        // TODO 4: majukan waktu palsu 5 detik: fakeClock.source += 5.seconds
        fakeClock.source += 5.seconds

        // TODO 5: assertEquals(5.seconds, logger.endSession())
        assertEquals(5.seconds, logger.endSession())
    }
}

// === Penjelasan ===
// TODO 1 (Deklarasi Inject Property)
// Baris 1: Mendeklarasikan variabel counter yang akan di-inject secara lazy dari Koin container saat diakses pertama kali.
// Baris 2: Mendeklarasikan variabel sessionLogger yang juga akan di-inject dari Koin container.

// TODO 2 (Start Koin Container)
// Baris 1-3: Memulai container Koin sebelum pengujian dijalankan (@BeforeTest) dan memuat appModule (yang berisi pendaftaran Counter, ClockProvider, dan SessionLogger).

// TODO 3 (Assert Resolusi Dependency)
// Baris 1 (assertNotNull(counter)): Memastikan instance Counter berhasil dibuat dan di-inject oleh Koin (tidak null).
// Baris 2 (assertNotNull(sessionLogger)): Memastikan instance SessionLogger (beserta dependency ClockProvider-nya) berhasil dirangkai dan di-inject oleh Koin dengan sukses.

// KoinModuleTest — Menguji Perakitan Komponen (Dependency Injection)
// • Tujuan: Memastikan konfigurasi Koin DI di file  AppModule.kt sudah benar.
// • Yang Dites: Memastikan Koin berhasil merangkai dan menyediakan objek Counter dan SessionLogger secara otomatis tanpa ada objek yang bermasalah atau bernilai null (kosong).