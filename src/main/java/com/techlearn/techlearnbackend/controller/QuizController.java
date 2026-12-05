package com.techlearn.techlearnbackend.controller;

import com.techlearn.techlearnbackend.dto.QuizResultResponse;
import com.techlearn.techlearnbackend.dto.QuizSubmitRequest;
import com.techlearn.techlearnbackend.service.QuizService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/quizzes")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @PostMapping("/submit")
    public ResponseEntity<QuizResultResponse> submitQuiz(@Valid @RequestBody QuizSubmitRequest request) {
        QuizResultResponse result = quizService.submitQuiz(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }
}