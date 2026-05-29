package com.example.usermanagement.controller;

import org.springframework.security.core.Authentication;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.usermanagement.entity.User;
import com.example.usermanagement.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RestController

@RequestMapping("/user")

@RequiredArgsConstructor

public class UserController {

    private final UserRepository userRepository;

    @GetMapping("/profile")

    public User profile(
            Authentication authentication) {

        String email =
                authentication.getName();

        return userRepository.findByEmail(email)

                .orElseThrow();
    }
}
