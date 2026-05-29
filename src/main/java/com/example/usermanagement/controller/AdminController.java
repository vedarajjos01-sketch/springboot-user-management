package com.example.usermanagement.controller;

import java.util.List;
import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.web.bind.annotation.*;

import com.example.usermanagement.entity.Role;
import com.example.usermanagement.entity.User;

import com.example.usermanagement.repository.RoleRepository;
import com.example.usermanagement.repository.UserRepository;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

@RestController

@RequestMapping("/admin")

@RequiredArgsConstructor

public class AdminController {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    @GetMapping("/users")

    public List<User> getAllUsers() {

        return userRepository.findAll();
    }

    @PostMapping("/create-user")

    public User createUser(

            @Valid

            @RequestBody User user) {

        if (userRepository.existsByEmail(
                user.getEmail())) {

            throw new RuntimeException(
                    "Email already exists"
            );
        }

        user.setPassword(

                passwordEncoder.encode(
                        user.getPassword()
                )
        );

        Role userRole =

                roleRepository.findByName("USER")

                        .orElseThrow();

        user.setRoles(Set.of(userRole));

        return userRepository.save(user);
    }

    @DeleteMapping("/delete/{id}")

    public String deleteUser(
            @PathVariable Long id) {

        userRepository.deleteById(id);

        return "User deleted successfully";
    }
}
