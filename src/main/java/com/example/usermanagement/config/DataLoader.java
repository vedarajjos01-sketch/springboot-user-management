package com.example.usermanagement.config;

import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.usermanagement.entity.Role;
import com.example.usermanagement.entity.User;

import com.example.usermanagement.repository.RoleRepository;
import com.example.usermanagement.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Configuration

@RequiredArgsConstructor

public class DataLoader
        implements CommandLineRunner {

    private final RoleRepository roleRepository;

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    @Override

    public void run(String... args)
            throws Exception {

        if (roleRepository.count() == 0) {

            Role adminRole =
                    new Role(null, "ADMIN");

            Role managerRole =
                    new Role(null, "MANAGER");

            Role userRole =
                    new Role(null, "USER");

            roleRepository.save(adminRole);
            roleRepository.save(managerRole);
            roleRepository.save(userRole);

            User admin =
                    new User(

                            null,

                            "Admin",

                            "admin@gmail.com",

                            passwordEncoder.encode(
                                    "admin123"
                            ),

                            Set.of(adminRole)
                    );

            User manager =
                    new User(

                            null,

                            "Manager",

                            "manager@gmail.com",

                            passwordEncoder.encode(
                                    "manager123"
                            ),

                            Set.of(managerRole)
                    );

            User user =
                    new User(

                            null,

                            "User",

                            "user@gmail.com",

                            passwordEncoder.encode(
                                    "user123"
                            ),

                            Set.of(userRole)
                    );

            userRepository.save(admin);

            userRepository.save(manager);

            userRepository.save(user);
        }
    }
}
