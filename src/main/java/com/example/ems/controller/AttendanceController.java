package com.example.ems.controller;

import com.example.ems.eneity.Attendance;
import com.example.ems.service.AttendanceService;
import com.example.ems.service.impl.AttendanceServiceImpl;

import java.util.List;

public class AttendanceController {

    private AttendanceService attendanceService = new AttendanceServiceImpl();

    public int addAttendance(Attendance att) {
        return attendanceService.addAttendance(att);
    }

    public List<Attendance> getAttendanceByEmpMonth(int empId, String month) {
        return attendanceService.getAttendanceByEmpMonth(empId, month);
    }

    // ========== 加上这个方法 ==========
    public List<Attendance> getAttendanceByMonth(String month) {
        return attendanceService.getAttendanceByMonth(month);
    }
    // ==================================

    public int updateAttendanceStatus(int attendId, String newStatus) {
        return attendanceService.updateAttendanceStatus(attendId, newStatus);
    }
}