package com.techlearn.techlearnbackend.controller;

import com.techlearn.techlearnbackend.dto.QuestionRequest;
import com.techlearn.techlearnbackend.dto.QuestionResponse;
import com.techlearn.techlearnbackend.dto.QuizQuestionResponse;
import com.techlearn.techlearnbackend.service.QuestionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping("/subjects/{subjectId}/questions")
    public ResponseEntity<List<QuestionResponse>> getQuestionsForAdmin(@PathVariable Long subjectId) {
        return ResponseEntity.ok(questionService.getQuestionsBySubjectForAdmin(subjectId));
    }

    @GetMapping("/subjects/{subjectId}/quiz")
    public ResponseEntity<List<QuizQuestionResponse>> getRandomizedQuiz(
            @PathVariable Long subjectId,
            @RequestParam(defaultValue = "10") int limit) {
        return ResponseEntity.ok(questionService.getRandomizedQuizQuestions(subjectId, limit));
    }

    @PostMapping("/subjects/{subjectId}/questions")
    public ResponseEntity<QuestionResponse> createQuestion(
            @PathVariable Long subjectId,
            @Valid @RequestBody QuestionRequest request) {
        QuestionResponse created = questionService.createQuestion(subjectId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/questions/{id}")
    public ResponseEntity<QuestionResponse> updateQuestion(
            @PathVariable Long id,
            @Valid @RequestBody QuestionRequest request) {
        return ResponseEntity.ok(questionService.updateQuestion(id, request));
    }

    @DeleteMapping("/questions/{id}")
    public ResponseEntity<Map<String, String>> deleteQuestion(@PathVariable Long id) {
        questionService.deleteQuestion(id);
        return ResponseEntity.ok(Map.of("message", "Question deleted successfully"));
    }
}