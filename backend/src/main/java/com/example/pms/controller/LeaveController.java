package com.example.pms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.pms.entity.LeaveRequest;
import com.example.pms.service.LeaveRequestService;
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
@RequestMapping("/api/leaves")
@RequiredArgsConstructor
public class LeaveController {

    private final LeaveRequestService leaveRequestService;

    @GetMapping
    public List<LeaveRequest> list(@RequestParam(required = false) String status) {
        if (status == null || status.isEmpty()) {
            return leaveRequestService.list();
        }
        return leaveRequestService.list(new LambdaQueryWrapper<LeaveRequest>().eq(LeaveRequest::getStatus, status));
    }

    @PostMapping
    public LeaveRequest create(@RequestBody LeaveRequest request) {
        request.setStatus("PENDING");
        leaveRequestService.save(request);
        return request;
    }

    @PutMapping("/{id}")
    public LeaveRequest update(@PathVariable Long id, @RequestBody LeaveRequest request) {
        request.setId(id);
        leaveRequestService.updateById(request);
        return request;
    }

    @PostMapping("/{id}/approve")
    public LeaveRequest approve(@PathVariable Long id,
                                @RequestParam String status,
                                @RequestParam(required = false, defaultValue = "Manager") String approver) {
        LeaveRequest existing = leaveRequestService.getById(id);
        if (existing != null) {
            existing.setStatus(status);
            existing.setApprover(approver);
            leaveRequestService.updateById(existing);
        }
        return existing;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        leaveRequestService.removeById(id);
    }

    @DeleteMapping
    public void deleteBatch(@RequestParam List<Long> ids) {
        leaveRequestService.removeByIds(ids);
    }
}
