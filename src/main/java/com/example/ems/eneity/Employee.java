package com.example.ems.eneity;

public class Employee {
    private int empId;
    private String empName;
    private String gender;
    private String birthDate;
    private String phone;
    private String email;
    private String hireDate;
    private int deptId;
    private String position;
    private double baseSalary;

    // 全参构造
    public Employee(int empId, String empName, String gender, String birthDate,
                    String phone, String email, String hireDate, int deptId,
                    String position, double baseSalary) {
        this.empId = empId;
        this.empName = empName;
        this.gender = gender;
        this.birthDate = birthDate;
        this.phone = phone;
        this.email = email;
        this.hireDate = hireDate;
        this.deptId = deptId;
        this.position = position;
        this.baseSalary = baseSalary;
    }

    // 无参构造
    public Employee() {}

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getHireDate() {
        return hireDate;
    }

    public void setHireDate(String hireDate) {
        this.hireDate = hireDate;
    }

    public int getDeptId() {
        return deptId;
    }

    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }
}