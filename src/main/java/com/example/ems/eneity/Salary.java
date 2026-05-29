package com.example.ems.eneity;

public class Salary {
    private int salaryId;
    private int empId;
    private String salaryMonth;
    private double baseSalary;
    private double absenceDeduction;
    private double netSalary;

    public Salary(){}

    public Salary(int salaryId, int empId, String salaryMonth, double baseSalary, double absenceDeduction, double netSalary) {
        this.salaryId = salaryId;
        this.empId = empId;
        this.salaryMonth = salaryMonth;
        this.baseSalary = baseSalary;
        this.absenceDeduction = absenceDeduction;
        this.netSalary = netSalary;
    }

    public int getSalaryId() {
        return salaryId;
    }

    public void setSalaryId(int salaryId) {
        this.salaryId = salaryId;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getSalaryMonth() {
        return salaryMonth;
    }

    public void setSalaryMonth(String salaryMonth) {
        this.salaryMonth = salaryMonth;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public double getAbsenceDeduction() {
        return absenceDeduction;
    }

    public void setAbsenceDeduction(double absenceDeduction) {
        this.absenceDeduction = absenceDeduction;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public void setNetSalary(double netSalary) {
        this.netSalary = netSalary;
    }
}
