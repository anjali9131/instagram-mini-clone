package com.instagram.controller;

import com.instagram.entity.User;
import com.instagram.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/follow")
public class FollowController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/{id}")
    public String followUser(@PathVariable Long id) {
        return "Followed user " + id;
    }
}
