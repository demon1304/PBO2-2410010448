/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.controller;

import id.ac.uniska.pbo2.p14.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.p14.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.p14.siperpus.model.Buku;
import id.ac.uniska.pbo2.p14.siperpus.view.PanelBuku;

/**
 *
 * @author Ricky Abdillah
 */
public class BukuController {

    private final BukuDao dao;
    private final PanelBuku view;

    public BukuController(BukuDao dao, PanelBuku view) {
        this.dao = dao;
        this.view = view;

        view.getTambahButton().addActionListener(e -> tambah());
        view.getUbahButton().addActionListener(e -> ubah());
        view.getHapusButton().addActionListener(e -> hapus());
        view.getCariButton().addActionListener(e -> cari());

        view.getCariField().addActionListener(e -> cari());
    }

    public void segarkan() {
        try {
            view.tampilkanData(dao.semua());
        } catch (DataAksesException e) {
            view.tampilkanKesalahan(
                    "Gagal mengambil data buku:\n" + e.getMessage()
            );
        }
    }

    private void cari() {
        try {
            String kataKunci = view.getKataKunci();

            if (kataKunci.isEmpty()) {
                segarkan();
            } else {
                view.tampilkanData(dao.cari(kataKunci));
            }
        } catch (DataAksesException e) {
            view.tampilkanKesalahan(
                    "Gagal mencari buku:\n" + e.getMessage()
            );
        }
    }

    private void tambah() {
        Buku buku = view.tampilkanDialog("Tambah Buku", null);

        if (buku == null) {
            return;
        }

        try {
            if (dao.cariKode(buku.kode()) != null) {
                view.tampilkanKesalahan("Kode buku sudah digunakan.");
                return;
            }

            dao.tambah(buku);
            view.tampilkanInfo("Buku berhasil ditambahkan.");
            segarkan();

        } catch (DataAksesException e) {
            view.tampilkanKesalahan(
                    "Gagal menambahkan buku:\n" + e.getMessage()
            );
        }
    }

    private void ubah() {
        Buku terpilih = view.getBukuTerpilih();

        if (terpilih == null) {
            view.tampilkanInfo("Pilih buku yang ingin diubah.");
            return;
        }

        Buku hasil = view.tampilkanDialog("Ubah Buku", terpilih);

        if (hasil == null) {
            return;
        }

        try {
            Buku kodeLain = dao.cariKode(hasil.kode());

            if (kodeLain != null && kodeLain.id() != terpilih.id()) {
                view.tampilkanKesalahan("Kode buku sudah digunakan.");
                return;
            }

            dao.ubah(hasil);
            view.tampilkanInfo("Data buku berhasil diubah.");
            segarkan();

        } catch (DataAksesException e) {
            view.tampilkanKesalahan(
                    "Gagal mengubah buku:\n" + e.getMessage()
            );
        }
    }

    private void hapus() {
        Buku terpilih = view.getBukuTerpilih();

        if (terpilih == null) {
            view.tampilkanInfo("Pilih buku yang ingin dihapus.");
            return;
        }

        if (!view.konfirmasi(
                "Yakin ingin menghapus buku " + terpilih.judul() + "?"
        )) {
            return;
        }

        try {
            dao.hapus(terpilih.id());
            view.tampilkanInfo("Buku berhasil dihapus.");
            segarkan();

        } catch (DataAksesException e) {
            view.tampilkanKesalahan(
                    "Gagal menghapus buku:\n" + e.getMessage()
            );
        }
    }
}