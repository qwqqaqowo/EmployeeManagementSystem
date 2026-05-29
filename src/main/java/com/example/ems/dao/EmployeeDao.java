package com.example.ems.dao;

import com.example.ems.eneity.Employee;
import com.example.ems.util.DruidUtil;
import org.apache.log4j.Logger;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDao {
    private static final Logger log = Logger.getLogger(EmployeeDao.class);

    // 增
    public int add(Employee emp) {
        String sql = "INSERT INTO employees(emp_name,gender,birth_date,phone,email,hire_date,dept_id,position,base_salary) VALUES(?,?,?,?,?,?,?,?,?)";
        try (Connection conn = DruidUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, emp.getEmpName());
            ps.setString(2, emp.getGender());
            ps.setString(3, emp.getBirthDate());
            ps.setString(4, emp.getPhone());
            ps.setString(5, emp.getEmail());
            ps.setString(6, emp.getHireDate());
            ps.setInt(7, emp.getDeptId());
            ps.setString(8, emp.getPosition());
            ps.setDouble(9, emp.getBaseSalary());
            return ps.executeUpdate();
        } catch (SQLException e) {
            log.error("添加员工失败", e);
            return 0;
        }
    }

    // 删
    public int delete(int id) {
        String sql = "DELETE FROM employees WHERE emp_id=?";
        try (Connection conn = DruidUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            log.error("删除员工失败", e);
            return 0;
        }
    }

    // 改（包含部门调动）
    public int update(Employee emp) {
        String sql = "UPDATE employees SET emp_name=?,gender=?,birth_date=?,phone=?,email=?,hire_date=?,dept_id=?,position=?,base_salary=? WHERE emp_id=?";
        try (Connection conn = DruidUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, emp.getEmpName());
            ps.setString(2, emp.getGender());
            ps.setString(3, emp.getBirthDate());
            ps.setString(4, emp.getPhone());
            ps.setString(5, emp.getEmail());
            ps.setString(6, emp.getHireDate());
            ps.setInt(7, emp.getDeptId());
            ps.setString(8, emp.getPosition());
            ps.setDouble(9, emp.getBaseSalary());
            ps.setInt(10, emp.getEmpId());
            return ps.executeUpdate();
        } catch (SQLException e) {
            log.error("更新员工失败", e);
            return 0;
        }
    }

    // 查全部
    public List<Employee> findAll() {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employees";
        try (Connection conn = DruidUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Employee e = new Employee();
                e.setEmpId(rs.getInt("emp_id"));
                e.setEmpName(rs.getString("emp_name"));
                e.setGender(rs.getString("gender"));
                e.setBirthDate(rs.getString("birth_date"));
                e.setPhone(rs.getString("phone"));
                e.setEmail(rs.getString("email"));
                e.setHireDate(rs.getString("hire_date"));
                e.setDeptId(rs.getInt("dept_id"));
                e.setPosition(rs.getString("position"));
                e.setBaseSalary(rs.getDouble("base_salary"));
                list.add(e);
            }
        } catch (SQLException e) {
            log.error("查询员工列表失败", e);
        }
        return list;
    }

    // 在EmployeeDao.java中添加这两个方法

    /** 根据ID查询单个员工 */
    public Employee findById(int id) {
        String sql = "SELECT * FROM employees WHERE emp_id = ?";
        try (Connection conn = DruidUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapEmployee(rs);
                }
            }
        } catch (SQLException e) {
            log.error("查询员工失败", e);
        }
        return null;
    }

    /** 根据部门查询员工 */
    public List<Employee> findByDept(int deptId) {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employees WHERE dept_id = ?";
        try (Connection conn = DruidUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, deptId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapEmployee(rs));
                }
            }
        } catch (SQLException e) {
            log.error("查询部门员工失败", e);
        }
        return list;
    }

    // 抽取公共方法，避免代码重复
    private Employee mapEmployee(ResultSet rs) throws SQLException {
        Employee e = new Employee();
        e.setEmpId(rs.getInt("emp_id"));
        e.setEmpName(rs.getString("emp_name"));
        e.setGender(rs.getString("gender"));
        e.setBirthDate(rs.getString("birth_date"));
        e.setPhone(rs.getString("phone"));
        e.setEmail(rs.getString("email"));
        e.setHireDate(rs.getString("hire_date"));
        e.setDeptId(rs.getInt("dept_id"));
        e.setPosition(rs.getString("position"));
        e.setBaseSalary(rs.getDouble("base_salary"));
        return e;
    }

}