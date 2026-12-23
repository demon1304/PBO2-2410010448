/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.model;

import java.time.LocalDate;

/**
 *
 * @author Ricky Abdillah
 */
public record BarisLaporan(
        int idPeminjaman,
        String npm,
        String namaAnggota,
        String kodeBuku,
        String judulBuku,
        LocalDate tanggalPinjam,
        LocalDate jatuhTempo,
        LocalDate tanggalKembali,
        long denda) {

    /** Status dibandingkan dengan tanggal acuan, biasanya hari ini. */
    public String status(LocalDate acuan) {
        if (tanggalKembali != null) {
            return "Kembali";
        }
        return jatuhTempo.isBefore(acuan) ? "Terlambat" : "Dipinjam";
    }
}