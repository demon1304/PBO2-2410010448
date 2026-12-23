/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.controller;

import id.ac.uniska.pbo2.p14.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.p14.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.p14.siperpus.dao.PeminjamanDao;
import id.ac.uniska.pbo2.p14.siperpus.dao.DataAksesException;

import id.ac.uniska.pbo2.p14.siperpus.model.Anggota;
import id.ac.uniska.pbo2.p14.siperpus.model.Buku;
import id.ac.uniska.pbo2.p14.siperpus.model.Peminjaman;
import id.ac.uniska.pbo2.p14.siperpus.model.BarisLaporan;

import id.ac.uniska.pbo2.p14.siperpus.view.PanelPeminjaman;

import java.time.LocalDate;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Ricky Abdillah
 */
public class PeminjamanController {

    private final PeminjamanDao peminjamanDao;
    private final AnggotaDao anggotaDao;
    private final BukuDao bukuDao;
    private final PanelPeminjaman view;

    public PeminjamanController(
            PeminjamanDao peminjamanDao,
            AnggotaDao anggotaDao,
            BukuDao bukuDao,
            PanelPeminjaman view) {

        this.peminjamanDao = peminjamanDao;
        this.anggotaDao = anggotaDao;
        this.bukuDao = bukuDao;
        this.view = view;

        view.getTambahButton().addActionListener(e -> tambah());
        view.getKembaliButton().addActionListener(e -> kembalikan());
        view.getSegarkanButton().addActionListener(e -> segarkan());
    }

    public void segarkan() {
        try {
            view.tampilkanData(
                    peminjamanDao.semuaLaporan(
                            view.getStatusFilter(),
                            LocalDate.now()
                    )
            );
        } catch (DataAksesException e) {
            view.tampilkanKesalahan(
                    "Gagal mengambil transaksi:\n" + e.getMessage()
            );
        }
    }

    private void tambah() {
        try {
            List<Anggota> anggotaList = anggotaDao.semua();
            List<Buku> bukuList = bukuDao.semua();

            if (anggotaList.isEmpty()) {
                view.tampilkanKesalahan(
                        "Belum ada data anggota. Tambahkan anggota terlebih dahulu."
                );
                return;
            }

            if (bukuList.isEmpty()) {
                view.tampilkanKesalahan(
                        "Belum ada data buku. Tambahkan buku terlebih dahulu."
                );
                return;
            }

            // Pilih anggota
            String[] pilihanAnggota = anggotaList.stream()
                    .map(a -> a.npm() + " - " + a.nama())
                    .toArray(String[]::new);

            int indeksAnggota = JOptionPane.showOptionDialog(
                    view,
                    "Pilih anggota yang meminjam:",
                    "Pilih Anggota",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    pilihanAnggota,
                    pilihanAnggota[0]
            );

            if (indeksAnggota < 0) {
                return;
            }

            Anggota anggota = anggotaList.get(indeksAnggota);

            // Pilih buku yang stoknya tersedia
            List<Buku> bukuTersedia = bukuList.stream()
                    .filter(b -> b.stok() > 0)
                    .toList();

            if (bukuTersedia.isEmpty()) {
                view.tampilkanKesalahan(
                        "Tidak ada buku dengan stok tersedia."
                );
                return;
            }

            String[] pilihanBuku = bukuTersedia.stream()
                    .map(b -> b.kode() + " - " + b.judul()
                            + " (Stok: " + b.stok() + ")")
                    .toArray(String[]::new);

            int indeksBuku = JOptionPane.showOptionDialog(
                    view,
                    "Pilih buku yang dipinjam:",
                    "Pilih Buku",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    pilihanBuku,
                    pilihanBuku[0]
            );

            if (indeksBuku < 0) {
                return;
            }

            Buku buku = bukuTersedia.get(indeksBuku);

            // Masukkan tanggal jatuh tempo
            String tanggalInput = JOptionPane.showInputDialog(
                    view,
                    "Masukkan tanggal jatuh tempo (YYYY-MM-DD):",
                    LocalDate.now().plusDays(7).toString()
            );

            if (tanggalInput == null) {
                return;
            }

            LocalDate tanggalPinjam = LocalDate.now();
            LocalDate jatuhTempo = LocalDate.parse(
                    tanggalInput.trim()
            );

            if (jatuhTempo.isBefore(tanggalPinjam)) {
                view.tampilkanKesalahan(
                        "Tanggal jatuh tempo tidak boleh sebelum tanggal pinjam."
                );
                return;
            }

            Peminjaman peminjaman = new Peminjaman(
                    0,
                    anggota.id(),
                    buku.id(),
                    tanggalPinjam,
                    jatuhTempo,
                    null,
                    0
            );

            if (!view.konfirmasi(
                    "Konfirmasi peminjaman:\n"
                    + "Anggota: " + anggota.nama() + "\n"
                    + "Buku: " + buku.judul() + "\n"
                    + "Tanggal pinjam: " + tanggalPinjam + "\n"
                    + "Jatuh tempo: " + jatuhTempo
            )) {
                return;
            }

            peminjamanDao.tambah(peminjaman);

            view.tampilkanInfo(
                    "Transaksi peminjaman berhasil disimpan."
            );

            segarkan();

        } catch (java.time.format.DateTimeParseException e) {
            view.tampilkanKesalahan(
                    "Format tanggal salah. Gunakan YYYY-MM-DD."
            );
        } catch (DataAksesException e) {
            view.tampilkanKesalahan(
                    "Gagal menyimpan peminjaman:\n" + e.getMessage()
            );
        } catch (Exception e) {
            view.tampilkanKesalahan(
                    "Terjadi kesalahan:\n" + e.getMessage()
            );
        }
    }

