package com.edu.homework.controller;

import com.edu.homework.dto.ApiResponse;
import com.edu.homework.entity.Department;
import com.edu.homework.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DepartmentController {

    private final DepartmentRepository departmentRepository;

    @GetMapping
    public ApiResponse<List<Department>> getAll() {
        return ApiResponse.success(departmentRepository.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<Department> getById(@PathVariable Long id) {
        return ApiResponse.success(departmentRepository.findById(id).orElseThrow());
    }
}
