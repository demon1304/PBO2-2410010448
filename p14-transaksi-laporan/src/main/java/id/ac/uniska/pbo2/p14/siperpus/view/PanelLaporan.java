package id.ac.uniska.pbo2.p14.siperpus.view;

import id.ac.uniska.pbo2.p14.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.p14.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.p14.siperpus.model.StatusPeminjaman;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTabbedPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Ricky Abdillah
 */
public class PanelLaporan extends JPanel {

    private final PeminjamanTableModel laporanModel =
            new PeminjamanTableModel();

    private final RekapBukuTableModel rekapModel =
            new RekapBukuTableModel();

    private final JTable tabelLaporan = new JTable(laporanModel);
    private final JTable tabelRekap = new JTable(rekapModel);

    private final JComboBox<StatusPeminjaman> filterStatus =
            new JComboBox<>(StatusPeminjaman.values());

    private final JButton tombolSegarkan =
            new JButton("Segarkan Laporan");

    private final JButton tombolEksporLaporan =
            new JButton("Ekspor Riwayat CSV");

    private final JButton tombolEksporRekap =
            new JButton("Ekspor Rekap CSV");

    private final JTabbedPane tabLaporan = new JTabbedPane();

    public PanelLaporan() {
        setLayout(new BorderLayout(8, 8));

        JPanel panelAtas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelAtas.add(new JLabel("Status Peminjaman:"));
        panelAtas.add(filterStatus);
        panelAtas.add(tombolSegarkan);
        panelAtas.add(tombolEksporLaporan);
        panelAtas.add(tombolEksporRekap);

        tabelLaporan.setAutoCreateRowSorter(true);
        tabelRekap.setAutoCreateRowSorter(true);

        tabLaporan.addTab(
                "Riwayat Peminjaman",
                new JScrollPane(tabelLaporan)
        );

        tabLaporan.addTab(
                "Rekap Buku",
                new JScrollPane(tabelRekap)
        );

        add(panelAtas, BorderLayout.NORTH);
        add(tabLaporan, BorderLayout.CENTER);
    }

    public JButton getTombolSegarkan() {
        return tombolSegarkan;
    }

    public JButton getTombolEksporLaporan() {
        return tombolEksporLaporan;
    }

    public JButton getTombolEksporRekap() {
        return tombolEksporRekap;
    }

    public StatusPeminjaman getStatusFilter() {
        return (StatusPeminjaman) filterStatus.getSelectedItem();
    }

    public boolean isTabRekapAktif() {
        return tabLaporan.getSelectedIndex() == 1;
    }

    public void tampilkanDataLaporan(List<BarisLaporan> data) {
        laporanModel.setData(data);
    }

    public void tampilkanDataRekap(List<RekapBuku> data) {
        rekapModel.setData(data);
    }

    public void tampilkanInfo(String pesan) {
        JOptionPane.showMessageDialog(
                this,
                pesan,
                "Informasi",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(
                this,
                pesan,
                "Kesalahan",
                JOptionPane.ERROR_MESSAGE
        );
    }
}