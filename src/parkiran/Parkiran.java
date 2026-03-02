/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package parkiran;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author lenovo
 */
public class Parkiran {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Koneksi a=new Koneksi();
        Connection konek = a.getCon();
        if (konek != null) {
    // Jalankan query kamu di sini
    System.out.println("Siap digunakan");
} else {
    System.err.println("Variabel konek masih null!");
}
        
        new login().show();
    }
    
}
