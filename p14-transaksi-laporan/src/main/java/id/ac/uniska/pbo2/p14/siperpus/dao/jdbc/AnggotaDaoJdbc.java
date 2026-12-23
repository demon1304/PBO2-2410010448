/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.dao.jdbc;

import id.ac.uniska.pbo2.p14.siperpus.config.Database;
import id.ac.uniska.pbo2.p14.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.p14.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.p14.siperpus.model.Anggota;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Ricky Abdillah
 */
public class AnggotaDaoJdbc implements AnggotaDao {

    @Override
    public List<Anggota> semua() {
        String sql = "SELECT * FROM anggota ORDER BY id";

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Anggota> hasil = new ArrayList<>();

            while (rs.next()) {
                hasil.add(mapAnggota(rs));
            }

            return hasil;

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mengambil data anggota.", e);
        }
    }

    @Override
    public List<Anggota> cari(String kataKunci) {
        String sql = """
                SELECT * FROM anggota
                WHERE npm LIKE ? OR nama LIKE ? OR prodi LIKE ?
                ORDER BY id
                """;

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String kunci = "%" + kataKunci + "%";

            ps.setString(1, kunci);
            ps.setString(2, kunci);
            ps.setString(3, kunci);

            List<Anggota> hasil = new ArrayList<>();

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(mapAnggota(rs));
                }
            }

            return hasil;

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari anggota.", e);
        }
    }

    @Override
    public Anggota cariNpm(String npm) {
        String sql = "SELECT * FROM anggota WHERE npm = ?";

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, npm);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapAnggota(rs);
                }
                return null;
            }

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari NPM anggota.", e);
        }
    }

    @Override
    public void tambah(Anggota anggota) {
        String sql = """
                INSERT INTO anggota (npm, nama, prodi, email)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, anggota.npm());
            ps.setString(2, anggota.nama());
            ps.setString(3, anggota.prodi());
            ps.setString(4, anggota.email());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException("Gagal menambahkan anggota.", e);
        }
    }

    @Override
    public void ubah(Anggota anggota) {
        String sql = """
                UPDATE anggota
                SET npm = ?, nama = ?, prodi = ?, email = ?
                WHERE id = ?
                """;

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, anggota.npm());
            ps.setString(2, anggota.nama());
            ps.setString(3, anggota.prodi());
            ps.setString(4, anggota.email());
            ps.setInt(5, anggota.id());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException("Gagal mengubah anggota.", e);
        }
    }

    @Override
    public void hapus(int id) {
        String sql = "DELETE FROM anggota WHERE id = ?";

        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException("Gagal menghapus anggota.", e);
        }
    }

    private Anggota mapAnggota(ResultSet rs) throws SQLException {
        return new Anggota(
                rs.getInt("id"),
                rs.getString("npm"),
                rs.getString("nama"),
                rs.getString("prodi"),
                rs.getString("email")
        );
    }
}
