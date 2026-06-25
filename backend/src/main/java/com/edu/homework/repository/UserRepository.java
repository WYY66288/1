package com.edu.homework.repository;

import com.edu.homework.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    List<User> findByRole(String role);
    List<User> findByMajorId(Long majorId);
    List<User> findByDepartmentId(Long departmentId);
    List<User> findByRoleAndMajorId(String role, Long majorId);
    boolean existsByUsername(String username);
}
