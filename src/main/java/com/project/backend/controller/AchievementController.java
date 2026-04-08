package com.project.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.project.backend.entity.Achievement;
import com.project.backend.entity.User;
import com.project.backend.repository.AchievementRepository;
import com.project.backend.repository.UserRepository;

import java.util.List;

@RestController
@RequestMapping("/api/achievements")
@CrossOrigin("*")
public class AchievementController {

    @Autowired
    private AchievementRepository achievementRepository;

    @Autowired
    private UserRepository userRepository;

    // ✅ ADD ACHIEVEMENT (FIXED)
    @PostMapping("/add/{userId}")
    public Achievement add(@PathVariable Long userId,
                           @RequestBody Achievement a) {

        // 🔥 SAFE USER FETCH
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        a.setUser(user);

        return achievementRepository.save(a);
    }

    // ✅ GET STUDENT ACHIEVEMENTS
    @GetMapping("/student/{userId}")
    public List<Achievement> student(@PathVariable Long userId) {

        // 🔥 OPTIONAL: CHECK USER EXISTS
        if (!userRepository.existsById(userId)) {
            throw new RuntimeException("User not found with ID: " + userId);
        }

        return achievementRepository.findByUserId(userId);
    }

    // ✅ GET ALL ACHIEVEMENTS
    @GetMapping("/all")
    public List<Achievement> all() {
        return achievementRepository.findAll();
    }

    // ✅ GET BY CLASS
    @GetMapping("/teacher/{userClass}")
    public List<Achievement> teacher(@PathVariable String userClass) {
        return achievementRepository.findByUserUserClass(userClass);
    }
}