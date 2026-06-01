package com.example.ems.dao;

import com.example.ems.eneity.Attendance;
import com.example.ems.util.DruidUtil;
import org.apache.log4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AttendanceDao {

    private static final Logger log = Logger.getLogger(AttendanceDao.class);

    // 添加考勤记录
    public int add(Attendance att) {
        String sql = "INSERT INTO attendance(emp_id, attend_date, status) VALUES(?, ?, ?)";
        try (Connection conn = DruidUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, att.getEmpId());
            ps.setString(2, att.getAttendDate());
            ps.setString(3, att.getStatus());
            return ps.executeUpdate();
        } catch (SQLException e) {
            log.error("考勤记录失败", e);
            return 0;
        }
    }

    /** 查询某员工某月的考勤记录 */
    public List<Attendance> findByEmpIdAndMonth(int empId, String month) {
        List<Attendance> list = new ArrayList<>();
        String sql = "SELECT * FROM attendance WHERE emp_id = ? AND attend_date LIKE ?";
        try (Connection conn = DruidUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, empId);
            ps.setString(2, month + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapAttendance(rs));
                }
            }
        } catch (SQLException e) {
            log.error("查询考勤记录失败", e);
        }
        return list;
    }

    /** 查询某月全部考勤记录 */
    public List<Attendance> findByMonth(String month) {
        List<Attendance> list = new ArrayList<>();
        String sql;

        if (month == null || month.isEmpty()) {
            // 查询全部
            sql = "SELECT * FROM attendance ORDER BY attend_date DESC";
        } else {
            // 按月份查询
            sql = "SELECT * FROM attendance WHERE attend_date LIKE ? ORDER BY attend_date DESC";
        }

        try (Connection conn = DruidUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (month != null && !month.isEmpty()) {
                ps.setString(1, month + "%");
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapAttendance(rs));
                }
            }
        } catch (SQLException e) {
            log.error("查询月考勤失败", e);
        }
        return list;
    }

    /** 修改考勤状态 */
    public int updateStatus(int attendId, String newStatus) {
        String sql = "UPDATE attendance SET status = ? WHERE attend_id = ?";
        try (Connection conn = DruidUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newStatus);
            ps.setInt(2, attendId);
            return ps.executeUpdate();
        } catch (SQLException e) {
            log.error("修改考勤状态失败", e);
            return 0;
        }
    }

    // 抽取公共映射方法
    private Attendance mapAttendance(ResultSet rs) throws SQLException {
        Attendance att = new Attendance();
        att.setAttendId(rs.getInt("attend_id"));
        att.setEmpId(rs.getInt("emp_id"));
        att.setAttendDate(rs.getString("attend_date"));
        att.setStatus(rs.getString("status"));
        return att;
    }
}