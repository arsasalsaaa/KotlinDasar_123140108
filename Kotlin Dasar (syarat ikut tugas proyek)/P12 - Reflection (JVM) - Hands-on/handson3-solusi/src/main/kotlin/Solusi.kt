import kotlin.reflect.full.memberProperties
import kotlin.reflect.full.findAnnotation
import kotlin.reflect.jvm.javaField

// Hands-on 3: Custom Annotation + Reflection Validator
// Tugas: Buat annotation class @Required, lalu fungsi validate(obj) yang
// mengecek semua property beranotasi @Required tidak boleh null atau
// String kosong/blank. Kembalikan daftar NAMA FIELD yang gagal validasi.
//
// CATATAN: File ini SENGAJA belum bisa di-compile sampai kamu melengkapi
// semua TODO di bawah — itu normal untuk latihan ini!

// TODO 1: Buat annotation class bernama Required.
//         Jangan lupa @Target(AnnotationTarget.FIELD) dan
//         @Retention(AnnotationRetention.RUNTIME) — tanpa RUNTIME,
//         annotation tidak akan terbaca saat reflection!
@Target(AnnotationTarget.FIELD, AnnotationTarget.PROPERTY)
@Retention(AnnotationRetention.RUNTIME)
annotation class Required

data class RegistrasiForm(
    @Required val nama: String,
    @Required val email: String,
    val alamat: String? // opsional, tidak wajib diisi
)

fun validate(obj: Any): List<String> {
    val gagal = mutableListOf<String>()

    // TODO 2: Iterasi memberProperties dari obj::class
    for (property in obj::class.memberProperties) {
        // TODO 3: Untuk tiap property, cek apakah punya annotation @Required
        //         dengan property.javaField?.getAnnotation(Required::class.java) != null
        //         (atau bila menganotasi property Kotlin: findAnnotation<Required>())
        val hasRequiredAnnotation = property.findAnnotation<Required>() != null ||
                property.javaField?.getAnnotation(Required::class.java) != null

        if (hasRequiredAnnotation) {
            // TODO 4: Jika beranotasi @Required, ambil nilainya dengan property.getter.call(obj)
            val value = property.getter.call(obj)

            // TODO 5: Jika nilai null ATAU (String dan blank), tambahkan property.name ke `gagal`
            if (value == null || (value is String && value.isBlank())) {
                gagal.add(property.name)
            }
        }
    }

    return gagal
}

fun main() {
    val formValid = RegistrasiForm("Siti", "siti@mail.com", null)
    println("Form valid -> gagal: ${validate(formValid)}") // gagal: []

    val formInvalid = RegistrasiForm("", "budi@mail.com", "Jl. Merdeka")
    println("Form invalid -> gagal: ${validate(formInvalid)}") // gagal: [nama]
}

// === Penjelasan ====
// TODO 1 (@Target(...) @Retention(...) annotation class Required):
// Membuat kelas custom annotation bernama @Required. Diberi anotasi @Target(AnnotationTarget.FIELD,
// AnnotationTarget.PROPERTY) agar dapat dipasang pada field maupun properti Kotlin, serta @Retention(AnnotationRetention.RUNTIME)
// wajib digunakan agar anotasi tersebut tersimpan dalam bytecode dan dapat dibaca oleh Reflection API saat aplikasi berjalan (runtime).

// TODO 2 (for (property in obj::class.memberProperties)):
// Mengambil daftar semua properti dari objek obj untuk dikoreksi satu per satu secara dinamis.

// TODO 3 (property.findAnnotation<Required>() / property.javaField?.getAnnotation(...)):
// Memeriksa apakah properti tersebut memiliki anotasi @Required baik melalui ekstensi Kotlin (findAnnotation<Required>())
// maupun Java Field Reflection (javaField?.getAnnotation(...)).

// TODO 4 (val value = property.getter.call(obj)):
// Mengakses nilai asli dari properti beranotasi @Required pada instance obj menggunakan getter call.

// TODO 5 (if (value == null || (value is String && value.isBlank()))):
// Melakukan validasi syarat: jika nilai tersebut null atau bernilai String yang kosong/hanya berisi spasi (blank),
// maka nama properti (property.name) akan dimasukkan ke dalam list gagal. Fungsi mengembalikan daftar nama field yang gagal divalidasi.