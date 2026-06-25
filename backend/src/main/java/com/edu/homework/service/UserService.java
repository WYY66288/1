package com.edu.homework.service;

import com.edu.homework.entity.Role;
import com.edu.homework.entity.User;
import com.edu.homework.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<User> getStudentsByMajor(Long majorId) {
        return userRepository.findByRoleAndMajorId("STUDENT", majorId);
    }

    public List<User> getTeachersByDepartment(Long departmentId) {
        return userRepository.findByDepartmentId(departmentId).stream()
                .filter(u -> u.getRole() == Role.TEACHER)
                .toList();
    }
}
