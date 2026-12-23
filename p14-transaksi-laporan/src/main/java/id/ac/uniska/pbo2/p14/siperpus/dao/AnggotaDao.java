/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.dao;

import id.ac.uniska.pbo2.p14.siperpus.model.Anggota;
import java.util.List;

/**
 *
 * @author Ricky Abdillah
 */
public interface AnggotaDao {

    List<Anggota> semua();

    List<Anggota> cari(String kataKunci);

    Anggota cariNpm(String npm);

    void tambah(Anggota anggota);

    void ubah(Anggota anggota);

    void hapus(int id);
}