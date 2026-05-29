package com.example.ems.service;

import com.example.ems.eneity.Employee;

import java.util.List;

public interface EmployeeService {

    int addEmployee(Employee e);


    int deleteEmployee(int id);

    int updateEmployee(Employee e);


    List<Employee> getAllEmployees();

    Employee getEmployeeById(int id);

    List<Employee> getEmployeesByDept(int deptId);
}