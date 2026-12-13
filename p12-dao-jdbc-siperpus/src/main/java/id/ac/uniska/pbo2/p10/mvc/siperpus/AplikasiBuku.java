/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p10.mvc.siperpus;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.p10.mvc.siperpus.controller.BukuController;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.jdbc.BukuDaoJdbc;
import id.ac.uniska.pbo2.p10.mvc.siperpus.view.JendelaBuku;
import javax.swing.SwingUtilities;

/**
 *
 * @author RICKY ABDILLAH
 */
public class AplikasiBuku {

    public static void main(String[] args) {
        System.out.println("MAIN BERHASIL DIJALANKAN");
        
        FlatLightLaf.setup();

        SwingUtilities.invokeLater(() -> {
            BukuDao dao = new BukuDaoJdbc();

            JendelaBuku jendela = new JendelaBuku("SiPerpus: Data Buku");

            new BukuController(dao, jendela.getBukuPanel());

            jendela.setVisible(true);
        });
    }
}