package com.example.ems.service;

import com.example.ems.eneity.Salary;
import java.util.List;

public interface SalaryService {

    int calculateMonthlySalary(String month);

    Salary getSalaryByEmpMonth(int empId, String month);

    List<Salary> getSalaryByMonth(String month);

    List<Salary> getSalaryByEmpId(int empId);

    int deleteSalaryByMonth(String month);
}