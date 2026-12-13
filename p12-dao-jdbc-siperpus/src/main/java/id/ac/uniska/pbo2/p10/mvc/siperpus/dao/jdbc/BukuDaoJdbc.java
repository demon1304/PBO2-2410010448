/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p10.mvc.siperpus.dao.jdbc;

import id.ac.uniska.pbo2.p10.mvc.siperpus.config.Database;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.Buku;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Ricky Abdillah
 */
public class BukuDaoJdbc implements BukuDao {

    private Buku bacaBuku(ResultSet rs) throws SQLException {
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

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Buku> daftar = new ArrayList<>();

            while (rs.next()) {
                daftar.add(bacaBuku(rs));
            }

            return daftar;

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mengambil data buku.", e);
        }
    }

    @Override
    public List<Buku> cari(String kataKunci) {
        String sql = """
                SELECT * FROM buku
                WHERE kode LIKE ?
                   OR judul LIKE ?
                   OR penulis LIKE ?
                ORDER BY id
                """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pola = "%" + kataKunci + "%";

            ps.setString(1, pola);
            ps.setString(2, pola);
            ps.setString(3, pola);

            try (ResultSet rs = ps.executeQuery()) {
                List<Buku> daftar = new ArrayList<>();

                while (rs.next()) {
                    daftar.add(bacaBuku(rs));
                }

                return daftar;
            }

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari data buku.", e);
        }
    }

    @Override
    public Buku cariId(int id) {
        String sql = "SELECT * FROM buku WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? bacaBuku(rs) : null;
            }

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari buku berdasarkan ID.", e);
        }
    }

    @Override
    public Buku cariKode(String kode) {
        String sql = "SELECT * FROM buku WHERE kode = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? bacaBuku(rs) : null;
            }

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari buku berdasarkan kode.", e);
        }
    }

    @Override
    public Buku tambah(Buku buku) {
        String sql = """
                INSERT INTO buku (kode, judul, penulis, tahun, stok)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, buku.kode());
            ps.setString(2, buku.judul());
            ps.setString(3, buku.penulis());
            ps.setInt(4, buku.tahun());
            ps.setInt(5, buku.stok());

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return buku.denganId(keys.getInt(1));
                }
            }

            throw new DataAksesException("ID buku baru tidak berhasil diperoleh.");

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

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, buku.kode());
            ps.setString(2, buku.judul());
            ps.setString(3, buku.penulis());
            ps.setInt(4, buku.tahun());
            ps.setInt(5, buku.stok());
            ps.setInt(6, buku.id());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mengubah data buku.", e);
        }
    }

    @Override
    public void hapus(int id) {
        String sql = "DELETE FROM buku WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException("Gagal menghapus data buku.", e);
        }
    }
}
