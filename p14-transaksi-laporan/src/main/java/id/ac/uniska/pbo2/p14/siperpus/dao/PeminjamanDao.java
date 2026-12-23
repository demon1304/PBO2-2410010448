/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.dao;

import id.ac.uniska.pbo2.p14.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.p14.siperpus.model.Peminjaman;
import id.ac.uniska.pbo2.p14.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.p14.siperpus.model.StatusPeminjaman;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author Ricky Abdillah
 */
public interface PeminjamanDao {

    void tambah(Peminjaman peminjaman);

    void kembalikan(int id, LocalDate tanggalKembali, long denda);

    List<BarisLaporan> semuaLaporan(
            StatusPeminjaman status,
            LocalDate tanggalAcuan
    );

    List<RekapBuku> rekapBuku();
}