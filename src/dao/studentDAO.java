/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.student;
import conf.dbConn;
import java.sql.*;
import java.util.*;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;
/**
 *
 * @author 2211510280 - Firdhan Happyanda
 */
public class studentDAO {
    public boolean insert(student s) {
        String sql = "INSERT INTO students (xnama, xjrs, xaddr, xtelp) VALUES (?, ?, ?, ?)";
        try (Connection conn = dbConn.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getJrs());
            ps.setString(3, s.getAddr());
            ps.setString(4, s.getTelp());
            int result = ps.executeUpdate();

         if (result > 0) {
            System.out.println("Data berhasil dimasukkan ke DB.");
        } else {
            System.out.println("Query dijalankan, tapi tidak ada data yang dimasukkan.");
        }

    } catch (Exception e) {
        System.out.println("Gagal menambahkan data: " + e.getMessage());
        e.printStackTrace();
    }
        return true;
 }
    public List<student> getAll() {
        List<student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection conn = dbConn.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                student s = new student(rs.getInt("id"), rs.getString("xnama"),
                        rs.getString("xjrs"), rs.getString("xaddr"), rs.getString("xtelp"));
                list.add(s);
            }
        } catch (Exception e) {
        System.out.println("Gagal menampilkan data: " + e.getMessage());
        e.printStackTrace();
    }
        return list;
    }
    public boolean update(student s) {
        String sql = "UPDATE students SET xnama=?, xjrs=?, xaddr=?, xtelp=? WHERE id=?";
        try (Connection conn = dbConn.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getJrs());
            ps.setString(3, s.getAddr());
            ps.setString(4, s.getTelp());
            ps.setInt(5, s.getId());
            ps.executeUpdate();
        } catch (Exception e) {
        System.out.println("Gagal update data: " + e.getMessage());
        e.printStackTrace();
    }
        return true;
    }
    public boolean delete(int id) {
        String sql = "DELETE FROM students WHERE id=?";
        try (Connection conn = dbConn.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
        System.out.println("Gagal hapus data: " + e.getMessage());
        e.printStackTrace();
    }
        return true;
    }
    public void printReport(int minId, int maxId) {
        try (Connection conn = dbConn.getConnection()) {

            String path = "reports/student_report.jrxml";
            JasperReport jr = JasperCompileManager.compileReport(path);

            Map<String, Object> params = new HashMap<>();
            params.put("minId", minId);
            params.put("maxId", maxId);

            JasperPrint jp = JasperFillManager.fillReport(jr, params, conn);

            
            JasperExportManager.exportReportToPdfFile(jp, "reports/student_report.pdf");

            
            JasperViewer.viewReport(jp, false);

            System.out.println("Laporan berhasil dicetak ke PDF !");

        } catch (Exception e) {
            System.err.println("Gagal mencetak laporan: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
