# P12 - Integrasi GUI dan Database dengan DAO

## Identitas Project

-   **Nama Project:** `p12-dao-jdbc-siperpus`
-   **Mata Kuliah:** Pemrograman Berorientasi Objek 2 (PBO2)
-   **Nama:** Ricky Abdillah
-   **NPM:** 2410010448
-   **Kelas:** 5C Reguler Banjarmasin

## Deskripsi Project

Project ini merupakan aplikasi Sistem Informasi Perpustakaan (SiPerpus)
yang mengintegrasikan Graphical User Interface (GUI) dengan database
MySQL menggunakan pola **Data Access Object (DAO)**.

Aplikasi dikembangkan menggunakan Java Swing dan Maven. Pola DAO
digunakan untuk memisahkan proses akses database dari bagian tampilan
dan pengendali aplikasi.

## Teknologi yang Digunakan

-   Java
-   Java Swing
-   Maven
-   MySQL
-   JDBC (Java Database Connectivity)
-   MySQL Connector/J
-   FlatLaf

## Fitur Aplikasi

1.  **Create (Tambah):** menambahkan data buku baru ke database.
2.  **Read (Tampil):** menampilkan daftar buku yang tersimpan di
    database.
3.  **Update (Ubah):** mengubah informasi buku yang sudah tersimpan.
4.  **Delete (Hapus):** menghapus data buku dari database.
5.  **Pencarian:** mencari buku berdasarkan kata kunci.

## Struktur dan Implementasi

Project menerapkan pola DAO dengan pembagian tanggung jawab sebagai
berikut:

-   `model`: menyimpan representasi data buku.
-   `dao`: menyediakan interface dan mekanisme akses data.
-   `dao.jdbc`: implementasi DAO menggunakan JDBC untuk berkomunikasi
    dengan MySQL.
-   `controller`: menghubungkan tampilan dengan proses pengolahan data.
-   `view`: menyediakan tampilan GUI aplikasi.
-   `config`: mengatur konfigurasi dan koneksi database.

## Konfigurasi Database

1.  Jalankan MySQL melalui Laragon atau aplikasi server database yang
    digunakan.
2.  Buat database dengan nama `pbo2_perpustakaan`.
3.  Import file SQL yang tersedia pada folder `database`.
4.  Salin `config.example.properties` menjadi `config.properties`.
5.  Sesuaikan konfigurasi database pada file `config.properties`.

Contoh konfigurasi:

``` properties
db.url=jdbc:mysql://localhost:3306/pbo2_perpustakaan
db.user=root
db.password=
```

**Catatan keamanan:** `config.properties` merupakan konfigurasi lokal.
Jangan unggah file tersebut ke repository jika berisi kata sandi atau
informasi rahasia. Pastikan `.gitignore` mengecualikan file
`config.properties`.

## Hasil Pengujian

Pengujian aplikasi telah dilakukan dengan hasil berikut:

  Pengujian               Hasil
  ----------------------- ----------
  Koneksi database        Berhasil
  Menampilkan data buku   Berhasil
  Menambahkan data buku   Berhasil
  Mengubah data buku      Berhasil
  Menghapus data buku     Berhasil
  Pencarian data buku     Berhasil

## Jawaban Eksperimen Praktikum 6

> **Lengkapi bagian ini berdasarkan pertanyaan dan hasil eksperimen
> Praktikum 6 pada Modul 12.** Pertanyaan eksperimen belum tersedia saat
> README ini dibuat, sehingga jawaban belum diisi agar tidak memberikan
> jawaban yang tidak sesuai dengan modul.

1.  **Pertanyaan eksperimen 1:**\
    Jawaban: *(Isi berdasarkan hasil eksperimen.)*

2.  **Pertanyaan eksperimen 2:**\
    Jawaban: *(Isi berdasarkan hasil eksperimen.)*

3.  **Pertanyaan eksperimen berikutnya (jika ada):**\
    Jawaban: *(Isi berdasarkan hasil eksperimen.)*

## Deklarasi Penggunaan Artificial Intelligence (AI)

Dalam pengerjaan Praktikum 12, saya menggunakan **ChatGPT dari OpenAI**
sebagai alat bantu.

AI digunakan untuk:

1.  Membantu memahami instruksi dan konsep integrasi GUI dengan database
    menggunakan pola DAO.
2.  Membantu memahami struktur project Java, JDBC, dan implementasi DAO.
3.  Membantu mengidentifikasi serta memperbaiki kesalahan kode selama
    proses pengembangan.
4.  Membantu menyusun dokumentasi dan file `README.md`.

Kode dan hasil pengerjaan diperiksa, dijalankan, serta diuji kembali
secara mandiri. Pengujian aplikasi dilakukan untuk memastikan koneksi
database dan fitur CRUD berjalan sesuai kebutuhan.
