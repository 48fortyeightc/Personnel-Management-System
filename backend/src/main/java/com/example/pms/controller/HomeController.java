package com.example.pms.controller;

import com.example.pms.dto.HomeSummary;
import com.example.pms.service.HomeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/home")
@RequiredArgsConstructor
public class HomeController {

    private final HomeService homeService;

    @GetMapping
    public HomeSummary loadHome(@RequestParam(defaultValue = "1") Long userId) {
        return homeService.buildSummary(userId);
    }
}
