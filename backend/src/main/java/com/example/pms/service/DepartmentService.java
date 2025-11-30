package com.example.pms.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.pms.entity.Department;
import com.example.pms.mapper.DepartmentMapper;
import org.springframework.stereotype.Service;

@Service
public class DepartmentService extends ServiceImpl<DepartmentMapper, Department> {
}
