package com.techlearn.techlearnbackend.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class QuizSubmitRequest {

    @NotNull(message = "Student ID is required")
    private Long studentId;

    @NotNull(message = "Subject ID is required")
    private Long subjectId;

    @NotNull(message = "Time taken is required")
    @Min(value = 0, message = "Time taken cannot be negative")
    private Integer timeTakenSeconds;

    @NotEmpty(message = "Answers list cannot be empty")
    @Valid
    private List<QuizAnswerItem> answers;

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public Long getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(Long subjectId) {
        this.subjectId = subjectId;
    }

    public Integer getTimeTakenSeconds() {
        return timeTakenSeconds;
    }

    public void setTimeTakenSeconds(Integer timeTakenSeconds) {
        this.timeTakenSeconds = timeTakenSeconds;
    }

    public List<QuizAnswerItem> getAnswers() {
        return answers;
    }

    public void setAnswers(List<QuizAnswerItem> answers) {
        this.answers = answers;
    }
}