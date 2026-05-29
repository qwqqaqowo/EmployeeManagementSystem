package com.example.ems.service;

import com.example.ems.eneity.Attendance;
import java.util.List;

public interface AttendanceService {

    int addAttendance(Attendance att);

    List<Attendance> getAttendanceByEmpMonth(int empId, String month);

    List<Attendance> getAttendanceByMonth(String month);

    int updateAttendanceStatus(int attendId, String newStatus);
}