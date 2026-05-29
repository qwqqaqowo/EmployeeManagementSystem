package com.example.ems.controller;

import com.example.ems.eneity.Salary;
import com.example.ems.service.SalaryService;
import com.example.ems.service.impl.SalaryServiceImpl;

import java.util.List;

public class SalaryController {

    private SalaryService salaryService = new SalaryServiceImpl();

    public int calculateMonthlySalary(String month) {
        return salaryService.calculateMonthlySalary(month);
    }

    public Salary getSalaryByEmpMonth(int empId, String month) {
        return salaryService.getSalaryByEmpMonth(empId, month);
    }

    public List<Salary> getSalaryByMonth(String month) {
        return salaryService.getSalaryByMonth(month);
    }

    public List<Salary> getSalaryByEmpId(int empId) {
        return salaryService.getSalaryByEmpId(empId);
    }

    public int deleteSalaryByMonth(String month) {
        return salaryService.deleteSalaryByMonth(month);
    }
}