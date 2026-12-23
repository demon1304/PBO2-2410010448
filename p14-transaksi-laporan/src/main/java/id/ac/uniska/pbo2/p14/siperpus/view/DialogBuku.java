/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.view;

import id.ac.uniska.pbo2.p14.siperpus.model.Buku;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;


/**
 *
 * @author Ricky Abdillah
 */
public class DialogBuku extends JDialog {

    private final JTextField kodeField = new JTextField(20);
    private final JTextField judulField = new JTextField(20);
    private final JTextField penulisField = new JTextField(20);
    private final JTextField tahunField = new JTextField(20);
    private final JTextField stokField = new JTextField(20);

    private final int idAwal;
    private Buku hasil;

    public DialogBuku(java.awt.Window parent, String judul, Buku awal) {
        super(parent, judul, ModalityType.APPLICATION_MODAL);

        idAwal = awal == null ? 0 : awal.id();

        JPanel form = new JPanel(new GridLayout(5, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        form.add(new JLabel("Kode Buku:"));
        form.add(kodeField);

        form.add(new JLabel("Judul:"));
        form.add(judulField);

        form.add(new JLabel("Penulis:"));
        form.add(penulisField);

        form.add(new JLabel("Tahun Terbit:"));
        form.add(tahunField);

        form.add(new JLabel("Stok:"));
        form.add(stokField);

        if (awal != null) {
            kodeField.setText(awal.kode());
            judulField.setText(awal.judul());
            penulisField.setText(awal.penulis());
            tahunField.setText(String.valueOf(awal.tahun()));
            stokField.setText(String.valueOf(awal.stok()));
        }

        JButton simpan = new JButton("Simpan");
        JButton batal = new JButton("Batal");

        simpan.addActionListener(e -> simpanData());
        batal.addActionListener(e -> dispose());

        JPanel tombol = new JPanel();
        tombol.add(simpan);
        tombol.add(batal);

        setLayout(new BorderLayout());
        add(form, BorderLayout.CENTER);
        add(tombol, BorderLayout.SOUTH);

        pack();
        setResizable(false);
        setLocationRelativeTo(parent);
    }

    private void simpanData() {
        String kode = kodeField.getText().trim();
        String judul = judulField.getText().trim();
        String penulis = penulisField.getText().trim();

        if (kode.isEmpty() || judul.isEmpty()
                || penulis.isEmpty() || tahunField.getText().trim().isEmpty()
                || stokField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Semua kolom wajib diisi.");
            return;
        }

        try {
            int tahun = Integer.parseInt(tahunField.getText().trim());
            int stok = Integer.parseInt(stokField.getText().trim());

            if (tahun < 1 || tahun > 32767 || stok < 0) {
                JOptionPane.showMessageDialog(this,
                        "Tahun harus 1-32767 dan stok tidak boleh negatif.");
                return;
            }

            hasil = new Buku(idAwal, kode, judul, penulis, tahun, stok);
            dispose();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Tahun dan stok harus berupa angka.");
        }
    }

    public Buku tampilkan() {
        setVisible(true);
        return hasil;
    }
}