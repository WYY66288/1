package com.edu.homework.controller;

import com.edu.homework.dto.ApiResponse;
import com.edu.homework.entity.Assignment;
import com.edu.homework.entity.Submission;
import com.edu.homework.service.AssignmentService;
import com.edu.homework.service.SubmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AssignmentController {

    private final AssignmentService assignmentService;
    private final SubmissionService submissionService;

    @GetMapping("/course/{courseId}")
    public ApiResponse<List<Assignment>> getByCourse(@PathVariable Long courseId) {
        return ApiResponse.success(assignmentService.getAssignmentsByCourse(courseId));
    }

    @GetMapping("/{id}")
    public ApiResponse<Assignment> getById(@PathVariable Long id) {
        return ApiResponse.success(assignmentService.getAssignmentById(id));
    }

    @GetMapping("/teacher")
    public ApiResponse<List<Assignment>> getMyAssignments(Authentication auth) {
        Long teacherId = (Long) auth.getPrincipal();
        return ApiResponse.success(assignmentService.getAssignmentsByTeacher(teacherId));
    }

    @GetMapping("/student")
    public ApiResponse<List<Assignment>> getStudentAssignments(Authentication auth) {
        Long studentId = (Long) auth.getPrincipal();
        return ApiResponse.success(assignmentService.getAssignmentsForStudent(studentId));
    }

    @PostMapping
    @Transactional
    public ApiResponse<Assignment> create(@RequestBody Map<String, Object> body, Authentication auth) {
        Long teacherId = (Long) auth.getPrincipal();
        Assignment assignment = new Assignment();
        assignment.setTitle((String) body.get("title"));
        assignment.setDescription((String) body.get("description"));
        if (body.get("deadline") != null) {
            assignment.setDeadline(LocalDateTime.parse((String) body.get("deadline")));
        }
        if (body.get("maxScore") != null) {
            assignment.setMaxScore((Integer) body.get("maxScore"));
        }
        Long courseId = Long.valueOf(body.get("courseId").toString());
        return ApiResponse.success(assignmentService.createAssignment(assignment, courseId, teacherId));
    }

    @PutMapping("/{id}")
    @Transactional
    public ApiResponse<Assignment> update(@PathVariable Long id, @RequestBody Assignment assignment) {
        return ApiResponse.success(assignmentService.updateAssignment(id, assignment));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ApiResponse<Void> delete(@PathVariable Long id) {
        assignmentService.deleteAssignment(id);
        return ApiResponse.success(null);
    }

    @GetMapping("/{id}/submissions")
    public ApiResponse<List<Submission>> getSubmissions(@PathVariable Long id) {
        return ApiResponse.success(submissionService.getSubmissionsByAssignment(id));
    }

    @GetMapping("/{id}/my-submission")
    public ApiResponse<Submission> getMySubmission(@PathVariable Long id, Authentication auth) {
        Long studentId = (Long) auth.getPrincipal();
        Submission sub = submissionService.getStudentSubmission(id, studentId);
        return ApiResponse.success(sub);
    }
}
