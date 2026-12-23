
# P14 - SiPerpus (Sistem Informasi Perpustakaan)

## Deskripsi
SiPerpus merupakan aplikasi desktop berbasis Java untuk mengelola data perpustakaan. Aplikasi ini dibuat menggunakan Java Swing, Maven, JDBC, dan MySQL.

## Fitur Aplikasi
1. CRUD data anggota.
2. CRUD data buku.
3. Transaksi peminjaman dan pengembalian buku.
4. Pengelolaan stok buku secara otomatis.
5. Perhitungan denda keterlambatan.
6. Laporan riwayat peminjaman.
7. Filter laporan berdasarkan status peminjaman.
8. Rekap peminjaman buku.
9. Ekspor laporan ke format CSV.

## Teknologi
- Java 21
- Maven
- Java Swing
- MySQL
- JDBC
- FlatLaf
- JUnit 5

## Struktur Pengujian
Pengujian unit dilakukan menggunakan JUnit 5.

Hasil pengujian:
- Total pengujian: 39
- Status: Lulus

## Screenshot


## Jawaban Praktikum 6

**1. Apa yang terjadi jika `IS NULL` diganti menjadi `= NULL` pada `LaporanDaoJdbc.peminjamanAktif`?**

Jika kondisi `IS NULL` diganti menjadi `= NULL`, data peminjaman yang belum dikembalikan tidak akan ditampilkan dengan benar. Hal ini terjadi karena SQL menggunakan `IS NULL` untuk memeriksa nilai NULL. Operator `= NULL` tidak menghasilkan kondisi TRUE. Setelah eksperimen, kondisi dikembalikan menjadi `IS NULL`.

**2. Apa pesan yang muncul ketika anggota yang sama meminjam buku sampai empat kali, dan kelas mana yang menghasilkannya?**

Sistem menolak peminjaman ketika anggota sudah mencapai batas maksimal peminjaman aktif. Pesan penolakan ditampilkan melalui `PeminjamanController`, sedangkan pemeriksaan aturan bisnis dilakukan oleh `PeminjamanService` dan kesalahannya disampaikan melalui `AturanPeminjamanException`.

**3. Mengapa stok langsung berubah setelah buku dikembalikan, meskipun tidak menekan tombol pada tab Buku?**

Ketika pengembalian berhasil, service memperbarui data transaksi sekaligus menambah stok buku di database. Setelah proses tersebut, `PeminjamanController` memanggil `muatData()` untuk memperbarui data. Selain itu, `JendelaUtama` menjalankan aksi penyegaran setiap tab dibuka. Karena itu, stok terbaru langsung terlihat ketika tab Buku dipilih.

## Jawaban Tugas 2

**1. Mengapa hasil laporan dengan periode 01/09/2026 sampai 30/09/2026 dan status Terlambat dapat berbeda jika dicoba pada hari lain?**

Karena status keterlambatan ditentukan berdasarkan tanggal saat laporan dijalankan. Peminjaman yang belum dikembalikan dan tanggal jatuh temponya sudah lewat akan dikategorikan sebagai terlambat. Oleh karena itu, hasil laporan dapat berubah seiring berjalannya waktu dan pengembalian buku.

**2. Apakah kolom Denda pada file CSV dapat dijumlahkan menggunakan rumus SUM di Excel?**

Ya. Kolom Denda diekspor sebagai nilai angka, bukan teks berformat rupiah. Dengan demikian, Excel dapat mengenali nilainya sebagai angka dan menjumlahkannya menggunakan rumus `SUM`.

**3. Bagaimana hasil pencetakan menggunakan Microsoft Print to PDF?**

Fitur cetak menghasilkan dokumen PDF dari tabel laporan. Judul laporan ditampilkan sebagai bagian dari informasi cetak, sedangkan nomor halaman membantu menunjukkan urutan halaman dokumen. Hasil akhir perlu diperiksa untuk memastikan judul dan nomor halaman tampil dengan benar.

## Pernyataan Penggunaan AI
AI digunakan sebagai alat bantu untuk memahami konsep pemrograman, menyusun dan memeriksa kode, serta membantu proses debugging. Seluruh implementasi dan pengujian dilakukan kembali pada lingkungan proyek.
