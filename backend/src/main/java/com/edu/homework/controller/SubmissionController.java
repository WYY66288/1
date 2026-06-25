package com.edu.homework.controller;

import com.edu.homework.dto.ApiResponse;
import com.edu.homework.entity.Submission;
import com.edu.homework.service.SubmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SubmissionController {

    private final SubmissionService submissionService;

    @PostMapping
    @Transactional
    public ApiResponse<Submission> submit(@RequestBody Map<String, Object> body, Authentication auth) {
        Long studentId = (Long) auth.getPrincipal();
        Long assignmentId = Long.valueOf(body.get("assignmentId").toString());
        String content = (String) body.get("content");
        String attachmentUrl = (String) body.get("attachmentUrl");
        return ApiResponse.success(submissionService.submitAssignment(assignmentId, studentId, content, attachmentUrl));
    }

    @GetMapping("/student")
    public ApiResponse<List<Submission>> getMySubmissions(Authentication auth) {
        Long studentId = (Long) auth.getPrincipal();
        return ApiResponse.success(submissionService.getSubmissionsByStudent(studentId));
    }

    @PutMapping("/{id}/grade")
    @Transactional
    public ApiResponse<Submission> grade(@PathVariable Long id, @RequestBody Map<String, Object> body,
                                         Authentication auth) {
        Long graderId = (Long) auth.getPrincipal();
        Integer score = (Integer) body.get("score");
        String feedback = (String) body.get("feedback");
        return ApiResponse.success(submissionService.gradeSubmission(id, score, feedback, graderId));
    }
}
