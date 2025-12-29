/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Student;
import util.DBConnection;

public class StudentDAO {

    // ================= INSERT =================
    public boolean insert(Student s) {
        String sql = """
            INSERT INTO students
            (ma_sv, ho_ten, email, sdt, gioi_tinh, dia_chi, hinh_anh)
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection c = DBConnection.getConnection()) {
            if (c == null) return false;

            try (PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, s.getMaSV());
                ps.setString(2, s.getHoTen());
                ps.setString(3, s.getEmail());
                ps.setString(4, s.getSdt());
                ps.setString(5, s.getGioiTinh());
                ps.setString(6, s.getDiaChi());
                ps.setString(7, s.getHinhAnh());

                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= GET ALL =================
    public List<Student> getAll() {
        List<Student> list = new ArrayList<>();

        String sql = """
            SELECT ma_sv, ho_ten, email, sdt, gioi_tinh, dia_chi, hinh_anh
            FROM students
        """;

        try (Connection c = DBConnection.getConnection()) {
            if (c == null) return list;

            try (PreparedStatement ps = c.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    list.add(mapResultSetToStudent(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ================= FIND BY ID =================
    public Student findByMaSV(String maSV) {
        String sql = """
            SELECT ma_sv, ho_ten, email, sdt, gioi_tinh, dia_chi, hinh_anh
            FROM students
            WHERE ma_sv = ?
        """;

        try (Connection c = DBConnection.getConnection()) {
            if (c == null) return null;

            try (PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, maSV);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return mapResultSetToStudent(rs);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= UPDATE =================
    public boolean update(Student s) {
        String sql = """
            UPDATE students SET
                ho_ten = ?,
                email = ?,
                sdt = ?,
                gioi_tinh = ?,
                dia_chi = ?,
                hinh_anh = ?
            WHERE ma_sv = ?
        """;

        try (Connection c = DBConnection.getConnection()) {
            if (c == null) return false;

            try (PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, s.getHoTen());
                ps.setString(2, s.getEmail());
                ps.setString(3, s.getSdt());
                ps.setString(4, s.getGioiTinh());
                ps.setString(5, s.getDiaChi());
                ps.setString(6, s.getHinhAnh());
                ps.setString(7, s.getMaSV());

                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= DELETE =================
    public boolean delete(String maSV) {
        String sql = "DELETE FROM students WHERE ma_sv = ?";

        try (Connection c = DBConnection.getConnection()) {
            if (c == null) return false;

            try (PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, maSV);
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= MAP HELPER =================
    private Student mapResultSetToStudent(ResultSet rs) throws SQLException {
        return new Student(
            rs.getString("ma_sv"),
            rs.getString("ho_ten"),
            rs.getString("email"),
            rs.getString("sdt"),
            rs.getString("gioi_tinh"),
            rs.getString("dia_chi"),
            rs.getString("hinh_anh")
        );
    }
}