    private void kembalikan() {
        BarisLaporan transaksi = view.getTransaksiTerpilih();

        if (transaksi == null) {
            view.tampilkanInfo(
                    "Pilih transaksi yang ingin dikembalikan."
            );
            return;
        }

        if (transaksi.tanggalKembali() != null) {
            view.tampilkanKesalahan(
                    "Buku pada transaksi ini sudah dikembalikan."
            );
            return;
        }

        String tanggalInput = JOptionPane.showInputDialog(
                view,
                "Tanggal pengembalian (YYYY-MM-DD):",
                LocalDate.now().toString()
        );

        if (tanggalInput == null) {
            return;
        }

        try {
            LocalDate tanggalKembali = LocalDate.parse(
                    tanggalInput.trim()
            );

            if (tanggalKembali.isBefore(transaksi.tanggalPinjam())) {
                view.tampilkanKesalahan(
                        "Tanggal kembali tidak boleh sebelum tanggal pinjam."
                );
                return;
            }

            String dendaInput = JOptionPane.showInputDialog(
                    view,
                    "Masukkan nominal denda (Rupiah):",
                    "0"
            );

            if (dendaInput == null) {
                return;
            }

            long denda = Long.parseLong(dendaInput.trim());

            if (denda < 0) {
                view.tampilkanKesalahan(
                        "Denda tidak boleh negatif."
                );
                return;
            }

            if (!view.konfirmasi(
                    "Proses pengembalian buku?\n"
                    + "ID transaksi: " + transaksi.idPeminjaman() + "\n"
                    + "Tanggal kembali: " + tanggalKembali + "\n"
                    + "Denda: Rp " + denda
            )) {
                return;
            }

            peminjamanDao.kembalikan(
                    transaksi.idPeminjaman(),
                    tanggalKembali,
                    denda
            );

            view.tampilkanInfo(
                    "Pengembalian buku berhasil diproses."
            );

            segarkan();

        } catch (java.time.format.DateTimeParseException e) {
            view.tampilkanKesalahan(
                    "Format tanggal salah. Gunakan YYYY-MM-DD."
            );
        } catch (NumberFormatException e) {
            view.tampilkanKesalahan(
                    "Nominal denda harus berupa angka."
            );
        } catch (DataAksesException e) {
            view.tampilkanKesalahan(
                    "Gagal memproses pengembalian:\n" + e.getMessage()
            );
        }
    }
}