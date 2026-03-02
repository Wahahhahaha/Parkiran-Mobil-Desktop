package parkiran;
import java.sql.*;
import javax.swing.JOptionPane;

public class Koneksi {
private final String url = "jdbc:mysql://localhost/parkir";
    private final String username = "root";
    private final String password = "";
    private Connection con;

    public Connection getCon() {
        try {
            if (con == null || con.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection(url, username, password);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal Koneksi: " + e.getMessage());
        }
        return con;
    }
}
