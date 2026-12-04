package com.techlearn.techlearnbackend.dto;

import java.time.LocalDateTime;

public class TopicResponse {

    private Long id;
    private Long subjectId;
    private String subjectName;
    private String title;
    private String notes;
    private String codeExample;
    private Integer orderIndex;
    private LocalDateTime createdAt;

    public TopicResponse(Long id, Long subjectId, String subjectName, String title,
                         String notes, String codeExample, Integer orderIndex, LocalDateTime createdAt) {
        this.id = id;
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.title = title;
        this.notes = notes;
        this.codeExample = codeExample;
        this.orderIndex = orderIndex;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public Long getSubjectId() {
        return subjectId;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public String getTitle() {
        return title;
    }

    public String getNotes() {
        return notes;
    }

    public String getCodeExample() {
        return codeExample;
    }

    public Integer getOrderIndex() {
        return orderIndex;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}