package com.techlearn.techlearnbackend.dto;

import java.time.LocalDateTime;

public class QuizAttemptResponse {

    private Long attemptId;
    private Long studentId;
    private String studentName;
    private String studentEmail;
    private Long subjectId;
    private String subjectName;
    private int totalQuestions;
    private int correctAnswers;
    private double scorePercentage;
    private int timeTakenSeconds;
    private LocalDateTime attemptedAt;

    public QuizAttemptResponse(Long attemptId, Long studentId, String studentName, String studentEmail,
                               Long subjectId, String subjectName, int totalQuestions,
                               int correctAnswers, double scorePercentage, int timeTakenSeconds,
                               LocalDateTime attemptedAt) {
        this.attemptId = attemptId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.totalQuestions = totalQuestions;
        this.correctAnswers = correctAnswers;
        this.scorePercentage = scorePercentage;
        this.timeTakenSeconds = timeTakenSeconds;
        this.attemptedAt = attemptedAt;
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

    public String getStudentEmail() {
        return studentEmail;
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
}