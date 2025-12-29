/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.StudentDAO;
import model.Student;
import view.StudentPanel;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.util.List;

public class StudentController {

    private StudentPanel view;
    private StudentDAO dao;

    public StudentController(StudentPanel view) {
        this.view = view;
        this.dao = new StudentDAO();

        initEvent();
        loadTable();
    }

    // ================= SỰ KIỆN =================
    private void initEvent() {

        view.getBtnSave().addActionListener(e -> save());
        view.getBtnUpdate().addActionListener(e -> update());
        view.getBtnDelete().addActionListener(e -> delete());
        view.getBtnNew().addActionListener(e -> clearForm());

        // Click bảng → load form + ảnh
        view.getStudentTable().getSelectionModel()
                .addListSelectionListener(e -> loadFormFromTable());

        // Click ảnh → chọn ảnh
        view.getLblImage().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                chooseImage();
            }
        });
    }

    // ================= CRUD =================

    private void save() {
        Student s = getStudentFromForm();
        if (dao.insert(s)) {
            JOptionPane.showMessageDialog(view, "Thêm sinh viên thành công");
            loadTable();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(view, "Thêm thất bại");
        }
    }

    private void update() {
        Student s = getStudentFromForm();
        if (dao.update(s)) {
            JOptionPane.showMessageDialog(view, "Cập nhật thành công");
            loadTable();
        } else {
            JOptionPane.showMessageDialog(view, "Cập nhật thất bại");
        }
    }

    private void delete() {
        int row = view.getStudentTable().getSelectedRow();
        if (row == -1) return;

        String maSV = view.getStudentTable().getValueAt(row, 0).toString();

        int confirm = JOptionPane.showConfirmDialog(
                view, "Bạn có chắc muốn xóa?", "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (dao.delete(maSV)) {
                JOptionPane.showMessageDialog(view, "Xóa thành công");
                loadTable();
                clearForm();
            }
        }
    }

    // ================= HỖ TRỢ =================

    private Student getStudentFromForm() {
        return new Student(
                view.getTxtMaSV().getText().trim(),
                view.getTxtHoTen().getText().trim(),
                view.getTxtEmail().getText().trim(),
                view.getTxtSDT().getText().trim(),
                view.getRbNam().isSelected() ? "Nam" : "Nữ",
                view.getTaDiaChi().getText().trim(),
                view.getImagePath()   // 🔥 LƯU ẢNH
        );
    }

    private void loadTable() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        List<Student> list = dao.getAll();
        for (Student s : list) {
            model.addRow(new Object[]{
                    s.getMaSV(),
                    s.getHoTen(),
                    s.getEmail(),
                    s.getSdt(),
                    s.getGioiTinh(),
                    s.getDiaChi(),
                    s.getHinhAnh()
            });
        }
    }

    private void loadFormFromTable() {
        int row = view.getStudentTable().getSelectedRow();
        if (row == -1) return;

        view.getTxtMaSV().setText(view.getStudentTable().getValueAt(row, 0).toString());
        view.getTxtHoTen().setText(view.getStudentTable().getValueAt(row, 1).toString());
        view.getTxtEmail().setText(view.getStudentTable().getValueAt(row, 2).toString());
        view.getTxtSDT().setText(view.getStudentTable().getValueAt(row, 3).toString());
        view.getTaDiaChi().setText(view.getStudentTable().getValueAt(row, 5).toString());

        String gt = view.getStudentTable().getValueAt(row, 4).toString();
        view.getRbNam().setSelected(gt.equals("Nam"));
        view.getRbNu().setSelected(gt.equals("Nữ"));

        // 🔥 Load ảnh
        String imagePath = (String) view.getStudentTable().getValueAt(row, 6);
        view.setImagePath(imagePath);
        loadImageToLabel(imagePath);
    }

    private void clearForm() {
        view.getTxtMaSV().setText("");
        view.getTxtHoTen().setText("");
        view.getTxtEmail().setText("");
        view.getTxtSDT().setText("");
        view.getTaDiaChi().setText("");
        view.getRbNam().setSelected(true);

        view.setImagePath(null);
        view.getLblImage().setIcon(null);
    }

    // ================= IMAGE =================

    private void chooseImage() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Chọn ảnh sinh viên");
        chooser.setFileFilter(new FileNameExtensionFilter(
                "Image files", "jpg", "png", "jpeg"
        ));

        int result = chooser.showOpenDialog(view);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            view.setImagePath(file.getAbsolutePath());
            loadImageToLabel(file.getAbsolutePath());
        }
    }

    private void loadImageToLabel(String path) {
        if (path == null || path.isEmpty()) return;

        ImageIcon icon = new ImageIcon(path);
        Image img = icon.getImage().getScaledInstance(
                150, 150, Image.SCALE_SMOOTH
        );
        view.getLblImage().setIcon(new ImageIcon(img));
    }
}

