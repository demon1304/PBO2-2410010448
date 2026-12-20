/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p10.mvc.siperpus.model;

/**
 *
 * @author Ricky Abdillah
 */
public record Anggota(int id, String npm, String nama, String prodi, String email) {

    public Anggota denganId(int idBaru) {
        return new Anggota(idBaru, npm, nama, prodi, email);
    }
}
