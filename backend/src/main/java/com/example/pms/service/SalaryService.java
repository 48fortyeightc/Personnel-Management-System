package com.example.pms.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.pms.entity.Salary;
import com.example.pms.mapper.SalaryMapper;
import org.springframework.stereotype.Service;

@Service
public class SalaryService extends ServiceImpl<SalaryMapper, Salary> {
}
