package com.edu.homework.repository;

import com.edu.homework.entity.Announcement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {
    List<Announcement> findByCourseIdOrderByCreatedAtDesc(Long courseId);
    List<Announcement> findAllByOrderByCreatedAtDesc();
}
