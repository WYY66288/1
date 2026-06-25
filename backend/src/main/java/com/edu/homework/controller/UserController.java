package com.edu.homework.controller;

import com.edu.homework.dto.ApiResponse;
import com.edu.homework.entity.User;
import com.edu.homework.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ApiResponse<User> getCurrentUser(Authentication auth) {
        Long userId = (Long) auth.getPrincipal();
        return ApiResponse.success(userService.getUserById(userId));
    }

    @GetMapping("/{id}")
    public ApiResponse<User> getById(@PathVariable Long id) {
        return ApiResponse.success(userService.getUserById(id));
    }

    @GetMapping
    public ApiResponse<List<User>> getAll() {
        return ApiResponse.success(userService.getAllUsers());
    }

    @GetMapping("/students/major/{majorId}")
    public ApiResponse<List<User>> getStudentsByMajor(@PathVariable Long majorId) {
        return ApiResponse.success(userService.getStudentsByMajor(majorId));
    }
}
