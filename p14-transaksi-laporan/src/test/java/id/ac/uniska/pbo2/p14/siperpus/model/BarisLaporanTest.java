/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

/**
 *
 * @author Ricky Abdillah
 */
class BarisLaporanTest {

    private final LocalDate acuan = LocalDate.of(2026, 12, 23);

    @Test
    void statusDipinjamJikaBelumJatuhTempo() {
        BarisLaporan laporan = buatLaporan(
                acuan.minusDays(2),
                acuan.plusDays(3),
                null
        );

        assertEquals("Dipinjam", laporan.status(acuan));
    }

    @Test
    void statusTerlambatJikaMelewatiJatuhTempo() {
        BarisLaporan laporan = buatLaporan(
                acuan.minusDays(5),
                acuan.minusDays(1),
                null
        );

        assertEquals("Terlambat", laporan.status(acuan));
    }

    @Test
    void statusDipinjamPadaTanggalJatuhTempo() {
        BarisLaporan laporan = buatLaporan(
                acuan.minusDays(7),
                acuan,
                null
        );

        assertEquals("Dipinjam", laporan.status(acuan));
    }

    @Test
    void statusKembaliJikaSudahDikembalikan() {
        BarisLaporan laporan = buatLaporan(
                acuan.minusDays(10),
                acuan.minusDays(3),
                acuan.minusDays(2)
        );

        assertEquals("Kembali", laporan.status(acuan));
    }

    private BarisLaporan buatLaporan(
            LocalDate pinjam,
            LocalDate jatuhTempo,
            LocalDate kembali) {

        return new BarisLaporan(
                1, "2410010448", "Ricky",
                "BK001", "Pemrograman Java",
                pinjam, jatuhTempo, kembali, 0
        );
    }
}