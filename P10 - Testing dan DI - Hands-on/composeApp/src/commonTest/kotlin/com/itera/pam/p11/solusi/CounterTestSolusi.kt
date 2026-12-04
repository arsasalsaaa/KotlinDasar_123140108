package com.itera.pam.p11.solusi

import com.itera.pam.p11.Counter
import kotlin.test.Test
import kotlin.test.assertEquals

// Solusi Hands-on 1: Unit Test Dasar — Counter (Arrange-Act-Assert)
class CounterTestSolusi {

    @Test
    fun incrementMenambahNilaiCounter() {
        // Arrange
        val counter = Counter()

        // Act
        // TODO 1: panggil counter.increment() dua kali
        counter.increment()
        counter.increment()

        // Assert
        // TODO 2: assertEquals(2, counter.value.value)
        assertEquals(2, counter.value.value)
    }

    @Test
    fun decrementTidakBolehMembuatNilaiDiBawahNol() {
        // Arrange
        val counter = Counter()

        // Act
        // TODO 3: panggil counter.decrement() padahal nilai masih 0
        counter.decrement()

        // Assert
        // TODO 4: pastikan nilainya tetap 0, bukan -1
        assertEquals(0, counter.value.value)
    }

    @Test
    fun resetMengembalikanNilaiKeNol() {
        // Arrange
        val counter = Counter()
        counter.increment()
        counter.increment()
        counter.increment()

        // Act
        // TODO 5: panggil counter.reset()
        counter.reset()

        // Assert
        // TODO 6: assertEquals(0, counter.value.value)
        assertEquals(0, counter.value.value)
    }
}

// === Penjelasan ===
// TODO 1 (Increment 2 Kali)
// Baris 1 (counter.increment()): Memanggil fungsi increment() pada objek counter, yang menambah nilai internal _value dari 0 menjadi 1.
// Baris 2 (counter.increment()): Memanggil increment() sekali lagi, sehingga nilai internal _value bertambah dari 1 menjadi 2.

// TODO 2 (Assert Hasil Increment)
// Baris 1: Membandingkan nilai ekspektasi (2) dengan nilai aktual counter.value.value (StateFlow<Int>). Jika nilainya persis 2, maka pengujian dinyatakan berhasil (Passed).

// TODO 3 (Decrement pada Batas Minimum 0)
// Baris 1: Memanggil decrement() pada counter yang saat itu nilainya masih 0. Pengondisian if (_value.value > 0) di kelas Counter akan mencegah nilai berkurang di bawah 0.

// TODO 4 (Assert Hasil Decrement Batas Bawah)
// Baris 1: Memastikan bahwa nilai counter.value.value tidak menjadi -1 (negatif), melainkan tetap bertahan di nilai minimum 0.

// TODO 5 (Reset Nilai Counter)
// Baris 1: Memanggil fungsi reset(), yang mengeksekusi _value.value = 0 untuk mengembalikan nilai counter yang sebelumnya 3 menjadi 0.

// TODO 6 (Assert Hasil Reset)
// Baris 1: Memvalidasi bahwa nilai counter.value.value benar-benar sudah kembali ke 0.

// CounterTest — Menguji Logika Angka (Tambah, Kurang, Reset)
// • Tujuan: Memastikan kelas pencatat angka (Counter) berjalan sesuai aturan logika aplikasi.
// • Yang Dites:
//   i. Increment: Apakah memanggil increment() 2 kali benar-benar membuat angka bertambah dari 0 jadi 2?
//   ii. Decrement (Batas Minimum): Jika angka masih 0 lalu di-decrement(), apakah nilainya tetap 0? (Aplikasi tidak boleh menampilkan angka negatif seperti -1).
//   iii. Reset: Apakah memanggil reset() mengembalikan angka berapa pun kembali ke 0?