package com.techlearn.techlearnbackend.dto;

import java.time.LocalDateTime;
import java.util.List;

public class QuizResultResponse {

    private Long attemptId;
    private Long studentId;
    private String studentName;
    private Long subjectId;
    private String subjectName;
    private int totalQuestions;
    private int correctAnswers;
    private double scorePercentage;
    private int timeTakenSeconds;
    private LocalDateTime attemptedAt;
    private List<QuestionResultResponse> results;

    public QuizResultResponse(Long attemptId, Long studentId, String studentName,
                              Long subjectId, String subjectName, int totalQuestions,
                              int correctAnswers, double scorePercentage, int timeTakenSeconds,
                              LocalDateTime attemptedAt, List<QuestionResultResponse> results) {
        this.attemptId = attemptId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.totalQuestions = totalQuestions;
        this.correctAnswers = correctAnswers;
        this.scorePercentage = scorePercentage;
        this.timeTakenSeconds = timeTakenSeconds;
        this.attemptedAt = attemptedAt;
        this.results = results;
    }

    public Long getAttemptId() {
        return attemptId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public Long getSubjectId() {
        return subjectId;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public double getScorePercentage() {
        return scorePercentage;
    }

    public int getTimeTakenSeconds() {
        return timeTakenSeconds;
    }

    public LocalDateTime getAttemptedAt() {
        return attemptedAt;
    }

    public List<QuestionResultResponse> getResults() {
        return results;
    }
}