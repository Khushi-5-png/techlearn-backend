package com.techlearn.techlearnbackend.repository;

import com.techlearn.techlearnbackend.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findBySubjectId(Long subjectId);

    List<Question> findByTopicId(Long topicId);

    long countBySubjectId(Long subjectId);
}