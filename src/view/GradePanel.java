package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

public class GradePanel extends JPanel {

    // --- 1. Khai báo các thành phần UI ---
    
    // Phần Tìm kiếm & Nhập liệu
    private JTextField txtMaSV, txtHoTenSV, txtMaSV_Input, txtTiengAnh, txtTinHoc, txtGiaoDucTC, txtDiemTB;
    private JButton btnSearch, btnNew, btnSave, btnUpdate, btnDelete;
    private JButton btnFirst, btnPrevious, btnNext, btnLast; // Nút điều hướng bản ghi

    // Phần Bảng
    private JTable gradeTable;
    private DefaultTableModel tableModel;

    public GradePanel() {
        // Thiết lập layout chung
        this.setLayout(new BorderLayout(10, 10));
        this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // --- 2. Tiêu đề (NORTH) ---
        JLabel titleLabel = new JLabel("Quản Lý Điểm Sinh Viên", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(50, 0, 150)); // Màu xanh tím đậm
        this.add(titleLabel, BorderLayout.NORTH);

        // --- 3. Panel Chính Giữa (CENTER) ---
        // Chia thành 3 phần: Tìm kiếm (Top), Nhập/Sửa Điểm (Center), Nút Hành động (Right)
        JPanel mainContentPanel = new JPanel(new BorderLayout(10, 10));
        
        mainContentPanel.add(createSearchPanel(), BorderLayout.NORTH);
        mainContentPanel.add(createInputFormAndActionsPanel(), BorderLayout.CENTER);
        
        this.add(mainContentPanel, BorderLayout.CENTER);

        // --- 4. Panel Bảng (SOUTH) ---
        this.add(createTablePanel(), BorderLayout.SOUTH);
    }
    
    // --- Phương thức Tạo Panel Tìm kiếm ---
    private JPanel createSearchPanel() {
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        searchPanel.setBorder(BorderFactory.createEtchedBorder());
        
        searchPanel.add(new JLabel("Mã SV:"));
        txtMaSV = new JTextField(15);
        searchPanel.add(txtMaSV);
        
        btnSearch = new JButton("Search", new ImageIcon("path/to/search_icon.png"));
        searchPanel.add(btnSearch);
        
        return searchPanel;
    }

