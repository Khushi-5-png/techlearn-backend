package com.techlearn.techlearnbackend.service;

import com.techlearn.techlearnbackend.config.PasswordHasher;
import com.techlearn.techlearnbackend.dto.AuthResponse;
import com.techlearn.techlearnbackend.dto.LoginRequest;
import com.techlearn.techlearnbackend.dto.RegisterRequest;
import com.techlearn.techlearnbackend.entity.Role;
import com.techlearn.techlearnbackend.entity.User;
import com.techlearn.techlearnbackend.exception.BadRequestException;
import com.techlearn.techlearnbackend.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;

    public AuthService(UserRepository userRepository, PasswordHasher passwordHasher) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
    }

    public AuthResponse registerStudent(RegisterRequest request) {
        String email = request.getEmail().trim().toLowerCase();

        if (userRepository.existsByEmail(email)) {
            throw new BadRequestException("An account with this email already exists");
        }

        String hashedPassword = passwordHasher.hash(request.getPassword());
        User student = new User(
                request.getFullName().trim(),
                email,
                hashedPassword,
                Role.STUDENT
        );

        User savedStudent = userRepository.save(student);

        return new AuthResponse(
                savedStudent.getId(),
                savedStudent.getFullName(),
                savedStudent.getEmail(),
                savedStudent.getRole(),
                "Registration successful"
        );
    }

    public AuthResponse login(LoginRequest request) {
        String email = request.getEmail().trim().toLowerCase();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new BadRequestException("Invalid email or password"));

        if (!passwordHasher.matches(request.getPassword(), user.getPassword())) {
            throw new BadRequestException("Invalid email or password");
        }

        return new AuthResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole(),
                "Login successful"
        );
    }
}