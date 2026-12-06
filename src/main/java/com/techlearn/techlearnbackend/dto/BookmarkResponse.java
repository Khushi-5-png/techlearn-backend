package com.techlearn.techlearnbackend.dto;

import java.time.LocalDateTime;

public class BookmarkResponse {

    private Long bookmarkId;
    private Long questionId;
    private Long subjectId;
    private String subjectName;
    private String questionText;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private String correctOption;
    private String explanation;
    private LocalDateTime bookmarkedAt;

    public BookmarkResponse(Long bookmarkId, Long questionId, Long subjectId, String subjectName,
                            String questionText, String optionA, String optionB,
                            String optionC, String optionD, String correctOption,
                            String explanation, LocalDateTime bookmarkedAt) {
        this.bookmarkId = bookmarkId;
        this.questionId = questionId;
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.questionText = questionText;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctOption = correctOption;
        this.explanation = explanation;
        this.bookmarkedAt = bookmarkedAt;
    }

    public Long getBookmarkId() {
        return bookmarkId;
    }

    public Long getQuestionId() {
        return questionId;
    }

    public Long getSubjectId() {
        return subjectId;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getOptionA() {
        return optionA;
    }

    public String getOptionB() {
        return optionB;
    }

    public String getOptionC() {
        return optionC;
    }

    public String getOptionD() {
        return optionD;
    }

    public String getCorrectOption() {
        return correctOption;
    }

    public String getExplanation() {
        return explanation;
    }

    public LocalDateTime getBookmarkedAt() {
        return bookmarkedAt;
    }
}