package com.mt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.mt.entity.User;
import com.mt.repository.UserRepository;

@RestController
//@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    @Autowired
    private UserRepository userRepo;

    // Register
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        user.setRole("USER");
        return userRepo.save(user);
    }

    // Login
    @PostMapping("/login")
    public User login(@RequestBody User user) {
        User dbUser = userRepo.findByEmail(user.getEmail());
        if (dbUser != null && dbUser.getPassword().equals(user.getPassword())) {
            return dbUser;
        }
        return null;
    }
}

