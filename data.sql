INSERT INTO sys_role (id, name, code, description) VALUES
  (1, '管理员', 'ADMIN', '系统管理员'),
  (2, '人力', 'HR', '人力资源管理员'),
  (3, '财务', 'FINANCE', '财务管理员'),
  (4, '部门经理', 'MANAGER', '部门主管');

INSERT INTO sys_menu (id, name, path, icon, parent_id, sort_order) VALUES
  (1, '首页', '/home', 'home', NULL, 1),
  (2, '用户', '/users', 'user', NULL, 2),
  (3, '角色管理', '/roles', 'team', NULL, 3),
  (4, '菜单管理', '/menus', 'menu', NULL, 4),
  (5, '考勤管理', '/attendance', 'calendar', NULL, 5),
  (6, '薪资管理', '/salary', 'pay', NULL, 6),
  (7, '文件管理', '/files', 'file', NULL, 7);

INSERT INTO dept (id, name, parent_id, manager, description) VALUES
  (1, '人力资源部', NULL, '王静', '负责招聘与培训'),
  (2, '研发部', NULL, '李雷', '产品研发'),
  (3, '财务部', NULL, '韩梅', '财务管理'),
  (4, '销售部', NULL, '陈丽', '市场与客户拓展'),
  (5, '运营部', NULL, '赵云', '流程与效率优化');

INSERT INTO city (id, name, province) VALUES
  (1, '上海', '上海'),
  (2, '北京', '北京'),
  (3, '深圳', '广东'),
  (4, '杭州', '浙江'),
  (5, '成都', '四川');

INSERT INTO sys_user (id, username, full_name, email, phone, department_id, status, created_at) VALUES
  (1, 'admin', '系统管理员', 'admin@company.com', '13800000000', 1, 'ACTIVE', CURRENT_TIMESTAMP()),
  (2, 'hr01', '张颖', 'hr01@company.com', '13800000001', 1, 'ACTIVE', CURRENT_TIMESTAMP()),
  (3, 'fin01', '刘旭', 'fin01@company.com', '13800000002', 3, 'ACTIVE', CURRENT_TIMESTAMP()),
  (4, 'ops01', '陈丽', 'ops01@company.com', '13800000003', 5, 'ACTIVE', CURRENT_TIMESTAMP()),
  (5, 'sales01', '王强', 'sales01@company.com', '13800000004', 4, 'ACTIVE', CURRENT_TIMESTAMP());

INSERT INTO sys_user_role (id, user_id, role_id) VALUES
  (1, 1, 1),
  (2, 2, 2),
  (3, 3, 3),
  (4, 4, 4),
  (5, 5, 4);

INSERT INTO sys_role_menu (id, role_id, menu_id) VALUES
  (1, 1, 1),
  (2, 1, 2),
  (3, 1, 3),
  (4, 1, 4),
  (5, 1, 5),
  (6, 1, 6),
  (7, 1, 7),
  (8, 2, 1),
  (9, 2, 2),
  (10, 2, 3),
  (11, 3, 1),
  (12, 3, 6);

INSERT INTO employee (id, name, position, department_id, hire_date, status, email, phone, city_id) VALUES
  (1, '赵一', '人事专员', 1, '2023-02-01', '在职', 'zhaoyi@company.com', '13810000000', 1),
  (2, '钱二', 'Java工程师', 2, '2022-06-15', '在职', 'qianer@company.com', '13810000001', 2),
  (3, '孙三', '财务主管', 3, '2021-09-01', '在职', 'sunsan@company.com', '13810000002', 3),
  (4, '李四', '销售经理', 4, '2020-03-20', '在职', 'lisi@company.com', '13810000003', 4),
  (5, '周五', '运营专员', 5, '2023-08-10', '在职', 'zhouwu@company.com', '13810000004', 5),
  (6, '吴六', '测试工程师', 2, '2024-01-05', '在职', 'wuliu@company.com', '13810000005', 4),
  (7, '郑七', '产品经理', 2, '2023-05-18', '在职', 'zhengqi@company.com', '13810000006', 1),
  (8, '王八', '数据分析师', 5, '2022-11-22', '在职', 'wangba@company.com', '13810000007', 2);

INSERT INTO salary (id, employee_id, salary_month, base_salary, bonus, deductions, net_pay) VALUES
  (1, 1, '2025-10', 12000, 1500, 800, 12700),
  (2, 2, '2025-10', 18000, 3000, 1200, 19800),
  (3, 3, '2025-10', 15000, 2000, 1000, 16000),
  (4, 4, '2025-10', 16000, 4000, 1200, 18800),
  (5, 5, '2025-10', 11000, 1200, 500, 11700),
  (6, 6, '2025-10', 14000, 1000, 800, 14200),
  (7, 7, '2025-10', 15500, 2500, 900, 17100),
  (8, 8, '2025-10', 13000, 1800, 700, 14100);

INSERT INTO benefit (id, employee_id, city_id, pension, medical, unemployment, injury, maternity, housing_fund) VALUES
  (1, 1, 1, 800, 600, 100, 80, 70, 900),
  (2, 2, 2, 1000, 700, 120, 90, 80, 1100),
  (3, 3, 3, 900, 650, 110, 85, 75, 950),
  (4, 4, 4, 950, 680, 115, 90, 78, 980),
  (5, 5, 5, 850, 620, 105, 82, 72, 920),
  (6, 6, 4, 900, 640, 110, 85, 74, 940),
  (7, 7, 1, 920, 660, 112, 86, 76, 960),
  (8, 8, 2, 880, 630, 108, 83, 73, 930);

INSERT INTO attendance_record (id, employee_id, att_month, present_days, absent_days, overtime_hours, performance_grade) VALUES
  (1, 1, '2025-10', 20, 1, 5.5, 'A'),
  (2, 2, '2025-10', 19, 0, 8.0, 'A'),
  (3, 3, '2025-10', 18, 2, 3.0, 'B'),
  (4, 4, '2025-10', 21, 0, 6.5, 'A'),
  (5, 5, '2025-10', 20, 1, 2.0, 'B'),
  (6, 6, '2025-10', 19, 0, 4.0, 'A'),
  (7, 7, '2025-10', 20, 0, 3.5, 'A'),
  (8, 8, '2025-10', 18, 1, 1.5, 'B');

INSERT INTO leave_request (id, employee_id, start_date, end_date, type, reason, status, approver) VALUES
  (1, 2, '2025-11-02', '2025-11-04', '年假', '旅行计划', 'APPROVED', '王静'),
  (2, 3, '2025-11-10', '2025-11-12', '病假', '感冒休息', 'PENDING', NULL),
  (3, 4, '2025-11-15', '2025-11-16', '事假', '家庭事务', 'APPROVED', '赵云'),
  (4, 6, '2025-11-18', '2025-11-19', '年假', '短途出行', 'REJECTED', '李雷');

INSERT INTO file_record (id, file_name, stored_path, url, uploader, size, created_at) VALUES
  (1, '入职资料模板.docx', 'uploads/template.docx', '/files/template.docx', 'admin', 10240, CURRENT_TIMESTAMP()),
  (2, '薪资审批表.xlsx', 'uploads/payroll.xlsx', '/files/payroll.xlsx', 'hr01', 20480, CURRENT_TIMESTAMP()),
  (3, '考勤打卡导出.csv', 'uploads/attendance.csv', '/files/attendance.csv', 'ops01', 5120, CURRENT_TIMESTAMP());
