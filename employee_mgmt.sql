CREATE DATABASE IF NOT EXISTS employee_mgmt DEFAULT CHARACTER SET utf8mb4;
USE employee_mgmt;

-- 部门表
DROP TABLE IF EXISTS departments;
CREATE TABLE departments (
                             dept_id INT PRIMARY KEY AUTO_INCREMENT,
                             dept_name VARCHAR(50) NOT NULL UNIQUE,
                             dept_location VARCHAR(100)
) ENGINE=InnoDB;

-- 员工表
DROP TABLE IF EXISTS employees;
CREATE TABLE employees (
                           emp_id INT PRIMARY KEY AUTO_INCREMENT,
                           emp_name VARCHAR(50) NOT NULL,
                           gender VARCHAR(5),
                           birth_date DATE,
                           phone VARCHAR(20),
                           email VARCHAR(100),
                           hire_date DATE,
                           dept_id INT,
                           position VARCHAR(50),
                           base_salary DECIMAL(10,2),
                           FOREIGN KEY (dept_id) REFERENCES departments(dept_id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- 考勤表
DROP TABLE IF EXISTS attendance;
CREATE TABLE attendance (
                            attend_id INT PRIMARY KEY AUTO_INCREMENT,
                            emp_id INT NOT NULL,
                            attend_date DATE NOT NULL,
                            status VARCHAR(20) NOT NULL,  -- '正常','迟到','早退','缺勤'
                            FOREIGN KEY (emp_id) REFERENCES employees(emp_id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- 薪资表
DROP TABLE IF EXISTS salaries;
CREATE TABLE salaries (
                          salary_id INT PRIMARY KEY AUTO_INCREMENT,
                          emp_id INT NOT NULL,
                          salary_month VARCHAR(10) NOT NULL,  -- 格式 '2026-05'
                          base_salary DECIMAL(10,2),
                          absence_deduction DECIMAL(10,2) DEFAULT 0.00,
                          net_salary DECIMAL(10,2),
                          FOREIGN KEY (emp_id) REFERENCES employees(emp_id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- 初始测试数据
INSERT INTO departments VALUES (1,'技术部','3楼'),(2,'市场部','5楼');
INSERT INTO employees (emp_name,gender,dept_id,position,base_salary,hire_date)
VALUES ('张三','男',1,'工程师',8000,'2024-01-15'),
       ('李四','女',2,'市场专员',7000,'2024-03-01');