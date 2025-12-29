/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Admin
 */

public class StudentPanel extends JPanel {

    // --- 1. Khai báo các thành phần UI ---
    
    // Phần nhập liệu
    private JTextField txtMaSV, txtHoTen, txtEmail, txtSDT, txtSearch;
    private JRadioButton rbNam, rbNu;
    private ButtonGroup bgGioiTinh;
    private JTextArea taDiaChi;
    private JButton btnNew, btnSave, btnUpdate, btnDelete, btnSearch;
    private JButton btnFinish, btnOK;
    private JLabel lblImage; // Khung ảnh
    // Lưu đường dẫn ảnh được chọn
    private String imagePath;


    // Phần Bảng
    private JTable studentTable;
    private DefaultTableModel tableModel;

    public StudentPanel() {
        // Thiết lập layout chung cho Panel (chia 3 phần chính: Nhập liệu trên, Tìm kiếm, Bảng)
        this.setLayout(new BorderLayout(5, 5));
        
        // --- 2. Xây dựng Panel Nhập liệu Chính (NORTH) ---
        JPanel inputPanel = createInputPanel();
        this.add(inputPanel, BorderLayout.NORTH);

        // --- 3. Xây dựng Panel Bảng (CENTER/SOUTH) ---
        JPanel tablePanel = createTablePanel();
        this.add(tablePanel, BorderLayout.CENTER);
        
        // --- 4. Xây dựng Panel Nút Finish/OK (SOUTH) ---
        JPanel finishPanel = createFinishButtonPanel();
        this.add(finishPanel, BorderLayout.SOUTH);
    }
    
    // Phương thức tạo Panel Nhập liệu (GridBagLayout)
    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        
        // Đặt tiêu đề
        JLabel titleLabel = new JLabel("Quản Lý Hồ Sơ Sinh Viên", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // --- Panel Giữa (Input + Buttons) ---
        JPanel mainContent = new JPanel(new GridBagLayout());
        mainContent.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --- Cột 1 & 2: Ảnh (Cột 1) và Input (Cột 2) ---
        
        // 1. Ảnh lớn (2 hàng)
        lblImage = new JLabel();
        lblImage.setPreferredSize(new Dimension(150, 150));
        lblImage.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        lblImage.setIcon(new ImageIcon("path/to/default_image.png")); // Thêm ảnh mặc định
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridheight = 4; gbc.anchor = GridBagConstraints.NORTH;
        mainContent.add(lblImage, gbc);
        
        // 2. Input Fields (Căn chỉnh theo hình ảnh)
        gbc.gridheight = 1; gbc.anchor = GridBagConstraints.WEST;
        gbc.weightx = 0.0; // Label không giãn ngang
        
        // Mã SV
        gbc.gridx = 1; gbc.gridy = 0; mainContent.add(new JLabel("Mã SV:"), gbc);
gbc.gridx = 2; gbc.weightx = 1.0; txtMaSV = new JTextField(15); mainContent.add(txtMaSV, gbc);
        
        // Họ Tên
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 0.0; mainContent.add(new JLabel("Họ Tên:"), gbc);
        gbc.gridx = 2; gbc.weightx = 1.0; txtHoTen = new JTextField(15); mainContent.add(txtHoTen, gbc);

        // Email
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 0.0; mainContent.add(new JLabel("Email:"), gbc);
        gbc.gridx = 2; gbc.weightx = 1.0; txtEmail = new JTextField(15); mainContent.add(txtEmail, gbc);

        // SĐT
        gbc.gridx = 1; gbc.gridy = 3; gbc.weightx = 0.0; mainContent.add(new JLabel("SĐT:"), gbc);
        gbc.gridx = 2; gbc.weightx = 1.0; txtSDT = new JTextField(15); mainContent.add(txtSDT, gbc);
        
        // Ghi chú SĐT
        gbc.gridx = 2; gbc.gridy = 4; gbc.weightx = 1.0; gbc.insets = new Insets(0, 5, 10, 5);
        JLabel noteSDT = new JLabel("(sẽ điền thoại bắt buộc tối thiểu 10 chữ số, định dạng vùng là +84)");
        noteSDT.setFont(new Font("Arial", Font.ITALIC, 10));
        mainContent.add(noteSDT, gbc);
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Giới Tính
        JPanel gioitinhPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        rbNam = new JRadioButton("Nam");
        rbNu = new JRadioButton("Nữ");
        bgGioiTinh = new ButtonGroup();
        bgGioiTinh.add(rbNam);
        bgGioiTinh.add(rbNu);
        gioitinhPanel.add(rbNam);
        gioitinhPanel.add(rbNu);

        gbc.gridx = 1; gbc.gridy = 5; gbc.weightx = 0.0; mainContent.add(new JLabel("Giới Tính:"), gbc);
        gbc.gridx = 2; gbc.weightx = 1.0; mainContent.add(gioitinhPanel, gbc);
        
        // Địa Chỉ
        gbc.gridx = 1; gbc.gridy = 6; gbc.weightx = 0.0; gbc.anchor = GridBagConstraints.NORTH;
        mainContent.add(new JLabel("Địa Chỉ:"), gbc);
        
        taDiaChi = new JTextArea(3, 15); // 3 hàng, 15 cột
        JScrollPane scrollDiaChi = new JScrollPane(taDiaChi);
        gbc.gridx = 2; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.BOTH; gbc.gridheight = 2;
        mainContent.add(scrollDiaChi, gbc);
        gbc.gridheight = 1; gbc.fill = GridBagConstraints.HORIZONTAL; // Reset
        
        // --- Cột 3: Các Nút Hành Động (Action Buttons) ---
        JPanel actionButtons = new JPanel();
        actionButtons.setLayout(new BoxLayout(actionButtons, BoxLayout.Y_AXIS));
        actionButtons.setPreferredSize(new Dimension(100, 200));

        btnNew = new JButton("New");
        btnSave = new JButton("Save");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        
        actionButtons.add(Box.createVerticalStrut(10));
        actionButtons.add(btnNew);
        actionButtons.add(Box.createVerticalStrut(10));
        actionButtons.add(btnSave);
        actionButtons.add(Box.createVerticalStrut(10));
actionButtons.add(btnUpdate);
        actionButtons.add(Box.createVerticalStrut(10));
        actionButtons.add(btnDelete);
        
        gbc.gridx = 3; gbc.gridy = 0; gbc.gridheight = 8; gbc.weightx = 0.0; gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.NORTHEAST;
        mainContent.add(actionButtons, gbc);

        panel.add(mainContent, BorderLayout.CENTER);
        return panel;
    }
    
