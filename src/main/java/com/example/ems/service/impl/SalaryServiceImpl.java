package com.example.ems.service.impl;

import com.example.ems.dao.SalaryDao;
import com.example.ems.eneity.Salary;
import com.example.ems.service.SalaryService;
import org.apache.log4j.Logger;

import java.util.List;

public class SalaryServiceImpl implements SalaryService {

    private static final Logger log = Logger.getLogger(SalaryServiceImpl.class);
    private SalaryDao salaryDao = new SalaryDao();

    @Override
    public int calculateMonthlySalary(String month) {
        log.info("开始核算" + month + "的薪资...");
        // 先删除旧数据，避免重复核算
        salaryDao.deleteByMonth(month);
        int count = salaryDao.calculateMonthlySalary(month);
        log.info("薪资核算完成，共处理" + count + "条记录");
        return count;
    }

    @Override
    public Salary getSalaryByEmpMonth(int empId, String month) {
        log.info("查询员工ID=" + empId + ", 月份=" + month + "的薪资");
        return salaryDao.findByEmpIdAndMonth(empId, month);
    }

    @Override
    public List<Salary> getSalaryByMonth(String month) {
        log.info("查询月份=" + month + "的所有薪资");
        return salaryDao.findByMonth(month);
    }

    @Override
    public List<Salary> getSalaryByEmpId(int empId) {
        log.info("查询员工ID=" + empId + "的所有薪资记录");
        return salaryDao.findByEmpId(empId);
    }

    @Override
    public int deleteSalaryByMonth(String month) {
        log.info("删除月份=" + month + "的薪资记录");
        return salaryDao.deleteByMonth(month);
    }
}