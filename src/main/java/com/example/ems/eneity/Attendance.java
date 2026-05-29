package com.example.ems.eneity;

public class Attendance {
    private int attendId;
    private int empId;
    private String attendDate;
    private String status;

    public Attendance() {
    }

    public Attendance(int attendId, int empId, String attendDate, String status) {
        this.attendId = attendId;
        this.empId = empId;
        this.attendDate = attendDate;
        this.status = status;
    }

    public int getAttendId() {
        return attendId;
    }

    public void setAttendId(int attendId) {
        this.attendId = attendId;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getAttendDate() {
        return attendDate;
    }

    public void setAttendDate(String attendDate) {
        this.attendDate = attendDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}