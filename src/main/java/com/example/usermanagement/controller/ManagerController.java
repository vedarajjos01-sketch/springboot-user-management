package com.example.usermanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.usermanagement.entity.User;
import com.example.usermanagement.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RestController

@RequestMapping("/manager")

@RequiredArgsConstructor

public class ManagerController {

    private final UserRepository userRepository;

    @GetMapping("/users")

    public List<User> getUsers() {

        return userRepository.findAll();
    }
}
