package com.edu.homework.controller;

import com.edu.homework.dto.ApiResponse;
import com.edu.homework.entity.Announcement;
import com.edu.homework.entity.Course;
import com.edu.homework.entity.User;
import com.edu.homework.repository.AnnouncementRepository;
import com.edu.homework.repository.CourseRepository;
import com.edu.homework.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/announcements")
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AnnouncementController {

    private final AnnouncementRepository announcementRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    @GetMapping
    public ApiResponse<List<Announcement>> getAll() {
        return ApiResponse.success(announcementRepository.findAllByOrderByCreatedAtDesc());
    }

    @GetMapping("/course/{courseId}")
    public ApiResponse<List<Announcement>> getByCourse(@PathVariable Long courseId) {
        return ApiResponse.success(announcementRepository.findByCourseIdOrderByCreatedAtDesc(courseId));
    }

    @PostMapping
    @Transactional
    public ApiResponse<Announcement> create(@RequestBody Map<String, Object> body, Authentication auth) {
        Long teacherId = (Long) auth.getPrincipal();
        User teacher = userRepository.findById(teacherId).orElseThrow();
        Announcement ann = new Announcement();
        ann.setTitle((String) body.get("title"));
        ann.setContent((String) body.get("content"));
        ann.setTeacher(teacher);
        if (body.get("courseId") != null) {
            Course course = courseRepository.findById(Long.valueOf(body.get("courseId").toString())).orElseThrow();
            ann.setCourse(course);
        }
        return ApiResponse.success(announcementRepository.save(ann));
    }
}
