package com.techlearn.techlearnbackend.dto;

import java.util.List;

public class StudentProgressResponse {

    private Long studentId;
    private String studentName;
    private long totalQuizzesTaken;
    private double overallAverageScore;
    private double bestScore;
    private long bookmarkedCount;
    private List<SubjectProgressItem> subjectBreakdown;

    public StudentProgressResponse(Long studentId, String studentName, long totalQuizzesTaken,
                                   double overallAverageScore, double bestScore,
                                   long bookmarkedCount, List<SubjectProgressItem> subjectBreakdown) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.totalQuizzesTaken = totalQuizzesTaken;
        this.overallAverageScore = overallAverageScore;
        this.bestScore = bestScore;
        this.bookmarkedCount = bookmarkedCount;
        this.subjectBreakdown = subjectBreakdown;
    }

    public Long getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public long getTotalQuizzesTaken() {
        return totalQuizzesTaken;
    }

    public double getOverallAverageScore() {
        return overallAverageScore;
    }

    public double getBestScore() {
        return bestScore;
    }

    public long getBookmarkedCount() {
        return bookmarkedCount;
    }

    public List<SubjectProgressItem> getSubjectBreakdown() {
        return subjectBreakdown;
    }
}