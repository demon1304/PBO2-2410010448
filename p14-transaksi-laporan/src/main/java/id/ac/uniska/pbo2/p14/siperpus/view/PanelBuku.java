/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.view;

import id.ac.uniska.pbo2.p14.siperpus.model.Buku;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.TableRowSorter;

/**
 *
 * @author Ricky Abdillah
 */
public class PanelBuku extends JPanel {

    private final BukuTableModel model = new BukuTableModel();

    private final JTable tabel = new JTable(model);
    private final JTextField cariField = new JTextField(20);

    private final JButton tambahButton = new JButton("Tambah");
    private final JButton ubahButton = new JButton("Ubah");
    private final JButton hapusButton = new JButton("Hapus");
    private final JButton cariButton = new JButton("Cari");

    private final JLabel statusLabel = new JLabel("Siap.");

    public PanelBuku() {
        setLayout(new BorderLayout(10, 10));

        JLabel judul = new JLabel("Data Buku Perpustakaan");
        judul.setFont(judul.getFont().deriveFont(18f));

        JPanel panelAtas = new JPanel(new BorderLayout());
        panelAtas.add(judul, BorderLayout.NORTH);

        JPanel panelCari = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelCari.add(new JLabel("Cari Buku:"));
        panelCari.add(cariField);
        panelCari.add(cariButton);

        panelAtas.add(panelCari, BorderLayout.SOUTH);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelTombol.add(tambahButton);
        panelTombol.add(ubahButton);
        panelTombol.add(hapusButton);

        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setAutoCreateRowSorter(true);
        tabel.setFillsViewportHeight(true);

        JPanel panelTengah = new JPanel(new BorderLayout(5, 5));
        panelTengah.add(panelTombol, BorderLayout.NORTH);
        panelTengah.add(new JScrollPane(tabel), BorderLayout.CENTER);

        JPanel panelBawah = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBawah.add(statusLabel);

        add(panelAtas, BorderLayout.NORTH);
        add(panelTengah, BorderLayout.CENTER);
        add(panelBawah, BorderLayout.SOUTH);

        ubahButton.setEnabled(false);
        hapusButton.setEnabled(false);

        tabel.getSelectionModel().addListSelectionListener(e -> {
            boolean terpilih = tabel.getSelectedRow() >= 0;
            ubahButton.setEnabled(terpilih);
            hapusButton.setEnabled(terpilih);
        });
    }

    public JButton getTambahButton() {
        return tambahButton;
    }

    public JButton getUbahButton() {
        return ubahButton;
    }

    public JButton getHapusButton() {
        return hapusButton;
    }

    public JButton getCariButton() {
        return cariButton;
    }

    public JTextField getCariField() {
        return cariField;
    }

    public String getKataKunci() {
        return cariField.getText().trim();
    }

    public void tampilkanData(List<Buku> data) {
        model.setData(data);
        statusLabel.setText("Jumlah buku: " + data.size());
        ubahButton.setEnabled(false);
        hapusButton.setEnabled(false);
    }

    public Buku getBukuTerpilih() {
        int baris = tabel.getSelectedRow();

        if (baris < 0) {
            return null;
        }

        int indeksModel = tabel.convertRowIndexToModel(baris);
        return model.get(indeksModel);
    }

    public Buku tampilkanDialog(String judul, Buku awal) {
        DialogBuku dialog = new DialogBuku(
                SwingUtilities.getWindowAncestor(this),
                judul,
                awal
        );

        return dialog.tampilkan();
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
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        return pilihan == JOptionPane.YES_OPTION;
    }
}