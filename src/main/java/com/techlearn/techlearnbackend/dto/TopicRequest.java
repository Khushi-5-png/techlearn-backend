package com.techlearn.techlearnbackend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TopicRequest {

    @NotBlank(message = "Topic title is required")
    @Size(min = 2, max = 150, message = "Topic title must be between 2 and 150 characters")
    private String title;

    @NotBlank(message = "Topic notes are required")
    private String notes;

    private String codeExample;

    @Min(value = 1, message = "Order index must be at least 1")
    private Integer orderIndex = 1;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getCodeExample() {
        return codeExample;
    }

    public void setCodeExample(String codeExample) {
        this.codeExample = codeExample;
    }

    public Integer getOrderIndex() {
        return orderIndex;
    }

    public void setOrderIndex(Integer orderIndex) {
        this.orderIndex = orderIndex;
    }
}