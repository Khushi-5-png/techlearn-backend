package com.techlearn.techlearnbackend.service;

import com.techlearn.techlearnbackend.dto.SubjectRequest;
import com.techlearn.techlearnbackend.dto.SubjectResponse;
import com.techlearn.techlearnbackend.entity.Subject;
import com.techlearn.techlearnbackend.exception.BadRequestException;
import com.techlearn.techlearnbackend.exception.ResourceNotFoundException;
import com.techlearn.techlearnbackend.repository.QuestionRepository;
import com.techlearn.techlearnbackend.repository.SubjectRepository;
import com.techlearn.techlearnbackend.repository.TopicRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectService {

    private final SubjectRepository subjectRepository;
    private final TopicRepository topicRepository;
    private final QuestionRepository questionRepository;

    public SubjectService(SubjectRepository subjectRepository,
                          TopicRepository topicRepository,
                          QuestionRepository questionRepository) {
        this.subjectRepository = subjectRepository;
        this.topicRepository = topicRepository;
        this.questionRepository = questionRepository;
    }

    public List<SubjectResponse> getAllSubjects() {
        return subjectRepository.findAllByOrderByNameAsc()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public SubjectResponse getSubjectById(Long id) {
        Subject subject = findSubjectOrThrow(id);
        return toResponse(subject);
    }

    public SubjectResponse createSubject(SubjectRequest request) {
        String name = request.getName().trim();
        if (subjectRepository.existsByNameIgnoreCase(name)) {
            throw new BadRequestException("Subject already exists: " + name);
        }

        String description = request.getDescription() != null
                ? request.getDescription().trim()
                : null;

        Subject subject = new Subject(name, description);
        Subject saved = subjectRepository.save(subject);
        return toResponse(saved);
    }

    public SubjectResponse updateSubject(Long id, SubjectRequest request) {
        Subject subject = findSubjectOrThrow(id);
        String name = request.getName().trim();

        subjectRepository.findByNameIgnoreCase(name).ifPresent(existing -> {
            if (!existing.getId().equals(id)) {
                throw new BadRequestException("Another subject with this name already exists");
            }
        });

        subject.setName(name);
        subject.setDescription(request.getDescription() != null ? request.getDescription().trim() : null);

        Subject updated = subjectRepository.save(subject);
        return toResponse(updated);
    }

    public void deleteSubject(Long id) {
        Subject subject = findSubjectOrThrow(id);

        long topicCount = topicRepository.countBySubjectId(id);
        long questionCount = questionRepository.countBySubjectId(id);
        if (topicCount > 0 || questionCount > 0) {
            throw new BadRequestException(
                    "Cannot delete subject while it still has topics or quiz questions. Delete them first."
            );
        }

        subjectRepository.delete(subject);
    }

    private Subject findSubjectOrThrow(Long id) {
        return subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with id: " + id));
    }

    private SubjectResponse toResponse(Subject subject) {
        long topicCount = topicRepository.countBySubjectId(subject.getId());
        long questionCount = questionRepository.countBySubjectId(subject.getId());
        return new SubjectResponse(
                subject.getId(),
                subject.getName(),
                subject.getDescription(),
                topicCount,
                questionCount,
                subject.getCreatedAt()
        );
    }
}