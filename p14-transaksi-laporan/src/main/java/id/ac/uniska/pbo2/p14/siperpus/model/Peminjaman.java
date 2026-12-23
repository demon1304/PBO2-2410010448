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
public record Peminjaman(
        int id,
        int anggotaId,
        int bukuId,
        LocalDate tanggalPinjam,
        LocalDate jatuhTempo,
        LocalDate tanggalKembali,
        long denda) {

    public Peminjaman denganId(int idBaru) {
        return new Peminjaman(
                idBaru,
                anggotaId,
                bukuId,
                tanggalPinjam,
                jatuhTempo,
                tanggalKembali,
                denda
        );
    }
}