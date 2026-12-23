/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.controller;

import id.ac.uniska.pbo2.p14.siperpus.dao.PeminjamanDao;
import id.ac.uniska.pbo2.p14.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.p14.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.p14.siperpus.model.StatusPeminjaman;
import id.ac.uniska.pbo2.p14.siperpus.util.EksporCsv;
import id.ac.uniska.pbo2.p14.siperpus.view.PanelLaporan;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 *
 * @author Ricky Abdillah
 */
public class LaporanController {

    private final PeminjamanDao dao;
    private final PanelLaporan view;

    private List<BarisLaporan> dataLaporan = List.of();
    private List<RekapBuku> dataRekap = List.of();

    public LaporanController(PeminjamanDao dao, PanelLaporan view) {
        this.dao = dao;
        this.view = view;

        view.getTombolSegarkan().addActionListener(e -> segarkan());
        view.getTombolEksporLaporan().addActionListener(
                e -> eksporLaporan()
        );
        view.getTombolEksporRekap().addActionListener(
                e -> eksporRekap()
        );
    }

    public void segarkan() {
        try {
            StatusPeminjaman status = view.getStatusFilter();

            dataLaporan = dao.semuaLaporan(status, LocalDate.now());
            dataRekap = dao.rekapBuku();

            view.tampilkanDataLaporan(dataLaporan);
            view.tampilkanDataRekap(dataRekap);

        } catch (Exception e) {
            view.tampilkanKesalahan(
                    "Gagal memuat laporan: " + e.getMessage()
            );
        }
    }

    private void eksporLaporan() {
        if (dataLaporan.isEmpty()) {
            view.tampilkanInfo("Tidak ada data riwayat untuk diekspor.");
            return;
        }

        JFileChooser chooser = buatPemilihFile("Riwayat-Peminjaman.csv");

        if (chooser.showSaveDialog(view) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        Path lokasi = pastikanEkstensiCsv(chooser.getSelectedFile().toPath());

        try {
            EksporCsv.eksporLaporan(lokasi, dataLaporan);
            view.tampilkanInfo("Riwayat berhasil diekspor ke:\n" + lokasi);
        } catch (IOException e) {
            view.tampilkanKesalahan(
                    "Gagal mengekspor riwayat: " + e.getMessage()
            );
        }
    }

    private void eksporRekap() {
        if (dataRekap.isEmpty()) {
            view.tampilkanInfo("Tidak ada data rekap untuk diekspor.");
            return;
        }

        JFileChooser chooser = buatPemilihFile("Rekap-Buku.csv");

        if (chooser.showSaveDialog(view) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        Path lokasi = pastikanEkstensiCsv(chooser.getSelectedFile().toPath());

        try {
            EksporCsv.eksporRekap(lokasi, dataRekap);
            view.tampilkanInfo("Rekap berhasil diekspor ke:\n" + lokasi);
        } catch (IOException e) {
            view.tampilkanKesalahan(
                    "Gagal mengekspor rekap: " + e.getMessage()
            );
        }
    }

    private JFileChooser buatPemilihFile(String namaFile) {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new java.io.File(namaFile));
        chooser.setFileFilter(
                new FileNameExtensionFilter("File CSV (*.csv)", "csv")
        );
        return chooser;
    }

    private Path pastikanEkstensiCsv(Path lokasi) {
        if (!lokasi.getFileName().toString()
                .toLowerCase().endsWith(".csv")) {
            return Path.of(lokasi.toString() + ".csv");
        }
        return lokasi;
    }
}