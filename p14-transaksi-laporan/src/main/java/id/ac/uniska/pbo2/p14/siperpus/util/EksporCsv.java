/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.util;

import id.ac.uniska.pbo2.p14.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.p14.siperpus.model.RekapBuku;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author Ricky Abdillah
 */
public final class EksporCsv {

    private EksporCsv() {
    }

    public static void eksporLaporan(
            Path lokasi,
            List<BarisLaporan> data) throws IOException {

        try (BufferedWriter writer = Files.newBufferedWriter(
                lokasi, StandardCharsets.UTF_8)) {

            writer.write('\uFEFF');

            tulisBaris(writer, List.of(
                    "ID Peminjaman",
                    "NPM",
                    "Nama Anggota",
                    "Kode Buku",
                    "Judul Buku",
                    "Tanggal Pinjam",
                    "Jatuh Tempo",
                    "Tanggal Kembali",
                    "Denda",
                    "Status"
            ));

            for (BarisLaporan r : data) {
                tulisBaris(writer, List.of(
                        String.valueOf(r.idPeminjaman()),
                        r.npm(),
                        r.namaAnggota(),
                        r.kodeBuku(),
                        r.judulBuku(),
                        Format.tanggal(r.tanggalPinjam()),
                        Format.tanggal(r.jatuhTempo()),
                        Format.tanggal(r.tanggalKembali()),
                        Format.rupiah(r.denda()),
                        r.status(LocalDate.now())
                ));
            }
        }
    }

    public static void eksporRekap(
            Path lokasi,
            List<RekapBuku> data) throws IOException {

        try (BufferedWriter writer = Files.newBufferedWriter(
                lokasi, StandardCharsets.UTF_8)) {

            writer.write('\uFEFF');

            tulisBaris(writer, List.of(
                    "Kode Buku",
                    "Judul Buku",
                    "Jumlah Dipinjam",
                    "Total Denda"
            ));

            for (RekapBuku r : data) {
                tulisBaris(writer, List.of(
                        r.kode(),
                        r.judul(),
                        String.valueOf(r.jumlahPinjam()),
                        Format.rupiah(r.totalDenda())
                ));
            }
        }
    }

    private static void tulisBaris(
            BufferedWriter writer,
            List<String> kolom) throws IOException {

        for (int i = 0; i < kolom.size(); i++) {
            if (i > 0) {
                writer.write(';');
            }

            writer.write("\"");
            writer.write(kolom.get(i)
                    .replace("\"", "\"\""));
            writer.write("\"");
        }

        writer.newLine();
    }
}