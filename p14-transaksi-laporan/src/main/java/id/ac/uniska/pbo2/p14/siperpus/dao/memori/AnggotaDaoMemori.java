/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.dao.memori;

import id.ac.uniska.pbo2.p14.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.p14.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.p14.siperpus.model.Anggota;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 *
 * @author Ricky Abdillah
 */
public class AnggotaDaoMemori implements AnggotaDao {

    private final List<Anggota> data = new ArrayList<>();
    private int idBerikutnya = 1;

    @Override
    public List<Anggota> semua() {
        return new ArrayList<>(data);
    }

    @Override
    public List<Anggota> cari(String kataKunci) {
        String kata = kataKunci.toLowerCase(Locale.ROOT);

        return data.stream()
                .filter(a ->
                        a.npm().toLowerCase(Locale.ROOT).contains(kata)
                        || a.nama().toLowerCase(Locale.ROOT).contains(kata)
                        || a.prodi().toLowerCase(Locale.ROOT).contains(kata)
                        || (a.email() != null
                        && a.email().toLowerCase(Locale.ROOT).contains(kata))
                )
                .toList();
    }

    @Override
    public Anggota cariNpm(String npm) {
        return data.stream()
                .filter(a -> a.npm().equalsIgnoreCase(npm))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void tambah(Anggota anggota) {
        Anggota baru = new Anggota(
                idBerikutnya++,
                anggota.npm(),
                anggota.nama(),
                anggota.prodi(),
                anggota.email()
        );

        data.add(baru);
    }

    @Override
    public void ubah(Anggota anggota) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).id() == anggota.id()) {
                data.set(i, anggota);
                return;
            }
        }

        throw new DataAksesException("Anggota tidak ditemukan.");
    }

    @Override
    public void hapus(int id) {
        boolean dihapus = data.removeIf(a -> a.id() == id);

        if (!dihapus) {
            throw new DataAksesException("Anggota tidak ditemukan.");
        }
    }
}