package com.edu.homework.service;

import com.edu.homework.entity.*;
import com.edu.homework.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;

    @Transactional
    public Submission submitAssignment(Long assignmentId, Long studentId, String content, String attachmentUrl) {
        Assignment assignment = assignmentRepository.findById(assignmentId).orElseThrow();
        User student = userRepository.findById(studentId).orElseThrow();
        Submission submission = new Submission();
        submission.setAssignment(assignment);
        submission.setStudent(student);
        submission.setContent(content);
        submission.setAttachmentUrl(attachmentUrl);
        submission.setSubmitTime(LocalDateTime.now());
        if (assignment.getDeadline() != null && LocalDateTime.now().isAfter(assignment.getDeadline())) {
            submission.setStatus(Submission.Status.LATE);
        } else {
            submission.setStatus(Submission.Status.SUBMITTED);
        }
        return submissionRepository.save(submission);
    }

    public List<Submission> getSubmissionsByAssignment(Long assignmentId) {
        return submissionRepository.findByAssignmentId(assignmentId);
    }

    public List<Submission> getSubmissionsByStudent(Long studentId) {
        return submissionRepository.findByStudentId(studentId);
    }

    @Transactional
    public Submission gradeSubmission(Long submissionId, Integer score, String feedback, Long graderId) {
        Submission submission = submissionRepository.findById(submissionId).orElseThrow();
        User grader = userRepository.findById(graderId).orElseThrow();
        submission.setScore(score);
        submission.setFeedback(feedback);
        submission.setStatus(Submission.Status.GRADED);
        submission.setGradedBy(grader);
        submission.setGradedAt(LocalDateTime.now());
        return submissionRepository.save(submission);
    }

    public Submission getStudentSubmission(Long assignmentId, Long studentId) {
        return submissionRepository.findTopByAssignmentIdAndStudentIdOrderBySubmitTimeDesc(assignmentId, studentId)
                .orElse(null);
    }
}
