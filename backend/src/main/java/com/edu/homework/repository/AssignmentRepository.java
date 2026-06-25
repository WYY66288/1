package com.edu.homework.repository;

import com.edu.homework.entity.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
    List<Assignment> findByCourseIdOrderByCreatedAtDesc(Long courseId);
    List<Assignment> findByTeacherIdOrderByCreatedAtDesc(Long teacherId);
    List<Assignment> findByCourseIdInOrderByCreatedAtDesc(List<Long> courseIds);
}
