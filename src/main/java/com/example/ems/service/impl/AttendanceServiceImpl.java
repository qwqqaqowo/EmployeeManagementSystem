package com.example.ems.service.impl;

import com.example.ems.dao.AttendanceDao;
import com.example.ems.eneity.Attendance;
import com.example.ems.service.AttendanceService;
import org.apache.log4j.Logger;

import java.util.List;
public class AttendanceServiceImpl implements AttendanceService {

    private static final Logger log = Logger.getLogger(AttendanceServiceImpl.class);
    private AttendanceDao attendanceDao = new AttendanceDao();

    @Override
    public int addAttendance(Attendance att) {
        log.info("添加考勤: 员工ID=" + att.getEmpId() + ", 日期=" + att.getAttendDate() + ", 状态=" + att.getStatus());
        return attendanceDao.add(att);
    }

    @Override
    public List<Attendance> getAttendanceByEmpMonth(int empId, String month) {
        log.info("查询员工ID=" + empId + ", 月份=" + month + "的考勤");
        return attendanceDao.findByEmpIdAndMonth(empId, month);
    }

    @Override
    public List<Attendance> getAttendanceByMonth(String month) {
        log.info("查询月份=" + month + "的全部考勤");
        return attendanceDao.findByMonth(month);
    }

    @Override
    public int updateAttendanceStatus(int attendId, String newStatus) {
        log.info("修改考勤ID=" + attendId + "的状态为" + newStatus);
        return attendanceDao.updateStatus(attendId, newStatus);
    }
}