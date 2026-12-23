/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.util;



/**
 *
 * @author Ricky Abdillah
 */
public final class Validator {

    private Validator() {}

    public static String npm(String npm) {
        if (npm == null || npm.trim().isEmpty()) {
            return "NPM wajib diisi.";
        }

        if (!npm.trim().matches("\\d{10}")) {
            return "NPM harus terdiri dari 10 digit angka.";
        }

        return null;
    }

    public static String wajibDiisi(String teks, String namaField) {
        if (teks == null || teks.trim().isEmpty()) {
            return namaField + " wajib diisi.";
        }

        return null;
    }

    public static String email(String email) {
        if (email == null || email.trim().isEmpty()) {
            return null;
        }

        String pola = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        if (!email.trim().matches(pola)) {
            return "Format email tidak valid.";
        }

        return null;
    }
}