package com.edu.homework.service;

import com.edu.homework.dto.LoginRequest;
import com.edu.homework.dto.LoginResponse;
import com.edu.homework.entity.User;
import com.edu.homework.repository.UserRepository;
import com.edu.homework.security.JwtProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;

    public LoginResponse login(LoginRequest req) {
        User user = userRepository.findByUsername(req.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        if (!user.getEnabled()) {
            throw new RuntimeException("Account disabled");
        }
        String token = jwtProvider.generateToken(user.getId(), user.getUsername(), user.getRole().name());
        LoginResponse resp = new LoginResponse();
        resp.setToken(token);
        resp.setUserId(user.getId());
        resp.setUsername(user.getUsername());
        resp.setRealName(user.getRealName());
        resp.setRole(user.getRole().name());
        if (user.getMajor() != null) {
            resp.setMajorId(user.getMajor().getId());
            resp.setMajorName(user.getMajor().getName());
        }
        if (user.getDepartment() != null) {
            resp.setDepartmentId(user.getDepartment().getId());
            resp.setDepartmentName(user.getDepartment().getName());
        }
        return resp;
    }
}
