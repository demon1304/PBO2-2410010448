
package id.ac.uniska.pbo2.p14.siperpus;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.p14.siperpus.config.Database;
import id.ac.uniska.pbo2.p14.siperpus.controller.AnggotaController;
import id.ac.uniska.pbo2.p14.siperpus.controller.BukuController;
import id.ac.uniska.pbo2.p14.siperpus.controller.LaporanController;
import id.ac.uniska.pbo2.p14.siperpus.controller.PeminjamanController;
import id.ac.uniska.pbo2.p14.siperpus.dao.jdbc.AnggotaDaoJdbc;
import id.ac.uniska.pbo2.p14.siperpus.dao.jdbc.BukuDaoJdbc;
import id.ac.uniska.pbo2.p14.siperpus.dao.jdbc.PeminjamanDaoJdbc;
import id.ac.uniska.pbo2.p14.siperpus.view.PanelAnggota;
import id.ac.uniska.pbo2.p14.siperpus.view.PanelBuku;
import id.ac.uniska.pbo2.p14.siperpus.view.PanelLaporan;
import id.ac.uniska.pbo2.p14.siperpus.view.PanelPeminjaman;
import java.sql.Connection;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;

public class P14TransaksiLaporan {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                FlatLightLaf.setup();

                try (Connection conn = Database.buka()) {
                    System.out.println("Koneksi database berhasil!");
                }

                AnggotaDaoJdbc anggotaDao = new AnggotaDaoJdbc();
                BukuDaoJdbc bukuDao = new BukuDaoJdbc();
                PeminjamanDaoJdbc peminjamanDao = new PeminjamanDaoJdbc();

                PanelAnggota panelAnggota = new PanelAnggota();
                PanelBuku panelBuku = new PanelBuku();
                PanelPeminjaman panelPeminjaman = new PanelPeminjaman();
                PanelLaporan panelLaporan = new PanelLaporan();

                AnggotaController anggotaController =
                        new AnggotaController(anggotaDao, panelAnggota);

                BukuController bukuController =
                        new BukuController(bukuDao, panelBuku);

                PeminjamanController peminjamanController =
                        new PeminjamanController(
                                peminjamanDao,
                                anggotaDao,
                                bukuDao,
                                panelPeminjaman
                        );

                LaporanController laporanController =
                        new LaporanController(peminjamanDao, panelLaporan);

                anggotaController.segarkan();
                bukuController.segarkan();
                peminjamanController.segarkan();
                laporanController.segarkan();

                JTabbedPane tabs = new JTabbedPane();
                tabs.addTab("Data Anggota", panelAnggota);
                tabs.addTab("Data Buku", panelBuku);
                tabs.addTab("Transaksi", panelPeminjaman);
                tabs.addTab("Laporan", panelLaporan);

                JFrame frame = new JFrame("SiPerpus - Sistem Perpustakaan");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setContentPane(tabs);
                frame.setSize(1100, 650);
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        null,
                        "Aplikasi gagal dijalankan:\n" + e.getMessage(),
                        "Kesalahan",
                        JOptionPane.ERROR_MESSAGE
                );
                e.printStackTrace();
            }
        });
    }
}