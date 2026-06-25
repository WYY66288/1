package com.edu.homework.dto;

import lombok.Data;

@Data
public class LoginResponse {
    private String token;
    private Long userId;
    private String username;
    private String realName;
    private String role;
    private Long majorId;
    private String majorName;
    private Long departmentId;
    private String departmentName;
}
