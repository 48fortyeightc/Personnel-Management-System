package com.example.pms.controller;

import com.example.pms.entity.Department;
import com.example.pms.service.DepartmentService;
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
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @GetMapping
    public List<Department> list() {
        return departmentService.list();
    }

    @PostMapping
    public Department create(@RequestBody Department department) {
        departmentService.save(department);
        return department;
    }

    @PutMapping("/{id}")
    public Department update(@PathVariable Long id, @RequestBody Department department) {
        department.setId(id);
        departmentService.updateById(department);
        return department;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        departmentService.removeById(id);
    }

    @DeleteMapping
    public void deleteBatch(@RequestParam List<Long> ids) {
        departmentService.removeByIds(ids);
    }
}
