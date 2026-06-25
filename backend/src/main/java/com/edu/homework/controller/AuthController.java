package com.edu.homework.controller;

import com.edu.homework.dto.ApiResponse;
import com.edu.homework.dto.LoginRequest;
import com.edu.homework.dto.LoginResponse;
import com.edu.homework.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest req) {
        try {
            return ApiResponse.success(authService.login(req));
        } catch (RuntimeException e) {
            return ApiResponse.error(401, e.getMessage());
        }
    }
}
