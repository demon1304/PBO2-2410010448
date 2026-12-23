/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Ricky Abdillah
 */
class RekapBukuTest {

    @Test
    void kodeBukuSesuaiDenganData() {
        RekapBuku rekap = buatRekap();

        assertEquals("BK001", rekap.kode());
    }

    @Test
    void judulBukuSesuaiDenganData() {
        RekapBuku rekap = buatRekap();

        assertEquals("Pemrograman Java", rekap.judul());
    }

    @Test
    void jumlahPinjamSesuaiDenganData() {
        RekapBuku rekap = buatRekap();

        assertEquals(12, rekap.jumlahPinjam());
    }

    @Test
    void totalDendaSesuaiDenganData() {
        RekapBuku rekap = buatRekap();

        assertEquals(50000L, rekap.totalDenda());
    }

    @Test
    void rekapBukuMendukungNilaiNol() {
        RekapBuku rekap = new RekapBuku("BK002", "Basis Data", 0, 0L);

        assertAll(
                () -> assertEquals(0, rekap.jumlahPinjam()),
                () -> assertEquals(0L, rekap.totalDenda())
        );
    }

    private RekapBuku buatRekap() {
        return new RekapBuku(
                "BK001",
                "Pemrograman Java",
                12,
                50000L
        );
    }
}