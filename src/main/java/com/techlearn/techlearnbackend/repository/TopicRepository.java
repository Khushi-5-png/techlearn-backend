package com.techlearn.techlearnbackend.repository;

import com.techlearn.techlearnbackend.entity.Topic;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TopicRepository extends JpaRepository<Topic, Long> {

    List<Topic> findBySubjectIdOrderByOrderIndexAsc(Long subjectId);

    long countBySubjectId(Long subjectId);
}