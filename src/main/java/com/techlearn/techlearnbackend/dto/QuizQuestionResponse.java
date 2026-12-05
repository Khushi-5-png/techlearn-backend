package com.techlearn.techlearnbackend.dto;

public class QuizQuestionResponse {

    private Long id;
    private Long subjectId;
    private String subjectName;
    private String topicTitle;
    private String questionText;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;

    public QuizQuestionResponse(Long id, Long subjectId, String subjectName, String topicTitle,
                                String questionText, String optionA, String optionB,
                                String optionC, String optionD) {
        this.id = id;
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.topicTitle = topicTitle;
        this.questionText = questionText;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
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

    public String getTopicTitle() {
        return topicTitle;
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
}