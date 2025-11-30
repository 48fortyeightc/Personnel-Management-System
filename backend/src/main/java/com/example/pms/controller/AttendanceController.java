package com.example.pms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.pms.entity.AttendanceRecord;
import com.example.pms.service.AttendanceRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceRecordService attendanceRecordService;

    @GetMapping
    public List<AttendanceRecord> list(@RequestParam(required = false) Long employeeId) {
        if (employeeId == null) {
            return attendanceRecordService.list();
        }
        return attendanceRecordService.list(new LambdaQueryWrapper<AttendanceRecord>().eq(AttendanceRecord::getEmployeeId, employeeId));
    }

    @PostMapping
    public AttendanceRecord create(@RequestBody AttendanceRecord record) {
        attendanceRecordService.save(record);
        return record;
    }

    @PutMapping("/{id}")
    public AttendanceRecord update(@PathVariable Long id, @RequestBody AttendanceRecord record) {
        record.setId(id);
        attendanceRecordService.updateById(record);
        return record;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        attendanceRecordService.removeById(id);
    }

    @DeleteMapping
    public void deleteBatch(@RequestParam List<Long> ids) {
        attendanceRecordService.removeByIds(ids);
    }
}
