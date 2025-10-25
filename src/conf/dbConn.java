/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conf;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author 2211510280 - Firdhan Happyanda
 */
public class dbConn {
    private static final String URL = "jdbc:mysql://172.16.66.4:3306/mhsDB";
    private static final String USER = "root";
    private static final String PASS = "t00r";
    
 public static Connection getConnection() {
        Connection conn = null;
        try {
            // Pastikan driver sudah ter-load
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Membuat koneksi
            conn = DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver Perlu Ditambahkan!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Gagal Koneksi ke DB: " + e.getMessage());
            e.printStackTrace();
        }
        return conn;
    }
}
