package com.edu.homework.service;

import com.edu.homework.entity.*;
import com.edu.homework.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final CourseMajorRepository courseMajorRepository;
    private final UserRepository userRepository;
    private final MajorRepository majorRepository;

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
    }

    public List<Course> getCoursesByTeacher(Long teacherId) {
        return courseRepository.findByTeacherId(teacherId);
    }

    public List<Course> getCoursesByStudent(Long studentId) {
        User student = userRepository.findById(studentId).orElseThrow();
        return courseRepository.findByMajorId(student.getMajor().getId());
    }

    @Transactional
    public Course createCourse(Course course, Long teacherId, List<Long> majorIds) {
        User teacher = userRepository.findById(teacherId).orElseThrow();
        course.setTeacher(teacher);
        course = courseRepository.save(course);
        for (Long majorId : majorIds) {
            Major major = majorRepository.findById(majorId).orElseThrow();
            CourseMajor cm = new CourseMajor();
            cm.setCourse(course);
            cm.setMajor(major);
            courseMajorRepository.save(cm);
        }
        return course;
    }

    public void deleteCourse(Long id) {
        courseMajorRepository.deleteByCourseId(id);
        courseRepository.deleteById(id);
    }
}