    // Phương thức tạo Panel Bảng (Tìm kiếm và JTable)
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- 1. Phần Tìm kiếm (NORTH) ---
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("TÌM KIẾM THEO MÃ SINH VIÊN:"));
        txtSearch = new JTextField(10);
        btnSearch = new JButton("search");
        
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        panel.add(searchPanel, BorderLayout.NORTH);

        // --- 2. Phần Bảng (CENTER) ---
        String[] columnNames = {"Mã SV", "Họ Tên", "Email", "Số ĐT", "Giới Tính", "Địa Chỉ", "Hình Ảnh"};
        tableModel = new DefaultTableModel(columnNames, 0); 
        studentTable = new JTable(tableModel);
        
        JScrollPane scrollPane = new JScrollPane(studentTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    // Phương thức tạo Panel Nút Finish/OK
    private JPanel createFinishButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnFinish = new JButton("Finish");
        btnOK = new JButton("OK");
        
        panel.add(btnFinish);
        panel.add(btnOK);
        return panel;
    }

    // --- 4. Getters (Rất quan trọng cho Controller) ---
    
   // ================= GETTERS CHO CONTROLLER =================

// Buttons
public JButton getBtnNew() {
    return btnNew;
}

public JButton getBtnSave() {
    return btnSave;
}

public JButton getBtnUpdate() {
    return btnUpdate;
}

public JButton getBtnDelete() {
    return btnDelete;
}

public JButton getBtnSearch() {
    return btnSearch;
}

public JButton getBtnFinish() {
    return btnFinish;
}

public JButton getBtnOK() {
    return btnOK;
}

// TextFields
public JTextField getTxtMaSV() {
    return txtMaSV;
}

public JTextField getTxtHoTen() {
    return txtHoTen;
}

public JTextField getTxtEmail() {
    return txtEmail;
}

public JTextField getTxtSDT() {
    return txtSDT;
}

public JTextField getTxtSearch() {
    return txtSearch;
}

// RadioButtons
public JRadioButton getRbNam() {
    return rbNam;
}

public JRadioButton getRbNu() {
    return rbNu;
}

// TextArea
public JTextArea getTaDiaChi() {
    return taDiaChi;
}

// Table
public JTable getStudentTable() {
    return studentTable;
}

public DefaultTableModel getTableModel() {
    return tableModel;
}

public JLabel getLblImage() {
    return lblImage;
}

public String getImagePath() {
    return imagePath;
}

public void setImagePath(String imagePath) {
    this.imagePath = imagePath;
}

}
    
