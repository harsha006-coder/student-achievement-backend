package com.project.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.project.backend.entity.User;
import com.project.backend.repository.UserRepository;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userRepository.save(user);
    }

    @PostMapping("/login")
    public User login(@RequestBody User user) {
        Optional<User> u = userRepository.findByEmail(user.getEmail());

        if (u.isPresent() && u.get().getPassword().equals(user.getPassword())) {
            return u.get();
        } else {
            throw new RuntimeException("Invalid login");
        }
    }
}