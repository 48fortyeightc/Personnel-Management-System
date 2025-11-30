package com.example.pms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.pms.entity.Benefit;
import com.example.pms.service.BenefitService;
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
@RequestMapping("/api/benefits")
@RequiredArgsConstructor
public class BenefitController {

    private final BenefitService benefitService;

    @GetMapping
    public List<Benefit> list(@RequestParam(required = false) Long employeeId) {
        if (employeeId == null) {
            return benefitService.list();
        }
        return benefitService.list(new LambdaQueryWrapper<Benefit>().eq(Benefit::getEmployeeId, employeeId));
    }

    @PostMapping
    public Benefit create(@RequestBody Benefit benefit) {
        benefitService.save(benefit);
        return benefit;
    }

    @PutMapping("/{id}")
    public Benefit update(@PathVariable Long id, @RequestBody Benefit benefit) {
        benefit.setId(id);
        benefitService.updateById(benefit);
        return benefit;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        benefitService.removeById(id);
    }

    @DeleteMapping
    public void deleteBatch(@RequestParam List<Long> ids) {
        benefitService.removeByIds(ids);
    }
}
