/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import controller.GradeController;
import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import controller.StudentController;

/**
 *
 * @author Admin
 */
public class MainFrame extends JFrame {
     // Khai báo các thành phần UI
    private JTabbedPane tabbedPane;
    
    // Khai báo các View Panels để Controller có thể truy cập sau này
    private StudentPanel studentPanel;
    private ClassPanel classPanel;
    private DepartmentPanel departmentPanel;
    private GradePanel gradePanel;
    private SchedulePanel schedulePanel;

    public MainFrame() {
        // --- 1. Thiết lập Cấu hình Cơ bản cho Cửa sổ ---
        this.setTitle("Hệ thống Quản lý Sinh viên");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Thoát khi đóng cửa sổ
        this.setLocationRelativeTo(null); // Đặt cửa sổ ra giữa màn hình
        
        // --- 2. Khởi tạo JTabbedPane (Thanh Điều hướng) ---
        tabbedPane = new JTabbedPane();
        
        // --- 3. Khởi tạo và Thêm các Panel Chức năng ---
        

        // 3.1. Panel Quản lý Sinh viên
        studentPanel = new StudentPanel();
        new StudentController(studentPanel); //  GẮN CONTROLLER
        tabbedPane.addTab("👤 Sinh viên", studentPanel);
        
        // 3.2. Panel Quản lý Lớp học
        classPanel = new ClassPanel();
        tabbedPane.addTab("🏫 Lớp học", classPanel);
        
        // 3.3. Panel Quản lý Khoa
        departmentPanel = new DepartmentPanel();
        tabbedPane.addTab("🏛️ Khoa", departmentPanel);
        
        // 3.4. Panel Quản lý Điểm
        gradePanel = new GradePanel();
        new GradeController(gradePanel);
        tabbedPane.addTab("📝 Điểm số", gradePanel);
        
        // 3.5. Panel Quản lý Lịch học
        schedulePanel = new SchedulePanel();
        tabbedPane.addTab("🗓️ Lịch học", schedulePanel);
        
        // --- 4. Thêm JTabbedPane vào MainFrame ---
        this.add(tabbedPane, BorderLayout.CENTER);
        
        // Bật hiển thị cửa sổ
        // this.setVisible(true); // Được gọi ở App.java
    }
    
    // --- 5. Getters (Rất quan trọng cho Controller) ---
    // Controller sẽ dùng các Getters này để truy cập các Panel và gắn sự kiện/đổ dữ liệu.
    public StudentPanel getStudentPanel() { return studentPanel; }
    public ClassPanel getClassPanel() { return classPanel; }
    public DepartmentPanel getDepartmentPanel() { return departmentPanel; }
    public GradePanel getGradePanel() { return gradePanel; }
    public SchedulePanel getSchedulePanel() { return schedulePanel; }

}
