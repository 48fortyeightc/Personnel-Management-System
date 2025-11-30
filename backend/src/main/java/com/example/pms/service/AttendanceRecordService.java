package com.example.pms.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.pms.entity.AttendanceRecord;
import com.example.pms.mapper.AttendanceRecordMapper;
import org.springframework.stereotype.Service;

@Service
public class AttendanceRecordService extends ServiceImpl<AttendanceRecordMapper, AttendanceRecord> {
}
