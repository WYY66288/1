package com.edu.homework.repository;

import com.edu.homework.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByTeacherId(Long teacherId);
    List<Course> findByDepartmentId(Long departmentId);

    @Query("SELECT c FROM Course c JOIN CourseMajor cm ON c.id = cm.course.id WHERE cm.major.id = :majorId")
    List<Course> findByMajorId(Long majorId);
}
