package com.techlearn.techlearnbackend.dto;

import jakarta.validation.constraints.NotNull;

public class QuizAnswerItem {

    @NotNull(message = "Question ID is required")
    private Long questionId;

    private String selectedOption;

    public Long getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }

    public String getSelectedOption() {
        return selectedOption;
    }

    public void setSelectedOption(String selectedOption) {
        this.selectedOption = selectedOption;
    }
}