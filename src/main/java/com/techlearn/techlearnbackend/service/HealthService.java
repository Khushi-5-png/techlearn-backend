package com.techlearn.techlearnbackend.service;

import com.techlearn.techlearnbackend.repository.SubjectRepository;
import com.techlearn.techlearnbackend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class HealthService {

    private final UserRepository userRepository;
    private final SubjectRepository subjectRepository;

    public HealthService(UserRepository userRepository, SubjectRepository subjectRepository) {
        this.userRepository = userRepository;
        this.subjectRepository = subjectRepository;
    }

    public Map<String, Object> getHealthStatus() {
        Map<String, Object> status = new LinkedHashMap<>();
        status.put("status", "UP");
        status.put("application", "TechLearn Backend");
        status.put("database", "PostgreSQL Connected");
        status.put("totalUsers", userRepository.count());
        status.put("totalSubjects", subjectRepository.count());
        status.put("timestamp", LocalDateTime.now().toString());
        return status;
    }
}