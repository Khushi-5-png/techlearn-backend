package com.techlearn.techlearnbackend.service;

import com.techlearn.techlearnbackend.dto.QuestionResultResponse;
import com.techlearn.techlearnbackend.dto.QuizAnswerItem;
import com.techlearn.techlearnbackend.dto.QuizResultResponse;
import com.techlearn.techlearnbackend.dto.QuizSubmitRequest;
import com.techlearn.techlearnbackend.entity.Question;
import com.techlearn.techlearnbackend.entity.QuizAttempt;
import com.techlearn.techlearnbackend.entity.Subject;
import com.techlearn.techlearnbackend.entity.User;
import com.techlearn.techlearnbackend.exception.BadRequestException;
import com.techlearn.techlearnbackend.exception.ResourceNotFoundException;
import com.techlearn.techlearnbackend.repository.QuestionRepository;
import com.techlearn.techlearnbackend.repository.QuizAttemptRepository;
import com.techlearn.techlearnbackend.repository.SubjectRepository;
import com.techlearn.techlearnbackend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Transactional
public class QuizService {

    private static final Set<String> VALID_OPTIONS = Set.of("A", "B", "C", "D");

    private final UserRepository userRepository;
    private final SubjectRepository subjectRepository;
    private final QuestionRepository questionRepository;
    private final QuizAttemptRepository quizAttemptRepository;

    public QuizService(UserRepository userRepository,
                       SubjectRepository subjectRepository,
                       QuestionRepository questionRepository,
                       QuizAttemptRepository quizAttemptRepository) {
        this.userRepository = userRepository;
        this.subjectRepository = subjectRepository;
        this.questionRepository = questionRepository;
        this.quizAttemptRepository = quizAttemptRepository;
    }

    public QuizResultResponse submitQuiz(QuizSubmitRequest request) {
        User student = userRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with id: " + request.getStudentId()));

        Subject subject = subjectRepository.findById(request.getSubjectId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Subject not found with id: " + request.getSubjectId()));

        Set<Long> seenIds = new HashSet<>();
        List<Long> questionIds = new ArrayList<>();
        for (QuizAnswerItem item : request.getAnswers()) {
            if (!seenIds.add(item.getQuestionId())) {
                throw new BadRequestException("Duplicate question ID in submission: " + item.getQuestionId());
            }
            questionIds.add(item.getQuestionId());
        }

        Map<Long, Question> questionMap = questionRepository.findAllById(questionIds)
                .stream()
                .collect(Collectors.toMap(Question::getId, Function.identity()));

        int correctCount = 0;
        List<QuestionResultResponse> results = new ArrayList<>();

        for (QuizAnswerItem item : request.getAnswers()) {
            Question question = questionMap.get(item.getQuestionId());
            if (question == null) {
                throw new ResourceNotFoundException("Question not found with id: " + item.getQuestionId());
            }
            if (!question.getSubject().getId().equals(subject.getId())) {
                throw new BadRequestException(
                        "Question " + question.getId() + " does not belong to subject " + subject.getName());
            }

            String selected = normalizeSelectedOption(item.getSelectedOption());
            boolean isCorrect = selected != null && selected.equalsIgnoreCase(question.getCorrectOption());
            if (isCorrect) {
                correctCount++;
            }

            results.add(new QuestionResultResponse(
                    question.getId(),
                    question.getQuestionText(),
                    question.getOptionA(),
                    question.getOptionB(),
                    question.getOptionC(),
                    question.getOptionD(),
                    selected,
                    question.getCorrectOption(),
                    isCorrect,
                    question.getExplanation()
            ));
        }

        int totalQuestions = results.size();
        double scorePercentage = Math.round(((correctCount * 100.0) / totalQuestions) * 100.0) / 100.0;

        QuizAttempt attempt = new QuizAttempt(
                student,
                subject,
                totalQuestions,
                correctCount,
                scorePercentage,
                request.getTimeTakenSeconds()
        );
        QuizAttempt savedAttempt = quizAttemptRepository.save(attempt);

        return new QuizResultResponse(
                savedAttempt.getId(),
                student.getId(),
                student.getFullName(),
                subject.getId(),
                subject.getName(),
                totalQuestions,
                correctCount,
                scorePercentage,
                savedAttempt.getTimeTakenSeconds(),
                savedAttempt.getAttemptedAt(),
                results
        );
    }

    private String normalizeSelectedOption(String option) {
        if (option == null || option.isBlank()) {
            return null;
        }
        String normalized = option.trim().toUpperCase();
        if (!VALID_OPTIONS.contains(normalized)) {
            throw new BadRequestException("Invalid selected option '" + option + "'. Must be A, B, C, or D.");
        }
        return normalized;
    }
}