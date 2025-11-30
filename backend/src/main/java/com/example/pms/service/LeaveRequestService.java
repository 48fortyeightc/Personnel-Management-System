package com.example.pms.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.pms.entity.LeaveRequest;
import com.example.pms.mapper.LeaveRequestMapper;
import org.springframework.stereotype.Service;

@Service
public class LeaveRequestService extends ServiceImpl<LeaveRequestMapper, LeaveRequest> {
}
