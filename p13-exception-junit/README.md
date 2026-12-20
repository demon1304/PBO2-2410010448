# Praktikum 13 – Exception Handling dan Unit Test

## 1. Hasil Pengujian

Pengujian dilakukan menggunakan JUnit 5 melalui Apache NetBeans/Maven. Seluruh 33 test harus lulus tanpa mengubah atau menghapus file pengujian.

Rincian target pengujian:

| Kelas Pengujian | Jumlah Test |
|---|---:|
| `ValidatorTest` | 17 |
| `PeminjamanServiceTest` | 12 |
| `PerpanjanganTest` | 4 |
| **Total** | **33** |

### Screenshot Test Results

Simpan screenshot asli panel **Test Results** dari NetBeans yang memperlihatkan 33 test lulus pada:

`docs/screenshots/test-results.png`

Kemudian gambar akan ditampilkan di bawah ini:

![Test Results – 33 test lulus](docs/screenshots/test-results.png)

> Ganti file gambar di lokasi tersebut dengan screenshot hasil pengujian milik sendiri. Jangan menggunakan screenshot yang belum menunjukkan 33 test lulus.

## 2. Catatan Hasil Eksperimen Praktikum 6

Setiap eksperimen dilakukan secara terpisah. Setelah hasilnya dicatat, kode dikembalikan ke kondisi semula sebelum eksperimen berikutnya.

### Eksperimen 1 – Mengubah `DENDA_PER_HARI`

**Perubahan:** Nilai `DENDA_PER_HARI` diubah dari `1000` menjadi `2000`.

**Analisis:** Nilai denda per hari menjadi dua kali lipat. Test yang mengharapkan hasil denda berdasarkan tarif awal dapat gagal karena nilai aktual berubah.

**Test yang gagal dan pesan aktual:** *Isi berdasarkan hasil pengujian.*

### Eksperimen 2 – Menghapus `Math.max()` pada `hitungDenda()`

**Perubahan:** Ekspresi `Math.max(0, hariTerlambat)` dihapus sehingga perhitungan menggunakan `hariTerlambat * DENDA_PER_HARI`.

**Analisis:** Jika buku dikembalikan sebelum jatuh tempo, jumlah hari terlambat dapat bernilai negatif. Akibatnya, perhitungan denda juga dapat menjadi negatif, padahal denda seharusnya tidak kurang dari nol.

**Test yang gagal dan pesan aktual:** *Isi berdasarkan hasil pengujian.*

### Eksperimen 3 – Menonaktifkan pemeriksaan `sudahKembali()` pada `kembalikan()`

**Perubahan:** Pemeriksaan `peminjaman.sudahKembali()` pada method `kembalikan()` dijadikan komentar.

**Analisis:** Service tidak lagi menolak peminjaman yang sudah dikembalikan. Hal ini memungkinkan proses pengembalian dilakukan kembali dan melanggar aturan bisnis.

**Test yang gagal dan pesan aktual:** *Isi berdasarkan hasil pengujian.*

### Eksperimen 4 – Menghapus anotasi `@BeforeEach`

**Perubahan:** Anotasi `@BeforeEach` pada `PeminjamanServiceTest` dihapus.

**Analisis:** Persiapan data tidak lagi dijalankan sebelum setiap test. Akibatnya, kondisi data antar-test dapat saling memengaruhi dan hasil pengujian bisa menjadi tidak konsisten.

**Test yang gagal dan pesan aktual:** *Isi berdasarkan hasil pengujian.*

## 3. Deklarasi Penggunaan AI

Dalam pengerjaan praktikum ini, saya menggunakan **ChatGPT dari OpenAI** sebagai alat bantu.

AI digunakan untuk:
1. Membantu memahami materi exception handling dan unit test.
2. Membantu menyusun implementasi method `perpanjang()` sesuai aturan pada modul.
3. Membantu menganalisis kesalahan kompilasi dan pengujian.
4. Membantu menyusun dokumentasi `README.md`.

Kode tetap diperiksa dan dijalankan kembali secara mandiri menggunakan Apache NetBeans dan Maven.

## 4. Kesimpulan

Exception handling digunakan untuk menangani pelanggaran aturan peminjaman dengan pesan yang jelas. Unit test JUnit 5 digunakan untuk memeriksa perilaku program dan membantu menemukan kesalahan ketika implementasi diubah. Fitur perpanjangan peminjaman menambah masa pinjam selama 7 hari, hanya dapat dilakukan satu kali, serta ditolak jika peminjaman sudah terlambat atau telah dikembalikan.
