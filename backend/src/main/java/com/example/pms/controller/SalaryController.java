package com.example.pms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.pms.entity.Salary;
import com.example.pms.service.SalaryService;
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

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/salaries")
@RequiredArgsConstructor
public class SalaryController {

    private final SalaryService salaryService;

    @GetMapping
    public List<Salary> list(@RequestParam(required = false) Long employeeId) {
        if (employeeId == null) {
            return salaryService.list();
        }
        return salaryService.list(new LambdaQueryWrapper<Salary>().eq(Salary::getEmployeeId, employeeId));
    }

    @PostMapping
    public Salary create(@RequestBody Salary salary) {
        salary.setNetPay(calculateNetPay(salary));
        salaryService.save(salary);
        return salary;
    }

    @PutMapping("/{id}")
    public Salary update(@PathVariable Long id, @RequestBody Salary salary) {
        salary.setId(id);
        salary.setNetPay(calculateNetPay(salary));
        salaryService.updateById(salary);
        return salary;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        salaryService.removeById(id);
    }

    @DeleteMapping
    public void deleteBatch(@RequestParam List<Long> ids) {
        salaryService.removeByIds(ids);
    }

    private BigDecimal calculateNetPay(Salary salary) {
        BigDecimal base = salary.getBaseSalary() != null ? salary.getBaseSalary() : BigDecimal.ZERO;
        BigDecimal bonus = salary.getBonus() != null ? salary.getBonus() : BigDecimal.ZERO;
        BigDecimal deductions = salary.getDeductions() != null ? salary.getDeductions() : BigDecimal.ZERO;
        return base.add(bonus).subtract(deductions);
    }
}