    // --- Phương thức Tạo Form Nhập liệu và Panel Nút ---
    private JPanel createInputFormAndActionsPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 0));
        
        // 1. Form Nhập/Sửa Điểm (CENTER)
        JPanel inputForm = createGradeInputForm();
        panel.add(inputForm, BorderLayout.CENTER);
        
        // 2. Nút Hành động CRUD (EAST)
        JPanel actionButtons = createActionButtons();
        panel.add(actionButtons, BorderLayout.EAST);
        
        return panel;
    }
    
    // --- Phương thức Tạo Form Điểm (Sử dụng GridBagLayout) ---
    private JPanel createGradeInputForm() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new TitledBorder(BorderFactory.createEtchedBorder(), "")); // Border rỗng
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Ho Ten SV (Hàng 0)
        gbc.gridx = 0; gbc.gridy = 0; formPanel.add(new JLabel("Họ Tên SV:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; txtHoTenSV = new JTextField(20); txtHoTenSV.setEditable(false); formPanel.add(txtHoTenSV, gbc);
        gbc.weightx = 0.0; // Reset
        
        // Ma SV (Hàng 1)
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(new JLabel("Mã SV:"), gbc);
        gbc.gridx = 1; txtMaSV_Input = new JTextField(10); txtMaSV_Input.setEditable(false); formPanel.add(txtMaSV_Input, gbc);
        
        // Tieng Anh (Hàng 2)
        gbc.gridx = 0; gbc.gridy = 2; formPanel.add(new JLabel("Tiếng Anh:"), gbc);
        gbc.gridx = 1; txtTiengAnh = new JTextField(10); formPanel.add(txtTiengAnh, gbc);

        // Tin Học (Hàng 3)
        gbc.gridx = 0; gbc.gridy = 3; formPanel.add(new JLabel("Tin Học:"), gbc);
        gbc.gridx = 1; txtTinHoc = new JTextField(10); formPanel.add(txtTinHoc, gbc);

        
        // Giáo dục TC (Hàng 4)
        gbc.gridx = 0; gbc.gridy = 4; formPanel.add(new JLabel("Giáo dục TC:"), gbc);
        gbc.gridx = 1; txtGiaoDucTC = new JTextField(10); formPanel.add(txtGiaoDucTC, gbc);
        
        return formPanel;
    }
    
    // --- Phương thức Tạo Nút Hành động (CRUD) ---
    private JPanel createActionButtons() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Khoảng cách
        
        // Nút New
        btnNew = new JButton("New", new ImageIcon("path/to/new_icon.png"));
        btnNew.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(btnNew);
        panel.add(Box.createVerticalStrut(10));
        
        // Nút Save
        btnSave = new JButton("Save", new ImageIcon("path/to/save_icon.png"));
        btnSave.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(btnSave);
        panel.add(Box.createVerticalStrut(10));
// Nút Delete
        btnDelete = new JButton("Delete", new ImageIcon("path/to/delete_icon.png"));
        btnDelete.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(btnDelete);
        panel.add(Box.createVerticalStrut(10));

        // Nút Update
        btnUpdate = new JButton("Update", new ImageIcon("path/to/update_icon.png"));
        btnUpdate.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(btnUpdate);
        
        return panel;
    }


    // --- Phương thức Tạo Panel Bảng Kết quả ---
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JLabel caption = new JLabel("3 Sinh Viên Có Điểm Cao Nhất");
        caption.setFont(new Font("Arial", Font.BOLD, 12));
        caption.setForeground(new Color(0, 0, 150));
        panel.add(caption, BorderLayout.NORTH);

        String[] columnNames = {"Mã SV", "Họ Tên", "Tiếng Anh", "Tin Học", "Giáo Dục TC", "Điểm TB"};
        tableModel = new DefaultTableModel(columnNames, 0); 
        gradeTable = new JTable(tableModel);
        
        JScrollPane scrollPane = new JScrollPane(gradeTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    // --- 5. Getters cho Controller ---
    
    // Getters cho các nút
    public JButton getBtnSearch() { return btnSearch; }
    public JButton getBtnNew() { return btnNew; }
    public JButton getBtnSave() { return btnSave; }
    public JButton getBtnUpdate() { return btnUpdate; }
    public JButton getBtnDelete() { return btnDelete; }
    public JButton getBtnFirst() { return btnFirst; }
    public JButton getBtnPrevious() { return btnPrevious; }
    public JButton getBtnNext() { return btnNext; }
    public JButton getBtnLast() { return btnLast; }
    
    // Getters cho các trường nhập liệu
    public JTextField getTxtMaSV() { return txtMaSV; } // Ma SV trong ô tìm kiếm
    public JTextField getTxtHoTenSV() { return txtHoTenSV; }
    public JTextField getTxtMaSV_Input() { return txtMaSV_Input; } // Ma SV trong form điểm
    public JTextField getTxtTiengAnh() { return txtTiengAnh; }
    public JTextField getTxtTinHoc() { return txtTinHoc; }
    public JTextField getTxtGiaoDucTC() { return txtGiaoDucTC; }
public JTextField getTxtDiemTB() { return txtDiemTB; }
    
    // Getter cho Bảng
    public DefaultTableModel getTableModel() { return tableModel; }
    public JTable getGradeTable() { return gradeTable; }
    
    // Phương thức để Controller đổ dữ liệu vào bảng
    public void updateTable(java.util.List<Object[]> topGrades) {
        tableModel.setRowCount(0);
        for (Object[] row : topGrades) {
            tableModel.addRow(row);
        }
    }
}
