/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.view;

import id.ac.uniska.pbo2.p14.siperpus.model.BarisLaporan;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Ricky Abdillah
 */
public class PeminjamanTableModel extends AbstractTableModel {

    private final String[] kolom = {
        "ID",
        "NPM",
        "Nama Anggota",
        "Kode Buku",
        "Judul Buku",
        "Tanggal Pinjam",
        "Jatuh Tempo",
        "Tanggal Kembali",
        "Denda",
        "Status"
    };

    private List<BarisLaporan> data = new ArrayList<>();

    public void setData(List<BarisLaporan> data) {
        this.data = new ArrayList<>(data);
        fireTableDataChanged();
    }

    public BarisLaporan get(int baris) {
        return data.get(baris);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }

    @Override
    public String getColumnName(int column) {
        return kolom[column];
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        BarisLaporan p = data.get(baris);

        return switch (kolom) {
            case 0 -> p.idPeminjaman();
            case 1 -> p.npm();
            case 2 -> p.namaAnggota();
            case 3 -> p.kodeBuku();
            case 4 -> p.judulBuku();
            case 5 -> p.tanggalPinjam().toString();
            case 6 -> p.jatuhTempo().toString();
            case 7 -> p.tanggalKembali() == null
                    ? "-" : p.tanggalKembali().toString();
            case 8 -> p.denda();
            case 9 -> p.status(LocalDate.now());
            default -> null;
        };
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return switch (columnIndex) {
            case 0 -> Integer.class;
            case 8 -> Long.class;
            default -> String.class;
        };
    }
}
