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

    @PostMapping("/add/{userId}")
    public Achievement add(@PathVariable Long userId,
                           @RequestBody Achievement a) {

        User user = userRepository.findById(userId).orElseThrow();
        a.setUser(user);

        return achievementRepository.save(a);
    }

    @GetMapping("/student/{userId}")
    public List<Achievement> student(@PathVariable Long userId) {
        return achievementRepository.findByUserId(userId);
    }

    @GetMapping("/all")
    public List<Achievement> all() {
        return achievementRepository.findAll();
    }
}