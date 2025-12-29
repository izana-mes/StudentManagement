/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.GradeDAO;
import view.GradePanel;

import javax.swing.*;
import java.util.List;

public class GradeController {

    private GradePanel view;
    private GradeDAO dao;

    public GradeController(GradePanel view) {
        this.view = view;
        this.dao = new GradeDAO();

        loadTop3();
        addEvents();
    }

    private void addEvents() {

        // 🔍 SEARCH
        view.getBtnSearch().addActionListener(e -> {
            String maSV = view.getTxtMaSV().getText().trim();

            if (maSV.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Vui lòng nhập mã sinh viên");
                return;
            }

            Object[] row = dao.findByMaSV(maSV);
            if (row == null) {
                JOptionPane.showMessageDialog(view, "Không tìm thấy sinh viên");
                return;
            }

            view.getTxtMaSV_Input().setText(row[0].toString());
            view.getTxtHoTenSV().setText(row[1].toString());
            view.getTxtTiengAnh().setText(row[2] == null ? "" : row[2].toString());
            view.getTxtTinHoc().setText(row[3] == null ? "" : row[3].toString());
            view.getTxtGiaoDucTC().setText(row[4] == null ? "" : row[4].toString());
        });

        // 💾 SAVE
        view.getBtnSave().addActionListener(e -> {
            try {
                String maSV = view.getTxtMaSV_Input().getText().trim();
                float ta = Float.parseFloat(view.getTxtTiengAnh().getText());
                float th = Float.parseFloat(view.getTxtTinHoc().getText());
                float gdtc = Float.parseFloat(view.getTxtGiaoDucTC().getText());

                dao.insert(maSV, ta, th, gdtc);
                JOptionPane.showMessageDialog(view, "Lưu điểm thành công");
                loadTop3();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, "Lỗi lưu điểm");
                ex.printStackTrace();
            }
        });

        // ✏ UPDATE
        view.getBtnUpdate().addActionListener(e -> {
            try {
                String maSV = view.getTxtMaSV_Input().getText().trim();
                float ta = Float.parseFloat(view.getTxtTiengAnh().getText());
                float th = Float.parseFloat(view.getTxtTinHoc().getText());
                float gdtc = Float.parseFloat(view.getTxtGiaoDucTC().getText());

                dao.update(maSV, ta, th, gdtc);
                JOptionPane.showMessageDialog(view, "Cập nhật điểm thành công");
                loadTop3();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, "Lỗi cập nhật điểm");
                ex.printStackTrace();
            }
        });

        // 🗑 DELETE
        view.getBtnDelete().addActionListener(e -> {
            String maSV = view.getTxtMaSV_Input().getText().trim();
            if (maSV.isEmpty()) return;

            int confirm = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc muốn xóa điểm?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                dao.delete(maSV);
                clearForm();
                loadTop3();
            }
        });

        // 🆕 NEW
        view.getBtnNew().addActionListener(e -> clearForm());
    }

    private void loadTop3() {
        List<Object[]> list = dao.getTop3();
        view.updateTable(list);
    }

    private void clearForm() {
        view.getTxtMaSV().setText("");
        view.getTxtMaSV_Input().setText("");
        view.getTxtHoTenSV().setText("");
        view.getTxtTiengAnh().setText("");
        view.getTxtTinHoc().setText("");
        view.getTxtGiaoDucTC().setText("");
    }
}


