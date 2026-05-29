package com.example.ems.view;

import com.example.ems.controller.EmployeeController;
import com.example.ems.controller.AttendanceController;
import com.example.ems.controller.SalaryController;
import com.example.ems.eneity.Employee;
import com.example.ems.eneity.Attendance;
import com.example.ems.eneity.Salary;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class MainFrame extends JFrame {

    // 表格
    private JTable table;
    private DefaultTableModel model;

    // 输入框
    private JTextField txtName, txtDept, txtSalary, txtPosition, txtPhone, txtEmail;
    private JTextField txtAttEmpId, txtAttDate, txtAttStatus;
    private JTextField txtSalaryMonth;

    // 控制器
    private EmployeeController employeeController;
    private AttendanceController attendanceController;
    private SalaryController salaryController;

    // 当前选中的员工ID
    private int selectedEmpId = -1;

    public MainFrame() {
        employeeController = new EmployeeController();
        attendanceController = new AttendanceController();
        salaryController = new SalaryController();

        initUI();
        loadEmployeeData();

        setTitle("企业级员工管理系统");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 650);
        setLocationRelativeTo(null);
    }

    private void initUI() {
        // 创建选项卡面板
        JTabbedPane tabbedPane = new JTabbedPane();

        // 选项卡1：员工管理
        tabbedPane.addTab("员工档案管理", createEmployeePanel());

        // 选项卡2：考勤管理
        tabbedPane.addTab("考勤记录", createAttendancePanel());

        // 选项卡3：薪资管理
        tabbedPane.addTab("薪资核算", createSalaryPanel());

        add(tabbedPane);
    }

    // ==================== 员工管理面板 ====================
    private JPanel createEmployeePanel() {
        JPanel mainPanel = new JPanel(new BorderLayout());

        // 表格
        model = new DefaultTableModel(
                new String[]{"ID", "姓名", "性别", "出生日期", "电话", "邮箱", "入职日期", "部门ID", "职位", "基本工资"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // 表格不可编辑
            }
        };
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        mainPanel.add(sp, BorderLayout.CENTER);

        // 输入面板
        JPanel inputPanel = new JPanel(new GridLayout(3, 6, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("员工信息录入"));

        inputPanel.add(new JLabel("姓名:"));
        txtName = new JTextField();
        inputPanel.add(txtName);

        inputPanel.add(new JLabel("部门ID:"));
        txtDept = new JTextField();
        inputPanel.add(txtDept);

        inputPanel.add(new JLabel("基本工资:"));
        txtSalary = new JTextField();
        inputPanel.add(txtSalary);

        inputPanel.add(new JLabel("职位:"));
        txtPosition = new JTextField();
        inputPanel.add(txtPosition);

        inputPanel.add(new JLabel("电话:"));
        txtPhone = new JTextField();
        inputPanel.add(txtPhone);

        inputPanel.add(new JLabel("邮箱:"));
        txtEmail = new JTextField();
        inputPanel.add(txtEmail);

        mainPanel.add(inputPanel, BorderLayout.NORTH);

        // 按钮面板
        JPanel btnPanel = new JPanel(new FlowLayout());

        JButton btnAdd = new JButton("添加员工");
        JButton btnUpdate = new JButton("修改信息");
        JButton btnDelete = new JButton("删除员工");
        JButton btnTransfer = new JButton("部门调动");
        JButton btnRefresh = new JButton("刷新列表");
        JButton btnClear = new JButton("清空输入");

        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnTransfer);
        btnPanel.add(btnRefresh);
        btnPanel.add(btnClear);

        mainPanel.add(btnPanel, BorderLayout.SOUTH);

        // ========== 事件绑定 ==========

        // 表格点击事件：选中行时自动填充输入框
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    selectedEmpId = (int) model.getValueAt(row, 0);
                    txtName.setText((String) model.getValueAt(row, 1));
                    txtDept.setText(String.valueOf(model.getValueAt(row, 7)));
                    txtSalary.setText(String.valueOf(model.getValueAt(row, 9)));
                    txtPosition.setText((String) model.getValueAt(row, 8));
                    txtPhone.setText((String) model.getValueAt(row, 4));
                    txtEmail.setText((String) model.getValueAt(row, 5));
                }
            }
        });

        // 添加员工
        btnAdd.addActionListener(e -> {
            try {
                Employee emp = new Employee();
                emp.setEmpName(txtName.getText());
                emp.setGender("男");
                emp.setBirthDate("2000-01-01");
                emp.setPhone(txtPhone.getText());
                emp.setEmail(txtEmail.getText());
                emp.setHireDate("2025-01-01");
                emp.setDeptId(Integer.parseInt(txtDept.getText()));
                emp.setPosition(txtPosition.getText());
                emp.setBaseSalary(Double.parseDouble(txtSalary.getText()));

                int result = employeeController.addEmployee(emp);
                if (result > 0) {
                    JOptionPane.showMessageDialog(this, "添加成功！");
                    loadEmployeeData();
                    clearInputs();
                } else {
                    JOptionPane.showMessageDialog(this, "添加失败！", "错误", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "请输入正确的数字格式！", "输入错误", JOptionPane.ERROR_MESSAGE);
            }
        });

        // 修改员工
        btnUpdate.addActionListener(e -> {
            if (selectedEmpId <= 0) {
                JOptionPane.showMessageDialog(this, "请先在表格中选择一个员工！");
                return;
            }
            try {
                Employee emp = new Employee();
                emp.setEmpId(selectedEmpId);
                emp.setEmpName(txtName.getText());
                emp.setGender("男");
                emp.setBirthDate("2000-01-01");
                emp.setPhone(txtPhone.getText());
                emp.setEmail(txtEmail.getText());
                emp.setHireDate("2025-01-01");
                emp.setDeptId(Integer.parseInt(txtDept.getText()));
                emp.setPosition(txtPosition.getText());
                emp.setBaseSalary(Double.parseDouble(txtSalary.getText()));

                int result = employeeController.updateEmployee(emp);
                if (result > 0) {
                    JOptionPane.showMessageDialog(this, "修改成功！");
                    loadEmployeeData();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "请输入正确的数字格式！");
            }
        });

        // 删除员工
        btnDelete.addActionListener(e -> {
            if (selectedEmpId <= 0) {
                JOptionPane.showMessageDialog(this, "请先在表格中选择一个员工！");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this,
                    "确定要删除该员工吗？\n（同时会删除其考勤和薪资记录）",
                    "确认删除", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                int result = employeeController.deleteEmployee(selectedEmpId);
                if (result > 0) {
                    JOptionPane.showMessageDialog(this, "删除成功！");
                    loadEmployeeData();
                    clearInputs();
                }
            }
        });

        // 部门调动
        btnTransfer.addActionListener(e -> {
            if (selectedEmpId <= 0) {
                JOptionPane.showMessageDialog(this, "请先在表格中选择一个员工！");
                return;
            }
            try {
                int newDeptId = Integer.parseInt(txtDept.getText());
                Employee emp = employeeController.getEmployeeById(selectedEmpId);
                if (emp != null) {
                    emp.setDeptId(newDeptId);
                    int result = employeeController.updateEmployee(emp);
                    if (result > 0) {
                        JOptionPane.showMessageDialog(this, "部门调动成功！新部门ID: " + newDeptId);
                        loadEmployeeData();
                    }
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "请输入正确的部门ID！");
            }
        });

        // 刷新
        btnRefresh.addActionListener(e -> loadEmployeeData());

        // 清空
        btnClear.addActionListener(e -> clearInputs());

        return mainPanel;
    }

    // ==================== 考勤管理面板 ====================
    private JPanel createAttendancePanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // 输入区
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("考勤录入"));

        inputPanel.add(new JLabel("员工ID:"));
        txtAttEmpId = new JTextField(5);
        inputPanel.add(txtAttEmpId);

        inputPanel.add(new JLabel("日期(YYYY-MM-DD):"));
        txtAttDate = new JTextField(10);
        inputPanel.add(txtAttDate);

        inputPanel.add(new JLabel("状态:"));
        JComboBox<String> cmbStatus = new JComboBox<>(new String[]{"正常", "迟到", "早退", "缺勤"});
        inputPanel.add(cmbStatus);

        JButton btnAddAtt = new JButton("添加考勤");
        inputPanel.add(btnAddAtt);

        panel.add(inputPanel, BorderLayout.NORTH);

        // 表格
        DefaultTableModel attModel = new DefaultTableModel(
                new String[]{"考勤ID", "员工ID", "日期", "状态"}, 0
        );
        JTable attTable = new JTable(attModel);
        panel.add(new JScrollPane(attTable), BorderLayout.CENTER);

        // 添加考勤
        btnAddAtt.addActionListener(e -> {
            try {
                Attendance att = new Attendance();
                att.setEmpId(Integer.parseInt(txtAttEmpId.getText()));
                att.setAttendDate(txtAttDate.getText());
                att.setStatus((String) cmbStatus.getSelectedItem());

                int result = attendanceController.addAttendance(att);
                if (result > 0) {
                    JOptionPane.showMessageDialog(this, "考勤记录添加成功！");
                    // 刷新当月考勤
                    String month = txtAttDate.getText().substring(0, 7);
                    loadAttendanceData(attModel, month);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "请输入正确的员工ID！");
            }
        });

        // 查询按钮
        JButton btnQueryAtt = new JButton("查询当月考勤");
        inputPanel.add(btnQueryAtt);
        btnQueryAtt.addActionListener(e -> {
            String month = txtAttDate.getText().substring(0, 7);
            loadAttendanceData(attModel, month);
        });

        return panel;
    }

    // ==================== 薪资管理面板 ====================
    private JPanel createSalaryPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // 操作区
        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.setBorder(BorderFactory.createTitledBorder("薪资核算"));

        topPanel.add(new JLabel("核算月份(YYYY-MM):"));
        txtSalaryMonth = new JTextField(7);
        topPanel.add(txtSalaryMonth);

        JButton btnCalculate = new JButton("自动核算薪资");
        JButton btnQuerySalary = new JButton("查询薪资");

        topPanel.add(btnCalculate);
        topPanel.add(btnQuerySalary);

        panel.add(topPanel, BorderLayout.NORTH);

        // 表格
        DefaultTableModel salaryModel = new DefaultTableModel(
                new String[]{"薪资ID", "员工ID", "月份", "基本工资", "缺勤扣款", "实发工资"}, 0
        );
        JTable salaryTable = new JTable(salaryModel);
        panel.add(new JScrollPane(salaryTable), BorderLayout.CENTER);

        // 核算薪资
        btnCalculate.addActionListener(e -> {
            String month = txtSalaryMonth.getText().trim();
            if (month.isEmpty()) {
                JOptionPane.showMessageDialog(this, "请输入月份！");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this,
                    "确定要核算" + month + "的薪资吗？\n（缺勤每次扣100元）",
                    "确认核算", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                int result = salaryController.calculateMonthlySalary(month);
                JOptionPane.showMessageDialog(this, "薪资核算完成！共处理" + result + "条记录");
                loadSalaryData(salaryModel, month);
            }
        });

        // 查询薪资
        btnQuerySalary.addActionListener(e -> {
            String month = txtSalaryMonth.getText().trim();
            if (!month.isEmpty()) {
                loadSalaryData(salaryModel, month);
            }
        });

        return panel;
    }

    // ==================== 数据加载方法 ====================

    private void loadEmployeeData() {
        model.setRowCount(0);
        List<Employee> list = employeeController.getAllEmployees();
        for (Employee e : list) {
            model.addRow(new Object[]{
                    e.getEmpId(),
                    e.getEmpName(),
                    e.getGender(),
                    e.getBirthDate(),
                    e.getPhone(),
                    e.getEmail(),
                    e.getHireDate(),
                    e.getDeptId(),
                    e.getPosition(),
                    e.getBaseSalary()
            });
        }
    }

    private void loadAttendanceData(DefaultTableModel attModel, String month) {
        attModel.setRowCount(0);
        List<Attendance> list = attendanceController.getAttendanceByMonth(month);
        for (Attendance a : list) {
            attModel.addRow(new Object[]{
                    a.getAttendId(),
                    a.getEmpId(),
                    a.getAttendDate(),
                    a.getStatus()
            });
        }
    }

    private void loadSalaryData(DefaultTableModel salaryModel, String month) {
        salaryModel.setRowCount(0);
        List<Salary> list = salaryController.getSalaryByMonth(month);
        for (Salary s : list) {
            salaryModel.addRow(new Object[]{
                    s.getSalaryId(),
                    s.getEmpId(),
                    s.getSalaryMonth(),
                    s.getBaseSalary(),
                    s.getAbsenceDeduction(),
                    s.getNetSalary()
            });
        }
    }

    private void clearInputs() {
        txtName.setText("");
        txtDept.setText("");
        txtSalary.setText("");
        txtPosition.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        selectedEmpId = -1;
    }

    // ==================== 主入口 ====================
    public static void main(String[] args) {
        // 设置观感
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}