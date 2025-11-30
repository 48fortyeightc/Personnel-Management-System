package com.example.pms.dto;

import lombok.Data;

import java.util.List;

@Data
public class PersonalInfo {
    private Long id;
    private String username;
    private String fullName;
    private String email;
    private String phone;
    private String departmentName;
    private List<String> roles;
}
