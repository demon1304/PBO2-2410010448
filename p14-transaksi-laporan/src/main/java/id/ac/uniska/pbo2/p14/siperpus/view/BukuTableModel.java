/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.view;

import id.ac.uniska.pbo2.p14.siperpus.model.Buku;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Ricky Abdillah
 */
public class BukuTableModel extends AbstractTableModel {

    private final String[] kolom = {
        "ID", "Kode", "Judul", "Penulis", "Tahun", "Stok"
    };

    private List<Buku> data = new ArrayList<>();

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
    public Object getValueAt(int rowIndex, int columnIndex) {
        Buku buku = data.get(rowIndex);

        return switch (columnIndex) {
            case 0 -> buku.id();
            case 1 -> buku.kode();
            case 2 -> buku.judul();
            case 3 -> buku.penulis();
            case 4 -> buku.tahun();
            case 5 -> buku.stok();
            default -> null;
        };
    }

    public void setData(List<Buku> data) {
        this.data = new ArrayList<>(data);
        fireTableDataChanged();
    }

    public Buku get(int index) {
        return data.get(index);
    }
}
