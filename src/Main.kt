fun main() {
    val daftar = mutableListOf<Tugas>()
    val service = TugasService(daftar)
    var pilihan: Int

    do {
        println("\n=== AGENDA TUGAS ===")
        println("1. Tambah tugas")
        println("2. Tampilkan tugas")
        println("3. Cari tugas")
        println("4. Ubah status")
        println("0. Keluar")
        print("Pilihan: ")
        pilihan = readln().toIntOrNull() ?: -1

        when (pilihan) {
            1 -> {
                print("ID tugas: ")
                val id = readln()
                print("Judul tugas: ")
                val judul = readln()
                println(if (service.tambah(id, judul))
                    "Tugas ditambahkan" else "Data tidak valid atau ID duplikat")
            }
            2 -> service.tampilkan()
            3 -> {
                print("ID yang dicari: ")
                val hasil = service.cari(readln())
                println(hasil ?: "Tugas tidak ditemukan")
            }
            4 -> {
                print("ID tugas: ")
                println(if (service.ubahStatus(readln()))
                    "Status diubah" else "Tugas tidak ditemukan")
            }
            0 -> println("Program selesai")
            else -> println("Pilihan tidak tersedia")
        }
    } while (pilihan != 0)
}