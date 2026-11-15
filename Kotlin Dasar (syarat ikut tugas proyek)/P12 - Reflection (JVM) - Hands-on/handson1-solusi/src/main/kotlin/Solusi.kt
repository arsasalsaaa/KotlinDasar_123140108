import kotlin.reflect.full.memberProperties

// Hands-on 1: Inspeksi Kelas dengan KClass
// Tugas: Gunakan Kotlin Reflection API (KClass) untuk mencetak nama kelas
// dan daftar nama seluruh property milik kelas Product, TANPA menyebut
// nama property-nya secara hardcode (harus lewat reflection).

data class Product(val nama: String, val harga: Int)

fun main() {
    val product = Product("Kopi Susu", 18000)

    // TODO 1: Ambil KClass dari objek product, misal dengan `product::class`
    val kClass = product::class

    // TODO 2: Cetak nama kelasnya dengan `.simpleName`
    println("Kelas: ${kClass.simpleName}")

    // TODO 3: Iterasi `memberProperties` dari KClass tersebut, cetak `.name`
    //         setiap property (gunakan import kotlin.reflect.full.memberProperties di atas)
    println("Properties:")
    for (prop in kClass.memberProperties) {
        println("- ${prop.name}")
    }

    // Output yang diharapkan:
    // Kelas: Product
    // Properties:
    // - nama
    // - harga
}

// === Penjelasan ===
// TODO 1 (val kClass = product::class):
// Mengambil instance metadata kelas KClass<Product> dari instance objek product menggunakan operator referensi kelas Kotlin ::class.
// TODO 2 (println("Kelas: ${kClass.simpleName}")):
// Mengakses properti .simpleName dari KClass untuk mendapatkan nama sederhana kelas (Product) tanpa package prefix.
// TODO 3 (for (prop in kClass.memberProperties)):
//  Memanfaatkan ekstensi memberProperties dari kotlin.reflect.full untuk mengiterasi seluruh properti yang dimiliki oleh kelas Product secara dinamis, kemudian mencetak nama properti (prop.name) satu per satu (nama dan harga).
