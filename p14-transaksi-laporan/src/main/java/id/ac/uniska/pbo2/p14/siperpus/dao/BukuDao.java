/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.dao;

import id.ac.uniska.pbo2.p14.siperpus.model.Buku;
import java.util.List;

/**
 *
 * @author Ricky Abdillah
 */
public interface BukuDao {

    List<Buku> semua();

    List<Buku> cari(String kataKunci);

    Buku cariKode(String kode);

    void tambah(Buku buku);

    void ubah(Buku buku);

    void hapus(int id);
}