package com.project.backend.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.project.backend.entity.Achievement;

public interface AchievementRepository extends JpaRepository<Achievement, Long> {
    List<Achievement> findByUserId(Long userId);
}