# Personnel Management System

<div align="center">

[![Java](https://img.shields.io/badge/Java-17+-ED8936?logo=java)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-6DB33F?logo=springboot)](https://spring.io/projects/spring-boot)
[![Vue](https://img.shields.io/badge/Vue-3-35495E?logo=vue.js)](https://vuejs.org/)
[![MySQL](https://img.shields.io/badge/MySQL-8+-00758F?logo=mysql)](https://www.mysql.com/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](./LICENSE)

A full-stack Human Resources Management System built with Java Spring Boot 3, Vue 3, and MySQL.

**[English](#english) | [中文](#中文)**

</div>

---

## English

### Overview

Personnel Management System is a comprehensive B/S (Browser/Server) HR management platform featuring employee information, salary management, attendance tracking, leave management, role-based access control, and file uploads.

### Tech Stack

- **Backend**: Java 17, Spring Boot 3, MyBatis-Plus, MySQL 8 / H2
- **Frontend**: Vue 3, Vite, Axios
- **Database**: MySQL 8 or H2 (in-memory demo mode)
- **Build**: Maven 3.9+, npm 18+

### Screenshots

![Login Page](img/1.png)
![Dashboard](img/2.png)
![Salary Management](img/3.png)
![System Management](img/4.png)
![Attendance Management](img/5.png)

### Quick Start

#### Prerequisites

- JDK 17 or higher
- Maven 3.9 or higher
- Node.js 18+ (tested with v20)
- MySQL 8 (optional - H2 in-memory database for demo)

#### Backend Setup

```bash
cd backend

# Run with in-memory H2 (demo mode)
mvn spring-boot:run

# Or run with MySQL
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

**MySQL Configuration** (`backend/src/main/resources/application-mysql.yml`):
- Default credentials: `root` / `123123`
- Database: `pms` (auto-created on first run)
- URL: `jdbc:mysql://localhost:3306/pms`

To initialize database:
```bash
# Windows
.\init-db.bat

# Linux/macOS
bash init-db.sh
```

#### Frontend Setup

```bash
cd frontend
npm install
npm run dev -- --host

# Access at http://localhost:5173/
```

**API Base URL**: `http://localhost:8080/api`

Production build:
```bash
npm run build  # Output in frontend/dist/
```

### Features

- **Authentication**: Login page with local validation
- **Dashboard**: Personal information and statistics cards
- **Role Management**: Create, edit, delete roles; export to CSV
- **Salary Management**: Base salary, bonuses, deductions, net salary
- **Benefits**: Social insurance, provident fund, covered cities
- **System Management**: Departments, employees, file uploads
- **Attendance**: Attendance records, leave request approvals
- **UI/UX**: Input validation labels, select placeholders, success/error notifications

### Database Schema

Automatically initialized with:
- Database schema: `backend/src/main/resources/schema.sql`
- Sample data: `backend/src/main/resources/data.sql`

Sample data includes:
- Multiple departments and cities
- Employee records with sample data
- Salary and benefits information
- Attendance records
- Leave requests
- File upload records

### Project Structure

```
PersonnelManagementSystem/
├── backend/                    # Spring Boot backend
│   ├── src/main/java/com/example/pms/
│   │   ├── controller/        # REST Controllers
│   │   ├── service/           # Business logic
│   │   ├── mapper/            # MyBatis mappers
│   │   ├── entity/            # Database entities
│   │   ├── dto/               # Data transfer objects
│   │   └── config/            # Spring configurations
│   ├── pom.xml               # Maven dependencies
│   └── mvnw                  # Maven wrapper
├── frontend/                   # Vue 3 frontend
│   ├── src/
│   │   ├── components/       # Vue components
│   │   ├── App.vue           # Main app component
│   │   └── main.js           # Entry point
│   ├── package.json          # npm dependencies
│   └── vite.config.js        # Vite configuration
├── schema.sql                # Database schema
└── data.sql                  # Sample data
```

### Environment Variables

For custom database configuration:

**Windows PowerShell:**
```powershell
$env:SPRING_DATASOURCE_URL="jdbc:mysql://localhost:3306/pms"
$env:SPRING_DATASOURCE_USERNAME="root"
$env:SPRING_DATASOURCE_PASSWORD="123123"
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

**Linux/macOS:**
```bash
export SPRING_DATASOURCE_URL="jdbc:mysql://localhost:3306/pms"
export SPRING_DATASOURCE_USERNAME="root"
export SPRING_DATASOURCE_PASSWORD="123123"
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

### License

This project is licensed under the MIT License - see the [LICENSE](./LICENSE) file for details.

### Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

---

## 中文

### 项目概述

人事管理系统是一个功能完整的全栈HR管理平台，提供员工信息管理、薪资管理、考勤管理、请假审批、权限控制和文件上传等功能。

### 技术栈

- **后端**: Java 17, Spring Boot 3, MyBatis-Plus, MySQL 8 / H2
- **前端**: Vue 3, Vite, Axios
- **数据库**: MySQL 8 或 H2（内存演示模式）
- **构建工具**: Maven 3.9+, npm 18+

### 界面截图

![登录页面](img/1.png)
![仪表板](img/2.png)
![薪资管理](img/3.png)
![系统管理](img/4.png)
![考勤管理](img/5.png)

### 快速开始

#### 系统要求

- JDK 17 及以上
- Maven 3.9 及以上
- Node.js 18+ （已验证 v20）
- MySQL 8（可选 - 可使用H2内存数据库演示）

#### 后端启动

```bash
cd backend

# 使用 H2 内存数据库（演示模式）
mvn spring-boot:run

# 或使用 MySQL
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

**MySQL配置** (`backend/src/main/resources/application-mysql.yml`)：
- 默认账号：`root`
- 默认密码：`123123`
- 数据库：`pms`（首次运行自动创建）
- URL: `jdbc:mysql://localhost:3306/pms`

初始化数据库：
```bash
# Windows
.\init-db.bat

# Linux/macOS
bash init-db.sh
```

#### 前端启动

```bash
cd frontend
npm install
npm run dev -- --host

# 浏览器访问 http://localhost:5173/
```

**API基址**: `http://localhost:8080/api`

生产环境构建：
```bash
npm run build  # 输出到 frontend/dist/
```

### 功能特性

- **用户认证**: 登录页面，本地校验
- **仪表板**: 个人信息和统计卡片展示
- **角色管理**: 角色的增删改查，支持导出为CSV
- **薪资管理**: 基本工资、奖金、扣减、实发工资
- **福利管理**: 社会保险、公积金、参保城市
- **系统管理**: 部门管理、员工管理、文件上传
- **考勤管理**: 考勤记录、请假审批
- **用户体验**: 输入标签、选择框默认提示、操作反馈提示

### 数据库架构

首次运行时自动初始化：
- 数据库表结构: `backend/src/main/resources/schema.sql`
- 示例数据: `backend/src/main/resources/data.sql`

包含的示例数据：
- 多个部门和城市
- 员工信息记录
- 薪资和福利数据
- 考勤记录
- 请假申请
- 文件上传记录

### 项目结构

```
PersonnelManagementSystem/
├── backend/                    # Spring Boot 后端
│   ├── src/main/java/com/example/pms/
│   │   ├── controller/        # REST 控制器
│   │   ├── service/           # 业务逻辑层
│   │   ├── mapper/            # MyBatis 映射器
│   │   ├── entity/            # 数据库实体
│   │   ├── dto/               # 数据传输对象
│   │   └── config/            # Spring 配置
│   ├── pom.xml               # Maven 依赖配置
│   └── mvnw                  # Maven 包装器
├── frontend/                   # Vue 3 前端
│   ├── src/
│   │   ├── components/       # Vue 组件
│   │   ├── App.vue           # 主应用组件
│   │   └── main.js           # 入口文件
│   ├── package.json          # npm 依赖配置
│   └── vite.config.js        # Vite 配置文件
├── schema.sql                # 数据库架构
└── data.sql                  # 示例数据
```

### 环境变量配置

自定义数据库配置：

**Windows PowerShell:**
```powershell
$env:SPRING_DATASOURCE_URL="jdbc:mysql://localhost:3306/pms"
$env:SPRING_DATASOURCE_USERNAME="root"
$env:SPRING_DATASOURCE_PASSWORD="123123"
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

**Linux/macOS:**
```bash
export SPRING_DATASOURCE_URL="jdbc:mysql://localhost:3306/pms"
export SPRING_DATASOURCE_USERNAME="root"
export SPRING_DATASOURCE_PASSWORD="123123"
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

### 许可证

本项目采用 MIT 许可证 - 详见 [LICENSE](./LICENSE) 文件

### 贡献指南

欢迎提交 Pull Request！如有建议和改进意见，请提交 Issue。
