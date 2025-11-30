package com.example.pms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.pms.entity.SysRole;
import com.example.pms.entity.SysUser;
import com.example.pms.entity.SysUserRole;
import com.example.pms.service.SysRoleService;
import com.example.pms.service.SysUserRoleService;
import com.example.pms.service.SysUserService;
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

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final SysUserService userService;
    private final SysRoleService roleService;
    private final SysUserRoleService userRoleService;

    @GetMapping
    public List<SysUser> list() {
        return userService.list();
    }

    @PostMapping
    public SysUser create(@RequestBody SysUser user) {
        userService.save(user);
        return user;
    }

    @PutMapping("/{id}")
    public SysUser update(@PathVariable Long id, @RequestBody SysUser user) {
        user.setId(id);
        userService.updateById(user);
        return user;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userService.removeById(id);
    }

    @PostMapping("/{id}/roles")
    public List<SysRole> assignRoles(@PathVariable Long id, @RequestBody List<Long> roleIds) {
        userRoleService.remove(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getUserId, id));
        List<SysUserRole> bindings = new ArrayList<>();
        for (Long roleId : roleIds) {
            SysUserRole ur = new SysUserRole();
            ur.setUserId(id);
            ur.setRoleId(roleId);
            bindings.add(ur);
        }
        userRoleService.saveBatch(bindings);
        return roleService.listByIds(roleIds);
    }
}
