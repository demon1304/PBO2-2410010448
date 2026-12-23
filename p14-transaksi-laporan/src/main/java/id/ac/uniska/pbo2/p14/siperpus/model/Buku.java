/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.model;

/**
 *
 * @author Ricky Abdillah
 */
public record Buku(
        int id,
        String kode,
        String judul,
        String penulis,
        int tahun,
        int stok
) {
}