package com.techlearn.techlearnbackend.repository;

import com.techlearn.techlearnbackend.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SubjectRepository extends JpaRepository<Subject, Long> {

    Optional<Subject> findByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);

    List<Subject> findAllByOrderByNameAsc();
}