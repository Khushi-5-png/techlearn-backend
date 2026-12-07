package com.techlearn.techlearnbackend.controller;

import com.techlearn.techlearnbackend.dto.QuizAttemptResponse;
import com.techlearn.techlearnbackend.dto.StudentProgressResponse;
import com.techlearn.techlearnbackend.service.ProgressService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProgressController {

    private final ProgressService progressService;

    public ProgressController(ProgressService progressService) {
        this.progressService = progressService;
    }

    @GetMapping("/students/{studentId}/history")
    public ResponseEntity<List<QuizAttemptResponse>> getStudentHistory(@PathVariable Long studentId) {
        return ResponseEntity.ok(progressService.getStudentHistory(studentId));
    }

    @GetMapping("/students/{studentId}/progress")
    public ResponseEntity<StudentProgressResponse> getStudentProgress(@PathVariable Long studentId) {
        return ResponseEntity.ok(progressService.getStudentProgress(studentId));
    }

    @GetMapping("/admin/performance")
    public ResponseEntity<List<QuizAttemptResponse>> getAllPerformance() {
        return ResponseEntity.ok(progressService.getAllAttemptsForAdmin());
    }
}