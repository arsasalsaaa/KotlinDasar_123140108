import kotlin.reflect.full.memberProperties

// Hands-on 2: Baca Nilai Property Dinamis
// Tugas: Buat fungsi generik `printFields(obj: Any)` yang mencetak SEMUA
// nama dan nilai property dari objek apapun yang diberikan, mirip seperti
// toString() otomatis — tanpa hardcode nama field satupun.

data class Mahasiswa(val nim: String, val nama: String, val ipk: Double)

fun printFields(obj: Any) {
    // TODO 1: Ambil KClass dari obj (gunakan obj::class)
    val kClass = obj::class

    // TODO 2: Iterasi memberProperties dari KClass tersebut
    for (prop in kClass.memberProperties) {
        // TODO 3: Untuk setiap property, panggil property.getter.call(obj)
        //         untuk mendapatkan nilainya, lalu cetak "namaProperty = nilai"
        val value = prop.getter.call(obj)
        println("${prop.name} = $value")
    }
}

fun main() {
    val mhs = Mahasiswa("122140000", "Budi Santoso", 3.75)
    printFields(mhs)

    // Output yang diharapkan (urutan boleh berbeda):
    // nim = 122140000
    // nama = Budi Santoso
    // ipk = 3.75
}

// === Penjelasan ===
// TODO 1 (val kClass = obj::class):
// Membaca KClass dari objek generik obj bermodel tipe Any saat runtime.
// TODO 2 (for (prop in kClass.memberProperties)):
// Melakukan perulangan pada seluruh properti anggota (memberProperties) yang dimiliki objek tersebut secara reflective.
// TODO 3 (val value = prop.getter.call(obj)):
// Memanggil fungsi getter (prop.getter.call(obj)) secara dinamis dengan melewatkan instance objek obj untuk mengambil nilai dari properti tersebut pada runtime, lalu menampilkannya dalam format namaProperty = nilai.
