/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.dao.jdbc;

import id.ac.uniska.pbo2.p14.siperpus.config.Database;
import id.ac.uniska.pbo2.p14.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.p14.siperpus.dao.PeminjamanDao;
import id.ac.uniska.pbo2.p14.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.p14.siperpus.model.Peminjaman;
import id.ac.uniska.pbo2.p14.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.p14.siperpus.model.StatusPeminjaman;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Ricky Abdillah
 */
public class PeminjamanDaoJdbc implements PeminjamanDao {

    @Override
    public void tambah(Peminjaman peminjaman) {
        if (peminjaman == null
                || peminjaman.tanggalPinjam() == null
                || peminjaman.jatuhTempo() == null) {
            throw new IllegalArgumentException("Data peminjaman tidak lengkap.");
        }

        if (peminjaman.jatuhTempo().isBefore(peminjaman.tanggalPinjam())) {
            throw new IllegalArgumentException(
                    "Tanggal jatuh tempo tidak boleh sebelum tanggal pinjam."
            );
        }

        try (Connection conn = Database.buka()) {
            conn.setAutoCommit(false);

            try {
                String updateStok =
                        "UPDATE buku SET stok = stok - 1 "
                        + "WHERE id = ? AND stok > 0";

                try (PreparedStatement ps = conn.prepareStatement(updateStok)) {
                    ps.setInt(1, peminjaman.bukuId());

                    if (ps.executeUpdate() == 0) {
                        throw new DataAksesException(
                                "Buku tidak ditemukan atau stok habis."
                        );
                    }
                }

                String sql =
                        "INSERT INTO peminjaman "
                        + "(anggota_id, buku_id, tanggal_pinjam, "
                        + "jatuh_tempo, tanggal_kembali, denda) "
                        + "VALUES (?, ?, ?, ?, ?, ?)";

                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, peminjaman.anggotaId());
                    ps.setInt(2, peminjaman.bukuId());
                    ps.setDate(3, Date.valueOf(peminjaman.tanggalPinjam()));
                    ps.setDate(4, Date.valueOf(peminjaman.jatuhTempo()));

                    if (peminjaman.tanggalKembali() == null) {
                        ps.setNull(5, java.sql.Types.DATE);
                    } else {
                        ps.setDate(5, Date.valueOf(peminjaman.tanggalKembali()));
                    }

                    ps.setLong(6, peminjaman.denda());
                    ps.executeUpdate();
                }

                conn.commit();

            } catch (SQLException | RuntimeException e) {
                rollback(conn);
                throw e;
            }

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal menyimpan peminjaman: " + e.getMessage(), e
            );
        }
    }

    @Override
    public void kembalikan(int id, LocalDate tanggalKembali, long denda) {
        if (tanggalKembali == null) {
            throw new IllegalArgumentException(
                    "Tanggal kembali wajib diisi."
            );
        }

        if (denda < 0) {
            throw new IllegalArgumentException(
                    "Denda tidak boleh negatif."
            );
        }

        try (Connection conn = Database.buka()) {
            conn.setAutoCommit(false);

            try {
                int bukuId;

                String cariSql =
                        "SELECT buku_id FROM peminjaman "
                        + "WHERE id = ? AND tanggal_kembali IS NULL "
                        + "FOR UPDATE";

                try (PreparedStatement ps = conn.prepareStatement(cariSql)) {
                    ps.setInt(1, id);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new DataAksesException(
                                    "Transaksi tidak ditemukan atau sudah dikembalikan."
                            );
                        }

                        bukuId = rs.getInt("buku_id");
                    }
                }

                String updateSql =
                        "UPDATE peminjaman "
                        + "SET tanggal_kembali = ?, denda = ? "
                        + "WHERE id = ? AND tanggal_kembali IS NULL";

                try (PreparedStatement ps = conn.prepareStatement(updateSql)) {
                    ps.setDate(1, Date.valueOf(tanggalKembali));
                    ps.setLong(2, denda);
                    ps.setInt(3, id);
                    ps.executeUpdate();
                }

                String stokSql =
                        "UPDATE buku SET stok = stok + 1 WHERE id = ?";

                try (PreparedStatement ps = conn.prepareStatement(stokSql)) {
                    ps.setInt(1, bukuId);

                    if (ps.executeUpdate() == 0) {
                        throw new DataAksesException(
                                "Buku untuk transaksi ini tidak ditemukan."
                        );
                    }
                }

                conn.commit();

            } catch (SQLException | RuntimeException e) {
                rollback(conn);
                throw e;
            }

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal memproses pengembalian: " + e.getMessage(), e
            );
        }
    }

    @Override
    public List<BarisLaporan> semuaLaporan(
            StatusPeminjaman status,
            LocalDate tanggalAcuan) {

        List<BarisLaporan> hasil = new ArrayList<>();

        if (status == null) {
            status = StatusPeminjaman.SEMUA;
        }

        if (tanggalAcuan == null) {
            tanggalAcuan = LocalDate.now();
        }

        StringBuilder sql = new StringBuilder(
                "SELECT p.id, a.npm, a.nama, b.kode, b.judul, "
                + "p.tanggal_pinjam, p.jatuh_tempo, "
                + "p.tanggal_kembali, p.denda "
                + "FROM peminjaman p "
                + "JOIN anggota a ON p.anggota_id = a.id "
                + "JOIN buku b ON p.buku_id = b.id "
        );

        switch (status) {
            case BELUM_KEMBALI ->
                    sql.append(
                            "WHERE p.tanggal_kembali IS NULL "
                            + "AND p.jatuh_tempo >= ? "
                    );

            case TERLAMBAT ->
                    sql.append(
                            "WHERE p.tanggal_kembali IS NULL "
                            + "AND p.jatuh_tempo < ? "
                    );

            case SUDAH_KEMBALI ->
                    sql.append("WHERE p.tanggal_kembali IS NOT NULL ");

            case SEMUA -> {
                // Tidak memakai filter status.
            }
        }

        sql.append("ORDER BY p.tanggal_pinjam DESC, p.id DESC");

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            if (status == StatusPeminjaman.BELUM_KEMBALI
                    || status == StatusPeminjaman.TERLAMBAT) {
                ps.setDate(1, Date.valueOf(tanggalAcuan));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Date tanggalKembali = rs.getDate("tanggal_kembali");

                    hasil.add(new BarisLaporan(
                            rs.getInt("id"),
                            rs.getString("npm"),
                            rs.getString("nama"),
                            rs.getString("kode"),
                            rs.getString("judul"),
                            rs.getDate("tanggal_pinjam").toLocalDate(),
                            rs.getDate("jatuh_tempo").toLocalDate(),
                            tanggalKembali == null
                                    ? null : tanggalKembali.toLocalDate(),
                            rs.getLong("denda")
                    ));
                }
            }

            return hasil;

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal mengambil laporan peminjaman: " + e.getMessage(), e
            );
        }
    }

    @Override
    public List<RekapBuku> rekapBuku() {
        List<RekapBuku> hasil = new ArrayList<>();

        String sql =
                "SELECT b.kode, b.judul, "
                + "COUNT(p.id) AS jumlah_pinjam, "
                + "COALESCE(SUM(p.denda), 0) AS total_denda "
                + "FROM buku b "
                + "LEFT JOIN peminjaman p ON b.id = p.buku_id "
                + "GROUP BY b.id, b.kode, b.judul "
                + "ORDER BY jumlah_pinjam DESC, b.judul ASC";

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                hasil.add(new RekapBuku(
                        rs.getString("kode"),
                        rs.getString("judul"),
                        rs.getInt("jumlah_pinjam"),
                        rs.getLong("total_denda")
                ));
            }

            return hasil;

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal mengambil rekap buku: " + e.getMessage(), e
            );
        }
    }

    private void rollback(Connection conn) {
        try {
            conn.rollback();
        } catch (SQLException e) {
            System.err.println(
                    "Rollback gagal: " + e.getMessage()
            );
        }
    }
}
