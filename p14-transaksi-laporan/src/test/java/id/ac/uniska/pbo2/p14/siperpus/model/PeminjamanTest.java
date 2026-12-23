/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.model;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Ricky Abdillah
 */
class PeminjamanTest {

    @Test
    void denganIdMengubahIdPeminjaman() {
        Peminjaman awal = buatPeminjaman();
        Peminjaman hasil = awal.denganId(10);

        assertEquals(10, hasil.id());
    }

    @Test
    void denganIdMempertahankanAnggotaId() {
        Peminjaman hasil = buatPeminjaman().denganId(10);

        assertEquals(2, hasil.anggotaId());
    }

    @Test
    void denganIdMempertahankanBukuId() {
        Peminjaman hasil = buatPeminjaman().denganId(10);

        assertEquals(5, hasil.bukuId());
    }

    @Test
    void denganIdMempertahankanTanggalPinjam() {
        Peminjaman hasil = buatPeminjaman().denganId(10);

        assertEquals(LocalDate.of(2026, 12, 1), hasil.tanggalPinjam());
    }

    @Test
    void denganIdMempertahankanTanggalJatuhTempo() {
        Peminjaman hasil = buatPeminjaman().denganId(10);

        assertEquals(LocalDate.of(2026, 12, 8), hasil.jatuhTempo());
    }

    private Peminjaman buatPeminjaman() {
        return new Peminjaman(
                1,
                2,
                5,
                LocalDate.of(2026, 12, 1),
                LocalDate.of(2026, 12, 8),
                null,
                0
        );
    }
}