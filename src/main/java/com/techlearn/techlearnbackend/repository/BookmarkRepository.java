package com.techlearn.techlearnbackend.repository;

import com.techlearn.techlearnbackend.entity.Bookmark;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookmarkRepository extends JpaRepository<Bookmark, Long> {

    List<Bookmark> findByStudentIdOrderByCreatedAtDesc(Long studentId);

    Optional<Bookmark> findByStudentIdAndQuestionId(Long studentId, Long questionId);

    boolean existsByStudentIdAndQuestionId(Long studentId, Long questionId);

    void deleteByStudentIdAndQuestionId(Long studentId, Long questionId);
}