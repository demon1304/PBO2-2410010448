/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.view;

import id.ac.uniska.pbo2.p14.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.p14.siperpus.model.StatusPeminjaman;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.TableRowSorter;

/**
 *
 * @author Ricky Abdillah
 */
public class PanelPeminjaman extends JPanel {

    private final PeminjamanTableModel model =
            new PeminjamanTableModel();

    private final JTable tabel = new JTable(model);

    private final JComboBox<StatusPeminjaman> statusCombo =
            new JComboBox<>(StatusPeminjaman.values());

    private final JButton tambahButton =
            new JButton("Peminjaman Baru");

    private final JButton kembaliButton =
            new JButton("Proses Pengembalian");

    private final JButton segarkanButton =
            new JButton("Segarkan");

    private final JLabel statusLabel =
            new JLabel("Siap.");

    public PanelPeminjaman() {
        setLayout(new BorderLayout(10, 10));

        JLabel judul = new JLabel("Transaksi Peminjaman");
        judul.setFont(judul.getFont().deriveFont(18f));

        JPanel panelAtas = new JPanel(new BorderLayout());
        panelAtas.add(judul, BorderLayout.NORTH);

        JPanel panelFilter = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
        );

        panelFilter.add(new JLabel("Filter Status:"));
        panelFilter.add(statusCombo);
        panelFilter.add(segarkanButton);

        panelAtas.add(panelFilter, BorderLayout.SOUTH);

        JPanel panelTombol = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
        );

        panelTombol.add(tambahButton);
        panelTombol.add(kembaliButton);

        tabel.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tabel.setAutoCreateRowSorter(true);
        tabel.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(tabel);

        JPanel panelTengah = new JPanel(new BorderLayout(5, 5));
        panelTengah.add(panelTombol, BorderLayout.NORTH);
        panelTengah.add(scrollPane, BorderLayout.CENTER);

        JPanel panelBawah = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
        );

        panelBawah.add(statusLabel);

        add(panelAtas, BorderLayout.NORTH);
        add(panelTengah, BorderLayout.CENTER);
        add(panelBawah, BorderLayout.SOUTH);

        kembaliButton.setEnabled(false);

        tabel.getSelectionModel().addListSelectionListener(e -> {
            boolean terpilih = tabel.getSelectedRow() >= 0;
            kembaliButton.setEnabled(terpilih);
        });
    }

    public JButton getTambahButton() {
        return tambahButton;
    }

    public JButton getKembaliButton() {
        return kembaliButton;
    }

    public JButton getSegarkanButton() {
        return segarkanButton;
    }

    public StatusPeminjaman getStatusFilter() {
        return (StatusPeminjaman) statusCombo.getSelectedItem();
    }

    public void tampilkanData(List<BarisLaporan> data) {
        model.setData(data);
        statusLabel.setText(
                "Jumlah transaksi: " + data.size()
        );
        kembaliButton.setEnabled(false);
    }

    public BarisLaporan getTransaksiTerpilih() {
        int baris = tabel.getSelectedRow();

        if (baris < 0) {
            return null;
        }

        int indeksModel = tabel.convertRowIndexToModel(baris);

        return model.get(indeksModel);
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

    public boolean konfirmasi(String pertanyaan) {
        int pilihan = JOptionPane.showConfirmDialog(
                this,
                pertanyaan,
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        return pilihan == JOptionPane.YES_OPTION;
    }
}
