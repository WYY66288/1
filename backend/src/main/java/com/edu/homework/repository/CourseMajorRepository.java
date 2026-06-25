package com.edu.homework.repository;

import com.edu.homework.entity.CourseMajor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CourseMajorRepository extends JpaRepository<CourseMajor, Long> {
    List<CourseMajor> findByCourseId(Long courseId);
    List<CourseMajor> findByMajorId(Long majorId);
    void deleteByCourseId(Long courseId);
}
