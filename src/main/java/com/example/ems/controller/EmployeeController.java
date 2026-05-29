package com.example.ems.controller;

import com.example.ems.eneity.Employee;
import com.example.ems.service.EmployeeService;
import com.example.ems.service.impl.EmployeeServiceImpl;

import java.util.List;

public class EmployeeController {

    // 面向接口编程，不直接new实现类
    private EmployeeService employeeService = new EmployeeServiceImpl();

    public int addEmployee(Employee e) {
        return employeeService.addEmployee(e);
    }

    public int deleteEmployee(int id) {
        return employeeService.deleteEmployee(id);
    }

    public int updateEmployee(Employee e) {
        return employeeService.updateEmployee(e);
    }

    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    public Employee getEmployeeById(int id) {
        return employeeService.getEmployeeById(id);
    }
}