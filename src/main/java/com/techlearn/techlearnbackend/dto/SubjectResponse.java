package com.techlearn.techlearnbackend.dto;

import java.time.LocalDateTime;

public class SubjectResponse {

    private Long id;
    private String name;
    private String description;
    private long topicCount;
    private long questionCount;
    private LocalDateTime createdAt;

    public SubjectResponse(Long id, String name, String description,
                           long topicCount, long questionCount, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.topicCount = topicCount;
        this.questionCount = questionCount;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public long getTopicCount() {
        return topicCount;
    }

    public long getQuestionCount() {
        return questionCount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}