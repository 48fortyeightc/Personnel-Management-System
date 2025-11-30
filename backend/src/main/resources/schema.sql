DROP TABLE IF EXISTS sys_role_menu;
DROP TABLE IF EXISTS sys_user_role;
DROP TABLE IF EXISTS file_record;
DROP TABLE IF EXISTS leave_request;
DROP TABLE IF EXISTS attendance_record;
DROP TABLE IF EXISTS benefit;
DROP TABLE IF EXISTS salary;
DROP TABLE IF EXISTS employee;
DROP TABLE IF EXISTS dept;
DROP TABLE IF EXISTS city;
DROP TABLE IF EXISTS sys_menu;
DROP TABLE IF EXISTS sys_role;
DROP TABLE IF EXISTS sys_user;

CREATE TABLE sys_user (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50),
  full_name VARCHAR(50),
  email VARCHAR(100),
  phone VARCHAR(30),
  department_id BIGINT,
  status VARCHAR(20),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE sys_role (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50),
  code VARCHAR(50),
  description VARCHAR(200)
);

CREATE TABLE sys_menu (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50),
  path VARCHAR(120),
  icon VARCHAR(50),
  parent_id BIGINT,
  sort_order INT
);

CREATE TABLE sys_user_role (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT,
  role_id BIGINT
);

CREATE TABLE sys_role_menu (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  role_id BIGINT,
  menu_id BIGINT
);

CREATE TABLE dept (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(80),
  parent_id BIGINT,
  manager VARCHAR(50),
  description VARCHAR(200)
);

CREATE TABLE city (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(80),
  province VARCHAR(80)
);

CREATE TABLE employee (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(80),
  position VARCHAR(80),
  department_id BIGINT,
  hire_date DATE,
  status VARCHAR(30),
  email VARCHAR(100),
  phone VARCHAR(30),
  city_id BIGINT
);

CREATE TABLE salary (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  employee_id BIGINT,
  salary_month VARCHAR(10),
  base_salary DECIMAL(10,2),
  bonus DECIMAL(10,2),
  deductions DECIMAL(10,2),
  net_pay DECIMAL(10,2)
);

CREATE TABLE benefit (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  employee_id BIGINT,
  city_id BIGINT,
  pension DECIMAL(10,2),
  medical DECIMAL(10,2),
  unemployment DECIMAL(10,2),
  injury DECIMAL(10,2),
  maternity DECIMAL(10,2),
  housing_fund DECIMAL(10,2)
);

CREATE TABLE attendance_record (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  employee_id BIGINT,
  att_month VARCHAR(10),
  present_days INT,
  absent_days INT,
  overtime_hours DOUBLE,
  performance_grade VARCHAR(20)
);

CREATE TABLE leave_request (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  employee_id BIGINT,
  start_date DATE,
  end_date DATE,
  type VARCHAR(30),
  reason VARCHAR(200),
  status VARCHAR(30),
  approver VARCHAR(50)
);

CREATE TABLE file_record (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  file_name VARCHAR(200),
  stored_path VARCHAR(300),
  url VARCHAR(300),
  uploader VARCHAR(80),
  size BIGINT,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
