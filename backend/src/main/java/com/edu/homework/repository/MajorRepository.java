package com.edu.homework.repository;

import com.edu.homework.entity.Major;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MajorRepository extends JpaRepository<Major, Long> {
    List<Major> findByDepartmentId(Long departmentId);
}
