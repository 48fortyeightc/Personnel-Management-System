package com.example.pms.service;

import com.example.pms.dto.HomeSummary;
import com.example.pms.dto.PersonalInfo;
import com.example.pms.entity.Department;
import com.example.pms.entity.LeaveRequest;
import com.example.pms.entity.SysRole;
import com.example.pms.entity.SysUser;
import com.example.pms.entity.SysUserRole;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HomeService {

    private final SysUserService userService;
    private final DepartmentService departmentService;
    private final SysUserRoleService userRoleService;
    private final SysRoleService roleService;
    private final EmployeeService employeeService;
    private final LeaveRequestService leaveRequestService;
    private final SalaryService salaryService;
    private final CityService cityService;
    private final SysMenuService menuService;

    public HomeSummary buildSummary(Long userId) {
        HomeSummary summary = new HomeSummary();
        PersonalInfo personalInfo = new PersonalInfo();

        SysUser user = userService.getById(userId);
        if (user != null) {
            personalInfo.setId(user.getId());
            personalInfo.setUsername(user.getUsername());
            personalInfo.setFullName(user.getFullName());
            personalInfo.setEmail(user.getEmail());
            personalInfo.setPhone(user.getPhone());

            Department dept = departmentService.getById(user.getDepartmentId());
            personalInfo.setDepartmentName(dept != null ? dept.getName() : "");

            List<Long> roleIds = userRoleService.lambdaQuery()
                    .eq(SysUserRole::getUserId, userId)
                    .list()
                    .stream()
                    .map(SysUserRole::getRoleId)
                    .collect(Collectors.toList());
            List<String> roleNames = roleIds.isEmpty() ? Collections.emptyList() :
                    roleService.listByIds(roleIds).stream().map(SysRole::getName).collect(Collectors.toList());
            personalInfo.setRoles(roleNames);
        }
        summary.setPersonalInfo(personalInfo);
        summary.setEmployeeCount(employeeService.count());
        summary.setDepartmentCount(departmentService.count());
        summary.setPendingLeaves(leaveRequestService.lambdaQuery().eq(LeaveRequest::getStatus, "PENDING").count());
        summary.setRunningPayrolls(salaryService.count());
        summary.setCityCount(cityService.count());
        summary.setRoleCount(roleService.count());
        summary.setMenuCount(menuService.count());
        return summary;
    }
}
