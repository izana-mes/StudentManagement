/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class GradeDAO {

    // ========================
    // 1. TÌM SINH VIÊN THEO MÃ
    // (JOIN students + grades)
    // ========================
    public Object[] findByMaSV(String maSV) {
        String sql = """
            SELECT s.ma_sv, s.ho_ten,
                   g.tieng_anh, g.tin_hoc, g.giao_duc_tc
            FROM students s
            LEFT JOIN grades g ON s.ma_sv = g.ma_sv
            WHERE s.ma_sv = ?
        """;

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, maSV);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Object[]{
                    rs.getString("ma_sv"),
                    rs.getString("ho_ten"),
                    rs.getObject("tieng_anh"),
                    rs.getObject("tin_hoc"),
                    rs.getObject("giao_duc_tc")
                };
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ========================
    // 2. KIỂM TRA ĐÃ CÓ ĐIỂM CHƯA
    // ========================
    public boolean exists(String maSV) {
        String sql = "SELECT 1 FROM grades WHERE ma_sv = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, maSV);
            return ps.executeQuery().next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ========================
    // 3. THÊM ĐIỂM
    // ========================
    public void insert(String maSV, double ta, double th, double gdtc) {
        String sql = """
            INSERT INTO grades(ma_sv, tieng_anh, tin_hoc, giao_duc_tc, diem_tb)
            VALUES (?, ?, ?, ?, ?)
        """;

        double diemTB = (ta + th + gdtc) / 3;

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, maSV);
            ps.setDouble(2, ta);
            ps.setDouble(3, th);
            ps.setDouble(4, gdtc);
            ps.setDouble(5, diemTB);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ========================
    // 4. CẬP NHẬT ĐIỂM
    // ========================
    public void update(String maSV, double ta, double th, double gdtc) {
        String sql = """
            UPDATE grades
            SET tieng_anh = ?, tin_hoc = ?, giao_duc_tc = ?, diem_tb = ?
            WHERE ma_sv = ?
        """;

        double diemTB = (ta + th + gdtc) / 3;

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setDouble(1, ta);
            ps.setDouble(2, th);
            ps.setDouble(3, gdtc);
            ps.setDouble(4, diemTB);
            ps.setString(5, maSV);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ========================
    // 5. XOÁ ĐIỂM
    // ========================
    public void delete(String maSV) {
        String sql = "DELETE FROM grades WHERE ma_sv = ?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, maSV);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ========================
    // 6. TOP 3 SINH VIÊN ĐIỂM CAO NHẤT
    // ========================
    public List<Object[]> getTop3() {
        List<Object[]> list = new ArrayList<>();

        String sql = """
            SELECT s.ma_sv, s.ho_ten,
                   g.tieng_anh, g.tin_hoc, g.giao_duc_tc, g.diem_tb
            FROM grades g
            JOIN students s ON g.ma_sv = s.ma_sv
            ORDER BY g.diem_tb DESC
            LIMIT 3
        """;

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Object[]{
                    rs.getString("ma_sv"),
                    rs.getString("ho_ten"),
                    rs.getDouble("tieng_anh"),
                    rs.getDouble("tin_hoc"),
                    rs.getDouble("giao_duc_tc"),
                    rs.getDouble("diem_tb")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
