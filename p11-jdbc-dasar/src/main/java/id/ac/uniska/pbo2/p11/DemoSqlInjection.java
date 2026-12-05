package id.ac.uniska.pbo2.p11;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DemoSqlInjection {

    public static void main(String[] args) throws SQLException {

        String input = "' OR '1'='1";

        System.out.println("Input pencarian: " + input);

        String sql = "SELECT id, judul FROM buku WHERE judul = ?";

        try (Connection conn = KoneksiDatabase.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, input);

            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\nHasil pencarian:");

                boolean ditemukan = false;

                while (rs.next()) {
                    ditemukan = true;
                    System.out.println(rs.getInt("id")
                            + " - " + rs.getString("judul"));
                }

                if (!ditemukan) {
                    System.out.println("Tidak ada buku ditemukan.");
                }
            }
        }
    }
}