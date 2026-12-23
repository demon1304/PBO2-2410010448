/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.dao.jdbc;

import id.ac.uniska.pbo2.p14.siperpus.config.Database;
import id.ac.uniska.pbo2.p14.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.p14.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.p14.siperpus.model.Buku;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Ricky Abdillah
 */
public class BukuDaoJdbc implements BukuDao {

    private Buku mapBuku(ResultSet rs) throws SQLException {
        return new Buku(
                rs.getInt("id"),
                rs.getString("kode"),
                rs.getString("judul"),
                rs.getString("penulis"),
                rs.getInt("tahun"),
                rs.getInt("stok")
        );
    }

    @Override
    public List<Buku> semua() {
        String sql = "SELECT * FROM buku ORDER BY id";
        List<Buku> hasil = new ArrayList<>();

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                hasil.add(mapBuku(rs));
            }

            return hasil;

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mengambil data buku.", e);
        }
    }

    @Override
    public List<Buku> cari(String kataKunci) {
        String sql = """
                SELECT * FROM buku
                WHERE kode LIKE ? OR judul LIKE ? OR penulis LIKE ?
                ORDER BY id
                """;

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String kunci = "%" + kataKunci + "%";
            ps.setString(1, kunci);
            ps.setString(2, kunci);
            ps.setString(3, kunci);

            List<Buku> hasil = new ArrayList<>();

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(mapBuku(rs));
                }
            }

            return hasil;

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari buku.", e);
        }
    }

    @Override
    public Buku cariKode(String kode) {
        String sql = "SELECT * FROM buku WHERE kode = ?";

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapBuku(rs) : null;
            }

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari kode buku.", e);
        }
    }

    @Override
    public void tambah(Buku buku) {
        String sql = """
                INSERT INTO buku (kode, judul, penulis, tahun, stok)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, buku.kode());
            ps.setString(2, buku.judul());
            ps.setString(3, buku.penulis());
            ps.setInt(4, buku.tahun());
            ps.setInt(5, buku.stok());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException("Gagal menambahkan buku.", e);
        }
    }

    @Override
    public void ubah(Buku buku) {
        String sql = """
                UPDATE buku
                SET kode = ?, judul = ?, penulis = ?, tahun = ?, stok = ?
                WHERE id = ?
                """;

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, buku.kode());
            ps.setString(2, buku.judul());
            ps.setString(3, buku.penulis());
            ps.setInt(4, buku.tahun());
            ps.setInt(5, buku.stok());
            ps.setInt(6, buku.id());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mengubah buku.", e);
        }
    }

    @Override
    public void hapus(int id) {
        String sql = "DELETE FROM buku WHERE id = ?";

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException("Gagal menghapus buku.", e);
        }
    }
}
