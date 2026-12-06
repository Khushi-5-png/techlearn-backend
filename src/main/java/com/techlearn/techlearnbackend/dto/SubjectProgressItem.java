package com.techlearn.techlearnbackend.dto;

public class SubjectProgressItem {

    private Long subjectId;
    private String subjectName;
    private long attemptsCount;
    private double averageScore;
    private double bestScore;

    public SubjectProgressItem(Long subjectId, String subjectName, long attemptsCount,
                               double averageScore, double bestScore) {
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.attemptsCount = attemptsCount;
        this.averageScore = averageScore;
        this.bestScore = bestScore;
    }

    public Long getSubjectId() {
        return subjectId;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public long getAttemptsCount() {
        return attemptsCount;
    }

    public double getAverageScore() {
        return averageScore;
    }

    public double getBestScore() {
        return bestScore;
    }
}