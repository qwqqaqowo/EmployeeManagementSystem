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

    // 员工输入框
    private JTextField txtName, txtDept, txtSalary, txtPosition, txtPhone, txtEmail;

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
        setSize(950, 680);
        setLocationRelativeTo(null);
    }

    private void initUI() {
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("员工档案管理", createEmployeePanel());
        tabbedPane.addTab("考勤记录", createAttendancePanel());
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
                return false;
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

        // 表格点击事件
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    selectedEmpId = (int) model.getValueAt(row, 0);
                    txtName.setText((String) model.getValueAt(row, 1));
                    txtDept.setText(String.valueOf(model.getValueAt(row, 7)));
                    txtSalary.setText(String.valueOf(model.getValueAt(row, 9)));
                    txtPosition.setText(model.getValueAt(row, 8) != null ? (String) model.getValueAt(row, 8) : "");
                    txtPhone.setText(model.getValueAt(row, 4) != null ? (String) model.getValueAt(row, 4) : "");
                    txtEmail.setText(model.getValueAt(row, 5) != null ? (String) model.getValueAt(row, 5) : "");
                }
            }
        });

        // 添加员工
        btnAdd.addActionListener(e -> {
            try {
                if (txtName.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "姓名不能为空！");
                    return;
                }
                Employee emp = new Employee();
                emp.setEmpName(txtName.getText().trim());
                emp.setGender("男");
                emp.setBirthDate("2000-01-01");
                emp.setPhone(txtPhone.getText().trim());
                emp.setEmail(txtEmail.getText().trim());
                emp.setHireDate("2025-01-01");
                emp.setDeptId(Integer.parseInt(txtDept.getText().trim()));
                emp.setPosition(txtPosition.getText().trim());
                emp.setBaseSalary(Double.parseDouble(txtSalary.getText().trim()));

                int result = employeeController.addEmployee(emp);
                if (result > 0) {
                    JOptionPane.showMessageDialog(this, "添加成功！");
                    loadEmployeeData();
                    clearInputs();
                } else {
                    JOptionPane.showMessageDialog(this, "添加失败！部门ID可能不存在", "错误", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "部门ID和工资必须是数字！", "输入错误", JOptionPane.ERROR_MESSAGE);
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
                emp.setEmpName(txtName.getText().trim());
                emp.setGender("男");
                emp.setBirthDate("2000-01-01");
                emp.setPhone(txtPhone.getText().trim());
                emp.setEmail(txtEmail.getText().trim());
                emp.setHireDate("2025-01-01");
                emp.setDeptId(Integer.parseInt(txtDept.getText().trim()));
                emp.setPosition(txtPosition.getText().trim());
                emp.setBaseSalary(Double.parseDouble(txtSalary.getText().trim()));

                int result = employeeController.updateEmployee(emp);
                if (result > 0) {
                    JOptionPane.showMessageDialog(this, "修改成功！");
                    loadEmployeeData();
                } else {
                    JOptionPane.showMessageDialog(this, "修改失败！部门ID可能不存在", "错误", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "部门ID和工资必须是数字！");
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
                int newDeptId = Integer.parseInt(txtDept.getText().trim());
                Employee emp = employeeController.getEmployeeById(selectedEmpId);
                if (emp != null) {
                    String oldDeptName = getDeptName(emp.getDeptId());
                    emp.setDeptId(newDeptId);
                    int result = employeeController.updateEmployee(emp);
                    if (result > 0) {
                        String newDeptName = getDeptName(newDeptId);
                        JOptionPane.showMessageDialog(this,
                                "部门调动成功！\n" +
                                        "员工: " + emp.getEmpName() + "\n" +
                                        "原部门: " + oldDeptName + " → 新部门: " + newDeptName);
                        loadEmployeeData();
                    } else {
                        JOptionPane.showMessageDialog(this, "调动失败！目标部门ID可能不存在", "错误", JOptionPane.ERROR_MESSAGE);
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

    // 根据部门ID获取部门名称
    private String getDeptName(int deptId) {
        switch (deptId) {
            case 1: return "技术部";
            case 2: return "市场部";
            case 3: return "人事部";
            case 4: return "财务部";
            case 5: return "运营部";
            default: return "部门ID:" + deptId;
        }
    }

    // ==================== 考勤管理面板 ====================
    private JPanel createAttendancePanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // 输入区
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("考勤录入"));

        inputPanel.add(new JLabel("员工ID:"));
        JTextField txtAttEmpId = new JTextField(5);
        inputPanel.add(txtAttEmpId);

        // 显示员工姓名
        JLabel lblAttEmpName = new JLabel("");
        lblAttEmpName.setFont(new Font("微软雅黑", Font.BOLD, 14));
        lblAttEmpName.setForeground(Color.BLUE);
        inputPanel.add(lblAttEmpName);

        JButton btnCheckEmp = new JButton("查询");
        inputPanel.add(btnCheckEmp);

        inputPanel.add(new JLabel("日期(YYYY-MM-DD):"));
        JTextField txtAttDate = new JTextField(10);
        inputPanel.add(txtAttDate);

        inputPanel.add(new JLabel("状态:"));
        JComboBox<String> cmbStatus = new JComboBox<>(new String[]{"正常", "迟到", "早退", "缺勤"});
        inputPanel.add(cmbStatus);

        JButton btnAddAtt = new JButton("添加考勤");
        inputPanel.add(btnAddAtt);

        panel.add(inputPanel, BorderLayout.NORTH);

        // 表格
        DefaultTableModel attModel = new DefaultTableModel(
                new String[]{"考勤ID", "员工ID", "姓名", "日期", "状态"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable attTable = new JTable(attModel);
        panel.add(new JScrollPane(attTable), BorderLayout.CENTER);

        // 查询区
        JPanel queryPanel = new JPanel(new FlowLayout());
        queryPanel.add(new JLabel("查询月份(YYYY-MM):"));
        JTextField txtQueryMonth = new JTextField(7);
        queryPanel.add(txtQueryMonth);
        JButton btnQueryAtt = new JButton("查询考勤");
        queryPanel.add(btnQueryAtt);
        JButton btnRefreshAtt = new JButton("显示全部");
        queryPanel.add(btnRefreshAtt);
        panel.add(queryPanel, BorderLayout.SOUTH);

        // ========== 事件 ==========

        // 输入员工ID后按回车或失去焦点自动查姓名
        txtAttEmpId.addActionListener(e -> updateEmpNameLabel(txtAttEmpId, lblAttEmpName));
        txtAttEmpId.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                updateEmpNameLabel(txtAttEmpId, lblAttEmpName);
            }
        });

        // 查询按钮
        btnCheckEmp.addActionListener(e -> updateEmpNameLabel(txtAttEmpId, lblAttEmpName));

        // 添加考勤
        btnAddAtt.addActionListener(e -> {
            try {
                String empIdStr = txtAttEmpId.getText().trim();
                String dateStr = txtAttDate.getText().trim();

                if (empIdStr.isEmpty() || dateStr.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "员工ID和日期不能为空！");
                    return;
                }

                int empId = Integer.parseInt(empIdStr);
                Employee emp = employeeController.getEmployeeById(empId);
                if (emp == null) {
                    JOptionPane.showMessageDialog(this, "员工ID不存在！", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Attendance att = new Attendance();
                att.setEmpId(empId);
                att.setAttendDate(dateStr);
                att.setStatus((String) cmbStatus.getSelectedItem());

                int result = attendanceController.addAttendance(att);
                if (result > 0) {
                    JOptionPane.showMessageDialog(this,
                            "考勤添加成功！\n" +
                                    "员工: " + emp.getEmpName() + "\n" +
                                    "日期: " + dateStr + "\n" +
                                    "状态: " + cmbStatus.getSelectedItem());
                    loadAttendanceData(attModel, "");
                } else {
                    JOptionPane.showMessageDialog(this, "添加失败！", "错误", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "请输入正确的员工ID（数字）！");
            }
        });

        // 查询考勤
        btnQueryAtt.addActionListener(e -> {
            String month = txtQueryMonth.getText().trim();
            loadAttendanceData(attModel, month);
        });

        // 显示全部
        btnRefreshAtt.addActionListener(e -> loadAttendanceData(attModel, ""));

        return panel;
    }

    // 根据员工ID查询并显示姓名
    private void updateEmpNameLabel(JTextField txtEmpId, JLabel lblName) {
        try {
            String text = txtEmpId.getText().trim();
            if (text.isEmpty()) {
                lblName.setText("");
                return;
            }
            int empId = Integer.parseInt(text);
            Employee emp = employeeController.getEmployeeById(empId);
            if (emp != null) {
                lblName.setText("👤 " + emp.getEmpName());
                lblName.setForeground(new Color(0, 128, 0));
            } else {
                lblName.setText("❌ 员工不存在");
                lblName.setForeground(Color.RED);
            }
        } catch (NumberFormatException ex) {
            lblName.setText("⚠️ 请输入数字");
            lblName.setForeground(Color.ORANGE);
        }
    }

    // ==================== 薪资管理面板 ====================
    private JPanel createSalaryPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // 操作区
        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.setBorder(BorderFactory.createTitledBorder("薪资核算"));

        topPanel.add(new JLabel("核算月份(YYYY-MM):"));
        JTextField txtSalaryMonth = new JTextField(7);
        topPanel.add(txtSalaryMonth);

        JButton btnCalculate = new JButton("自动核算薪资");
        JButton btnQuerySalary = new JButton("查询薪资");
        JButton btnShowAll = new JButton("显示全部");

        topPanel.add(btnCalculate);
        topPanel.add(btnQuerySalary);
        topPanel.add(btnShowAll);

        panel.add(topPanel, BorderLayout.NORTH);

        // 表格
        DefaultTableModel salaryModel = new DefaultTableModel(
                new String[]{"薪资ID", "员工ID", "姓名", "月份", "基本工资", "缺勤扣款", "实发工资"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable salaryTable = new JTable(salaryModel);
        panel.add(new JScrollPane(salaryTable), BorderLayout.CENTER);

        // 状态栏
        JLabel lblStatus = new JLabel("就绪");
        lblStatus.setBorder(BorderFactory.createEmptyBorder(3, 10, 3, 10));
        panel.add(lblStatus, BorderLayout.SOUTH);

        // 核算薪资
        btnCalculate.addActionListener(e -> {
            String month = txtSalaryMonth.getText().trim();
            if (month.isEmpty()) {
                JOptionPane.showMessageDialog(this, "请输入月份！");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this,
                    "确定要核算 " + month + " 的薪资吗？\n\n" +
                            "计算规则：\n" +
                            "• 基本工资来自员工档案\n" +
                            "• 缺勤扣款 = 缺勤次数 × 100元\n" +
                            "• 实发工资 = 基本工资 - 缺勤扣款",
                    "确认核算", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                lblStatus.setText("正在核算...");
                int result = salaryController.calculateMonthlySalary(month);
                lblStatus.setText("核算完成！共处理 " + result + " 条记录");
                JOptionPane.showMessageDialog(this, "薪资核算完成！\n共处理 " + result + " 条记录");
                loadSalaryData(salaryModel, month);
            }
        });

        // 查询薪资
        btnQuerySalary.addActionListener(e -> {
            String month = txtSalaryMonth.getText().trim();
            if (!month.isEmpty()) {
                loadSalaryData(salaryModel, month);
                lblStatus.setText("显示 " + month + " 的薪资记录");
            }
        });

        // 显示全部
        btnShowAll.addActionListener(e -> {
            loadSalaryData(salaryModel, null);
            lblStatus.setText("显示全部薪资记录");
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
        List<Attendance> list;

        if (month == null || month.isEmpty()) {
            list = attendanceController.getAttendanceByMonth("");
        } else {
            list = attendanceController.getAttendanceByMonth(month);
        }

        for (Attendance a : list) {
            String empName = "";
            Employee emp = employeeController.getEmployeeById(a.getEmpId());
            if (emp != null) {
                empName = emp.getEmpName();
            }

            attModel.addRow(new Object[]{
                    a.getAttendId(),
                    a.getEmpId(),
                    empName,
                    a.getAttendDate(),
                    a.getStatus()
            });
        }
    }

    private void loadSalaryData(DefaultTableModel salaryModel, String month) {
        salaryModel.setRowCount(0);
        List<Salary> list;

        if (month == null || month.isEmpty()) {
            list = salaryController.getSalaryByMonth("");
        } else {
            list = salaryController.getSalaryByMonth(month);
        }

        for (Salary s : list) {
            String empName = "";
            Employee emp = employeeController.getEmployeeById(s.getEmpId());
            if (emp != null) {
                empName = emp.getEmpName();
            }

            salaryModel.addRow(new Object[]{
                    s.getSalaryId(),
                    s.getEmpId(),
                    empName,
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
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}