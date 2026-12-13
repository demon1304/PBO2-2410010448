/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p10.mvc.siperpus.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 *
 * @author Ricky Abdillah
 */
public class Database {
    
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = Files.newInputStream(
                Path.of("config.properties"))) {
            PROPERTIES.load(input);
        } catch (IOException e) {
            throw new ExceptionInInitializerError(
                    "Gagal membaca config.properties: " + e.getMessage());
        }
    }

    public static Connection getConnection() throws SQLException {
        String url = PROPERTIES.getProperty("db.url");
        String user = PROPERTIES.getProperty("db.user");
        String password = PROPERTIES.getProperty("db.password");

        return DriverManager.getConnection(url, user, password);
    }
    
}
