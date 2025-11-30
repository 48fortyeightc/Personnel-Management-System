package com.example.pms.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.pms.entity.City;
import com.example.pms.mapper.CityMapper;
import org.springframework.stereotype.Service;

@Service
public class CityService extends ServiceImpl<CityMapper, City> {
}
