package com.example.pms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pms.entity.Employee;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface EmployeeMapper extends BaseMapper<Employee> {
}
