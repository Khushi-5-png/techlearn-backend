package com.techlearn.techlearnbackend.service;

import com.techlearn.techlearnbackend.dto.QuizAttemptResponse;
import com.techlearn.techlearnbackend.dto.StudentProgressResponse;
import com.techlearn.techlearnbackend.dto.SubjectProgressItem;
import com.techlearn.techlearnbackend.entity.QuizAttempt;
import com.techlearn.techlearnbackend.entity.User;
import com.techlearn.techlearnbackend.exception.ResourceNotFoundException;
import com.techlearn.techlearnbackend.repository.BookmarkRepository;
import com.techlearn.techlearnbackend.repository.QuizAttemptRepository;
import com.techlearn.techlearnbackend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class ProgressService {

    private final UserRepository userRepository;
    private final QuizAttemptRepository quizAttemptRepository;
    private final BookmarkRepository bookmarkRepository;

    public ProgressService(UserRepository userRepository,
                           QuizAttemptRepository quizAttemptRepository,
                           BookmarkRepository bookmarkRepository) {
        this.userRepository = userRepository;
        this.quizAttemptRepository = quizAttemptRepository;
        this.bookmarkRepository = bookmarkRepository;
    }

    public List<QuizAttemptResponse> getStudentHistory(Long studentId) {
        findUserOrThrow(studentId);
        return quizAttemptRepository.findByStudentIdOrderByAttemptedAtDesc(studentId)
                .stream()
                .map(this::toAttemptResponse)
                .toList();
    }

    public StudentProgressResponse getStudentProgress(Long studentId) {
        User student = findUserOrThrow(studentId);
        List<QuizAttempt> attempts = quizAttemptRepository.findByStudentIdOrderByAttemptedAtDesc(studentId);
        long bookmarkedCount = bookmarkRepository.findByStudentIdOrderByCreatedAtDesc(studentId).size();

        if (attempts.isEmpty()) {
            return new StudentProgressResponse(
                    student.getId(),
                    student.getFullName(),
                    0,
                    0.0,
                    0.0,
                    bookmarkedCount,
                    List.of()
            );
        }

        double overallAverage = roundTwoDecimals(
                attempts.stream().mapToDouble(QuizAttempt::getScorePercentage).average().orElse(0.0)
        );
        double bestScore = roundTwoDecimals(
                attempts.stream().mapToDouble(QuizAttempt::getScorePercentage).max().orElse(0.0)
        );

        Map<Long, List<QuizAttempt>> groupedBySubject = attempts.stream()
                .collect(Collectors.groupingBy(
                        a -> a.getSubject().getId(),
                        LinkedHashMap::new,
                        Collectors.toList()
                ));

        List<SubjectProgressItem> subjectBreakdown = new ArrayList<>();
        for (List<QuizAttempt> subjectAttempts : groupedBySubject.values()) {
            QuizAttempt sample = subjectAttempts.get(0);
            double subjectAvg = roundTwoDecimals(
                    subjectAttempts.stream().mapToDouble(QuizAttempt::getScorePercentage).average().orElse(0.0)
            );
            double subjectBest = roundTwoDecimals(
                    subjectAttempts.stream().mapToDouble(QuizAttempt::getScorePercentage).max().orElse(0.0)
            );
            subjectBreakdown.add(new SubjectProgressItem(
                    sample.getSubject().getId(),
                    sample.getSubject().getName(),
                    subjectAttempts.size(),
                    subjectAvg,
                    subjectBest
            ));
        }

        subjectBreakdown.sort(Comparator.comparing(SubjectProgressItem::getSubjectName));

        return new StudentProgressResponse(
                student.getId(),
                student.getFullName(),
                attempts.size(),
                overallAverage,
                bestScore,
                bookmarkedCount,
                subjectBreakdown
        );
    }

    public List<QuizAttemptResponse> getAllAttemptsForAdmin() {
        return quizAttemptRepository.findAllByOrderByAttemptedAtDesc()
                .stream()
                .map(this::toAttemptResponse)
                .toList();
    }

    private User findUserOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    private QuizAttemptResponse toAttemptResponse(QuizAttempt a) {
        return new QuizAttemptResponse(
                a.getId(),
                a.getStudent().getId(),
                a.getStudent().getFullName(),
                a.getStudent().getEmail(),
                a.getSubject().getId(),
                a.getSubject().getName(),
                a.getTotalQuestions(),
                a.getCorrectAnswers(),
                a.getScorePercentage(),
                a.getTimeTakenSeconds(),
                a.getAttemptedAt()
        );
    }

    private double roundTwoDecimals(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}