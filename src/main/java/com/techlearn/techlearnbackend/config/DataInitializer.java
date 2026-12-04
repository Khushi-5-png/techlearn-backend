package com.techlearn.techlearnbackend.config;

import com.techlearn.techlearnbackend.entity.Role;
import com.techlearn.techlearnbackend.entity.User;
import com.techlearn.techlearnbackend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;

    public DataInitializer(UserRepository userRepository, PasswordHasher passwordHasher) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
    }

    @Override
    public void run(String... args) {
        String adminEmail = "admin@techlearn.com";
        if (!userRepository.existsByEmail(adminEmail)) {
            User admin = new User(
                    "TechLearn Admin",
                    adminEmail,
                    passwordHasher.hash("admin123"),
                    Role.ADMIN
            );
            userRepository.save(admin);
        }
    }
}