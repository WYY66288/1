package com.edu.homework.service;

import com.edu.homework.entity.*;
import com.edu.homework.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;
    private final CourseMajorRepository courseMajorRepository;

    public List<Assignment> getAssignmentsByCourse(Long courseId) {
        return assignmentRepository.findByCourseIdOrderByCreatedAtDesc(courseId);
    }

    public List<Assignment> getAssignmentsByTeacher(Long teacherId) {
        return assignmentRepository.findByTeacherIdOrderByCreatedAtDesc(teacherId);
    }

    public List<Assignment> getAssignmentsForStudent(Long studentId) {
        User student = userRepository.findById(studentId).orElseThrow();
        if (student.getMajor() == null) return List.of();
        List<CourseMajor> links = courseMajorRepository.findByMajorId(student.getMajor().getId());
        List<Long> courseIds = links.stream().map(cm -> cm.getCourse().getId()).toList();
        return assignmentRepository.findByCourseIdInOrderByCreatedAtDesc(courseIds);
    }

    public Assignment getAssignmentById(Long id) {
        return assignmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Assignment not found"));
    }

    public Assignment createAssignment(Assignment assignment, Long courseId, Long teacherId) {
        Course course = courseRepository.findById(courseId).orElseThrow();
        User teacher = userRepository.findById(teacherId).orElseThrow();
        assignment.setCourse(course);
        assignment.setTeacher(teacher);
        return assignmentRepository.save(assignment);
    }

    public Assignment updateAssignment(Long id, Assignment update) {
        Assignment assignment = getAssignmentById(id);
        if (update.getTitle() != null) assignment.setTitle(update.getTitle());
        if (update.getDescription() != null) assignment.setDescription(update.getDescription());
        if (update.getDeadline() != null) assignment.setDeadline(update.getDeadline());
        if (update.getMaxScore() != null) assignment.setMaxScore(update.getMaxScore());
        if (update.getAttachmentUrl() != null) assignment.setAttachmentUrl(update.getAttachmentUrl());
        return assignmentRepository.save(assignment);
    }

    public void deleteAssignment(Long id) {
        assignmentRepository.deleteById(id);
    }
}
