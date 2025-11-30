package com.example.pms.controller;

import com.example.pms.entity.City;
import com.example.pms.service.CityService;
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
@RequestMapping("/api/cities")
@RequiredArgsConstructor
public class CityController {

    private final CityService cityService;

    @GetMapping
    public List<City> list() {
        return cityService.list();
    }

    @PostMapping
    public City create(@RequestBody City city) {
        cityService.save(city);
        return city;
    }

    @PutMapping("/{id}")
    public City update(@PathVariable Long id, @RequestBody City city) {
        city.setId(id);
        cityService.updateById(city);
        return city;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        cityService.removeById(id);
    }

    @DeleteMapping
    public void deleteBatch(@RequestParam List<Long> ids) {
        cityService.removeByIds(ids);
    }
}
