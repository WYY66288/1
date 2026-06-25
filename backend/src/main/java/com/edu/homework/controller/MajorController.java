package com.edu.homework.controller;

import com.edu.homework.dto.ApiResponse;
import com.edu.homework.entity.Major;
import com.edu.homework.repository.MajorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/majors")
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MajorController {

    private final MajorRepository majorRepository;

    @GetMapping
    public ApiResponse<List<Major>> getAll() {
        return ApiResponse.success(majorRepository.findAll());
    }

    @GetMapping("/department/{deptId}")
    public ApiResponse<List<Major>> getByDepartment(@PathVariable Long deptId) {
        return ApiResponse.success(majorRepository.findByDepartmentId(deptId));
    }
}
