package com.example.ems.dao;

import com.example.ems.eneity.Salary;
import com.example.ems.util.DruidUtil;
import org.apache.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SalaryDao {

    private static final Logger log = Logger.getLogger(SalaryDao.class);

    /**
     * 核算某月薪资
     * 统计缺勤天数，每次缺勤扣100元
     */
    public int calculateMonthlySalary(String month) {
        String sql = "INSERT INTO salaries(emp_id, salary_month, base_salary, absence_deduction, net_salary) " +
                "SELECT e.emp_id, ?, e.base_salary, " +
                "COALESCE((SELECT COUNT(*) FROM attendance WHERE emp_id = e.emp_id AND attend_date LIKE ? AND status = '缺勤') * 100, 0), " +
                "e.base_salary - COALESCE((SELECT COUNT(*) FROM attendance WHERE emp_id = e.emp_id AND attend_date LIKE ? AND status = '缺勤') * 100, 0) " +
                "FROM employees e";
        try (Connection conn = DruidUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, month);
            ps.setString(2, month + "%");
            ps.setString(3, month + "%");
            return ps.executeUpdate();
        } catch (SQLException e) {
            log.error("薪资核算失败", e);
            return 0;
        }
    }

    /**
     * 查询某员工某月的薪资记录
     */
    public Salary findByEmpIdAndMonth(int empId, String month) {
        String sql = "SELECT * FROM salaries WHERE emp_id = ? AND salary_month = ?";
        try (Connection conn = DruidUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, empId);
            ps.setString(2, month);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapSalary(rs);
                }
            }
        } catch (SQLException e) {
            log.error("查询薪资失败", e);
        }
        return null;
    }

    /**
     * 查询某月所有员工的薪资列表
     */
    public List<Salary> findByMonth(String month) {
        List<Salary> list = new ArrayList<>();
        String sql;

        if (month == null || month.isEmpty()) {
            sql = "SELECT * FROM salaries ORDER BY salary_month DESC";
        } else {
            sql = "SELECT * FROM salaries WHERE salary_month = ?";
        }

        try (Connection conn = DruidUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (month != null && !month.isEmpty()) {
                ps.setString(1, month);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapSalary(rs));
                }
            }
        } catch (SQLException e) {
            log.error("查询薪资列表失败", e);
        }
        return list;
    }
    /**
     * 查询某员工所有薪资记录
     */
    public List<Salary> findByEmpId(int empId) {
        List<Salary> list = new ArrayList<>();
        String sql = "SELECT * FROM salaries WHERE emp_id = ? ORDER BY salary_month DESC";
        try (Connection conn = DruidUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, empId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapSalary(rs));
                }
            }
        } catch (SQLException e) {
            log.error("查询员工薪资记录失败", e);
        }
        return list;
    }

    /**
     * 删除某月薪资记录（重新核算前先清除旧数据）
     */
    public int deleteByMonth(String month) {
        String sql = "DELETE FROM salaries WHERE salary_month = ?";
        try (Connection conn = DruidUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, month);
            return ps.executeUpdate();
        } catch (SQLException e) {
            log.error("删除薪资记录失败", e);
            return 0;
        }
    }

    /**
     * 公共映射方法，避免代码重复
     */
    private Salary mapSalary(ResultSet rs) throws SQLException {
        Salary s = new Salary();
        s.setSalaryId(rs.getInt("salary_id"));
        s.setEmpId(rs.getInt("emp_id"));
        s.setSalaryMonth(rs.getString("salary_month"));
        s.setBaseSalary(rs.getDouble("base_salary"));
        s.setAbsenceDeduction(rs.getDouble("absence_deduction"));
        s.setNetSalary(rs.getDouble("net_salary"));
        return s;
    }
}