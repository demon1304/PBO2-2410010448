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
class StatusPeminjamanTest {

    @Test
    void jumlahStatusHarusEmpat() {
        assertEquals(4, StatusPeminjaman.values().length);
    }

    @Test
    void statusSemuaMemilikiLabelBenar() {
        assertEquals("Semua status", StatusPeminjaman.SEMUA.toString());
    }

    @Test
    void statusBelumKembaliMemilikiLabelBenar() {
        assertEquals("Belum kembali", StatusPeminjaman.BELUM_KEMBALI.toString());
    }

    @Test
    void statusTerlambatMemilikiLabelBenar() {
        assertEquals("Terlambat", StatusPeminjaman.TERLAMBAT.toString());
    }

    @Test
    void statusSudahKembaliMemilikiLabelBenar() {
        assertEquals("Sudah kembali", StatusPeminjaman.SUDAH_KEMBALI.toString());
    }
}