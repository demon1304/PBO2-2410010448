/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.dao;

/**
 *
 * @author Ricky Abdillah
 */
public class DataAksesException extends RuntimeException {

    public DataAksesException(String pesan) {
        super(pesan);
    }

    public DataAksesException(String pesan, Throwable sebab) {
        super(pesan, sebab);
    }
}