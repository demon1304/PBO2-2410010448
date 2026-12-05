# Praktikum 11 – Akses Database dengan JDBC

## 1. Screenshot Output CrudAnggotaKonsol

<img width="1917" height="1080" alt="{939FC34A-48E2-4C8D-85D9-FE224215F9FD}" src="https://github.com/user-attachments/assets/bd72d738-efc4-4796-8d86-b7c89076aa05" />



## 2. Jawaban Eksperimen Praktikum 6

### a. Apa yang terjadi ketika aplikasi menggunakan Statement dan menggabungkan input pengguna langsung ke dalam query SQL?

Penggabungan input pengguna secara langsung ke dalam query SQL dapat menyebabkan SQL Injection. Input tertentu dapat mengubah struktur atau logika perintah SQL sehingga query berjalan tidak sesuai tujuan awal.

### b. Mengapa PreparedStatement lebih aman dibandingkan Statement?

PreparedStatement lebih aman karena memisahkan perintah SQL dengan nilai input pengguna. Parameter diperlakukan sebagai data, bukan sebagai bagian dari perintah SQL. Dengan demikian, risiko SQL Injection dapat dikurangi.

### c. Apa fungsi tanda tanya (?) pada PreparedStatement?

Tanda tanya (?) merupakan placeholder atau tempat untuk parameter yang nilainya akan diisi menggunakan method seperti setString(), setInt(), dan setDouble().

### d. Apa kesimpulan dari eksperimen SQL Injection?

PreparedStatement lebih disarankan untuk menjalankan query yang menggunakan input pengguna karena membantu mencegah manipulasi query SQL. Penggunaan parameter juga membuat kode lebih terstruktur dan aman.

## 3. Deklarasi Penggunaan AI

Dalam pengerjaan Praktikum 11 ini, saya menggunakan **ChatGPT (OpenAI)** sebagai alat bantu untuk:

1. Memahami konsep JDBC dan koneksi database MySQL.
2. Membantu menjelaskan penggunaan PreparedStatement dan operasi CRUD.
3. Membantu memeriksa serta memperbaiki kesalahan kode Java dan konfigurasi Maven.
4. Memberikan panduan penggunaan Git dan GitHub.
5. Membantu menyusun dokumentasi README.md.

Seluruh kode dan hasil program tetap diperiksa dan diuji kembali oleh saya secara langsung.
