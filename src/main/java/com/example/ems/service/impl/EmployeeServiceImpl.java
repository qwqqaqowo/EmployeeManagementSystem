package com.example.ems.service.impl;


import com.example.ems.dao.EmployeeDao;
import com.example.ems.eneity.Employee;
import com.example.ems.service.EmployeeService;
import org.apache.log4j.Logger;

import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {

    private static final Logger log = Logger.getLogger(EmployeeServiceImpl.class);
    private EmployeeDao employeeDao = new EmployeeDao();

    @Override
    public int addEmployee(Employee e) {
        log.info("添加员工: " + e.getEmpName());
        return employeeDao.add(e);
    }

    @Override
    public int deleteEmployee(int id) {
        log.info("删除员工ID: " + id);
        return employeeDao.delete(id);
    }

    @Override
    public int updateEmployee(Employee e) {
        log.info("更新员工ID: " + e.getEmpId() + ", 调入部门ID: " + e.getDeptId());
        return employeeDao.update(e);
    }

    @Override
    public List<Employee> getAllEmployees() {
        log.info("查询所有员工列表");
        return employeeDao.findAll();
    }

    @Override
    public Employee getEmployeeById(int id) {
        log.info("查询员工ID: " + id);
        return employeeDao.findById(id);
    }

    @Override
    public List<Employee> getEmployeesByDept(int deptId) {
        log.info("查询部门ID为" + deptId + "的员工");
        return employeeDao.findByDept(deptId);
    }
}