package com.techlearn.techlearnbackend.repository;

import com.techlearn.techlearnbackend.entity.QuizAttempt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuizAttemptRepository extends JpaRepository<QuizAttempt, Long> {

    List<QuizAttempt> findByStudentIdOrderByAttemptedAtDesc(Long studentId);

    List<QuizAttempt> findByStudentIdAndSubjectIdOrderByAttemptedAtDesc(Long studentId, Long subjectId);

    List<QuizAttempt> findAllByOrderByAttemptedAtDesc();
}