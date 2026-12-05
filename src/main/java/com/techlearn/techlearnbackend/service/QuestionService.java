package com.techlearn.techlearnbackend.service;

import com.techlearn.techlearnbackend.dto.QuestionRequest;
import com.techlearn.techlearnbackend.dto.QuestionResponse;
import com.techlearn.techlearnbackend.dto.QuizQuestionResponse;
import com.techlearn.techlearnbackend.entity.Question;
import com.techlearn.techlearnbackend.entity.Subject;
import com.techlearn.techlearnbackend.entity.Topic;
import com.techlearn.techlearnbackend.exception.BadRequestException;
import com.techlearn.techlearnbackend.exception.ResourceNotFoundException;
import com.techlearn.techlearnbackend.repository.QuestionRepository;
import com.techlearn.techlearnbackend.repository.SubjectRepository;
import com.techlearn.techlearnbackend.repository.TopicRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
@Transactional
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final SubjectRepository subjectRepository;
    private final TopicRepository topicRepository;

    public QuestionService(QuestionRepository questionRepository,
                           SubjectRepository subjectRepository,
                           TopicRepository topicRepository) {
        this.questionRepository = questionRepository;
        this.subjectRepository = subjectRepository;
        this.topicRepository = topicRepository;
    }

    @Transactional(readOnly = true)
    public List<QuestionResponse> getQuestionsBySubjectForAdmin(Long subjectId) {
        findSubjectOrThrow(subjectId);
        return questionRepository.findBySubjectId(subjectId)
                .stream()
                .map(this::toQuestionResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<QuizQuestionResponse> getRandomizedQuizQuestions(Long subjectId, int limit) {
        if (limit < 1) {
            throw new BadRequestException("Quiz question limit must be at least 1");
        }
        findSubjectOrThrow(subjectId);

        List<Question> questions = new ArrayList<>(questionRepository.findBySubjectId(subjectId));
        if (questions.isEmpty()) {
            throw new ResourceNotFoundException("No quiz questions found for this subject yet");
        }

        Collections.shuffle(questions);
        int count = Math.min(limit, questions.size());

        return questions.subList(0, count)
                .stream()
                .map(this::toQuizQuestionResponse)
                .toList();
    }

    public QuestionResponse createQuestion(Long subjectId, QuestionRequest request) {
        Subject subject = findSubjectOrThrow(subjectId);
        Topic topic = resolveTopicForSubject(request.getTopicId(), subjectId);

        Question question = new Question(
                subject,
                topic,
                request.getQuestionText().trim(),
                request.getOptionA().trim(),
                request.getOptionB().trim(),
                request.getOptionC().trim(),
                request.getOptionD().trim(),
                request.getCorrectOption().trim().toUpperCase(),
                trimOrNull(request.getExplanation())
        );

        Question saved = questionRepository.save(question);
        return toQuestionResponse(saved);
    }

    public QuestionResponse updateQuestion(Long id, QuestionRequest request) {
        Question question = findQuestionOrThrow(id);
        Long subjectId = question.getSubject().getId();
        Topic topic = resolveTopicForSubject(request.getTopicId(), subjectId);

        question.setTopic(topic);
        question.setQuestionText(request.getQuestionText().trim());
        question.setOptionA(request.getOptionA().trim());
        question.setOptionB(request.getOptionB().trim());
        question.setOptionC(request.getOptionC().trim());
        question.setOptionD(request.getOptionD().trim());
        question.setCorrectOption(request.getCorrectOption().trim().toUpperCase());
        question.setExplanation(trimOrNull(request.getExplanation()));

        Question updated = questionRepository.save(question);
        return toQuestionResponse(updated);
    }

    public void deleteQuestion(Long id) {
        Question question = findQuestionOrThrow(id);
        questionRepository.delete(question);
    }

    private Subject findSubjectOrThrow(Long subjectId) {
        return subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with id: " + subjectId));
    }

    private Topic resolveTopicForSubject(Long topicId, Long subjectId) {
        if (topicId == null) {
            return null;
        }
        Topic topic = topicRepository.findById(topicId)
                .orElseThrow(() -> new ResourceNotFoundException("Topic not found with id: " + topicId));
        if (!topic.getSubject().getId().equals(subjectId)) {
            throw new BadRequestException("Selected topic does not belong to this subject");
        }
        return topic;
    }

    private Question findQuestionOrThrow(Long id) {
        return questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found with id: " + id));
    }

    private String trimOrNull(String value) {
        return value != null && !value.isBlank() ? value.trim() : null;
    }

    private QuestionResponse toQuestionResponse(Question q) {
        Long topicId = q.getTopic() != null ? q.getTopic().getId() : null;
        String topicTitle = q.getTopic() != null ? q.getTopic().getTitle() : null;
        return new QuestionResponse(
                q.getId(),
                q.getSubject().getId(),
                q.getSubject().getName(),
                topicId,
                topicTitle,
                q.getQuestionText(),
                q.getOptionA(),
                q.getOptionB(),
                q.getOptionC(),
                q.getOptionD(),
                q.getCorrectOption(),
                q.getExplanation(),
                q.getCreatedAt()
        );
    }

    private QuizQuestionResponse toQuizQuestionResponse(Question q) {
        String topicTitle = q.getTopic() != null ? q.getTopic().getTitle() : null;
        return new QuizQuestionResponse(
                q.getId(),
                q.getSubject().getId(),
                q.getSubject().getName(),
                topicTitle,
                q.getQuestionText(),
                q.getOptionA(),
                q.getOptionB(),
                q.getOptionC(),
                q.getOptionD()
        );
    }
}