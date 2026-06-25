package com.edu.homework.controller;

import com.edu.homework.dto.ApiResponse;
import com.edu.homework.entity.Course;
import com.edu.homework.entity.Department;
import com.edu.homework.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CourseController {

    private final CourseService courseService;

    @GetMapping
    public ApiResponse<List<Course>> getAllCourses(Authentication auth) {
        return ApiResponse.success(courseService.getAllCourses());
    }

    @GetMapping("/{id}")
    public ApiResponse<Course> getById(@PathVariable Long id) {
        return ApiResponse.success(courseService.getCourseById(id));
    }

    @GetMapping("/teacher")
    public ApiResponse<List<Course>> getMyCourses(Authentication auth) {
        Long teacherId = (Long) auth.getPrincipal();
        return ApiResponse.success(courseService.getCoursesByTeacher(teacherId));
    }

    @GetMapping("/student")
    public ApiResponse<List<Course>> getStudentCourses(Authentication auth) {
        Long studentId = (Long) auth.getPrincipal();
        return ApiResponse.success(courseService.getCoursesByStudent(studentId));
    }

    @PostMapping
    @Transactional
    public ApiResponse<Course> create(@RequestBody Map<String, Object> body, Authentication auth) {
        Long teacherId = (Long) auth.getPrincipal();
        Course course = new Course();
        course.setName((String) body.get("name"));
        course.setCode((String) body.get("code"));
        course.setSemester((String) body.get("semester"));
        course.setDescription((String) body.get("description"));
        @SuppressWarnings("unchecked")
        List<Long> majorIds = ((List<Integer>) body.get("majorIds")).stream()
                .map(Long::valueOf).toList();
        Long departmentId = Long.valueOf(body.get("departmentId").toString());
        Department dept = new Department();
        dept.setId(departmentId);
        course.setDepartment(dept);
        return ApiResponse.success(courseService.createCourse(course, teacherId, majorIds));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ApiResponse<Void> delete(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ApiResponse.success(null);
    }
}
