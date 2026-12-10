# Agenda Tugas Siswa (TP6_MiniProject_Kenzie)

Nama siswa: Kenzie Gavrila Simanjutak
Kelas: XI TIP 3

## Latar Belakang dan Masalah
Siswa sering lupa tugas sekolah karena catatan tersebar di buku, chat, dan ingatan.
Aplikasi console ini membantu mencatat tugas, mencari tugas berdasarkan ID, dan
menandai tugas yang sudah selesai agar daftar tugas tetap rapi.

## Pengguna dan Tujuan
- Pengguna: siswa yang ingin mencatat tugas sekolah secara sederhana.
- Tujuan: tugas tercatat rapi, mudah dicari, statusnya jelas, dan data tidak hilang saat program ditutup.

## Fitur Utama
1. Tambah tugas (ID unik, judul tidak boleh kosong)
2. Tampilkan seluruh tugas beserta status
3. Cari tugas berdasarkan ID (tidak peka huruf besar/kecil)
4. Ubah status tugas (Belum <-> Selesai)
5. Simpan data ke berkas `agenda_tugas_tp6.txt`
6. Hapus tugas (fitur tambahan)
7. Statistik tugas: total, selesai, belum (fitur tambahan)

## Teknologi dan Struktur Berkas
- Kotlin/JVM Console, IntelliJ IDEA, Git
- `src/Model.kt` : data class `Tugas`
- `src/TugasService.kt` : tambah, tampil, cari, ubah status, hapus, statistik
- `src/Penyimpanan.kt` : baca dan tulis berkas teks format `id;judul;selesai`
- `src/Main.kt` : menu, input pengguna, dan pemanggilan fitur

## Cara Menjalankan
1. Buka folder proyek di IntelliJ IDEA.
2. Buka `src/Main.kt` lalu klik tombol Run pada `fun main()`.
3. Pilih menu dengan mengetik angka 0-7.

## Contoh Penggunaan atau Output
```
=== AGENDA TUGAS ===
Pilihan: 2
1. T01 | Membuat laporan TP6 | Selesai
2. T03 | Mengerjakan tugas Mobile | Belum
```

## Hasil Pengujian
| No | Kondisi | Hasil |
|----|---------|-------|
| 1 | Mulai tanpa berkas | Daftar kosong, program tetap berjalan |
| 2 | Tambah tugas valid | Tugas ditambahkan |
| 3 | ID duplikat / ID diawali spasi | Ditolak (setelah perbaikan) |
| 4 | Judul kosong | Ditolak |
| 5 | Cari ID ada / tidak ada | Data tampil / pesan tidak ditemukan |
| 6 | Ubah status | Status berubah |
| 7 | Pilihan menu salah | Pesan pilihan tidak tersedia |
| 8 | Simpan lalu buka ulang | Data tetap tersedia |
| 9 | Baris berkas rusak | Baris dilewati tanpa menghentikan program |
| 10 | Judul mengandung `;` | Ditolak (setelah perbaikan) |

## Pembagian Tugas dan Branch
Dikerjakan secara individu oleh Kenzie.
- `fitur-menu` : model, service, dan menu utama
- `fitur-penyimpanan` : simpan dan muat berkas
- `fitur-hapus-statistik` : hapus tugas dan statistik

## Riwayat Pengembangan Ringkas
Struktur awal -> README -> nama proyek -> menu utama -> penyimpanan berkas ->
hapus & statistik -> perbaikan validasi ID -> perbaikan pemisah titik koma -> README lengkap.

## Keterbatasan dan Rencana Pengembangan
- Belum ada tanggal tenggat dan pengurutan berdasarkan tenggat.
- Belum ada fitur edit judul tugas.
- Data disimpan sebagai teks biasa, belum terenkripsi.
