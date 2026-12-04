package com.techlearn.techlearnbackend.service;

import com.techlearn.techlearnbackend.dto.TopicRequest;
import com.techlearn.techlearnbackend.dto.TopicResponse;
import com.techlearn.techlearnbackend.entity.Subject;
import com.techlearn.techlearnbackend.entity.Topic;
import com.techlearn.techlearnbackend.exception.ResourceNotFoundException;
import com.techlearn.techlearnbackend.repository.SubjectRepository;
import com.techlearn.techlearnbackend.repository.TopicRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TopicService {

    private final TopicRepository topicRepository;
    private final SubjectRepository subjectRepository;

    public TopicService(TopicRepository topicRepository, SubjectRepository subjectRepository) {
        this.topicRepository = topicRepository;
        this.subjectRepository = subjectRepository;
    }

    @Transactional(readOnly = true)
    public List<TopicResponse> getTopicsBySubject(Long subjectId) {
        findSubjectOrThrow(subjectId);
        return topicRepository.findBySubjectIdOrderByOrderIndexAsc(subjectId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public TopicResponse getTopicById(Long id) {
        Topic topic = findTopicOrThrow(id);
        return toResponse(topic);
    }

    public TopicResponse createTopic(Long subjectId, TopicRequest request) {
        Subject subject = findSubjectOrThrow(subjectId);
        int orderIndex = request.getOrderIndex() != null ? request.getOrderIndex() : 1;
        String codeExample = request.getCodeExample() != null ? request.getCodeExample().trim() : null;

        Topic topic = new Topic(
                subject,
                request.getTitle().trim(),
                request.getNotes().trim(),
                codeExample,
                orderIndex
        );

        Topic saved = topicRepository.save(topic);
        return toResponse(saved);
    }

    public TopicResponse updateTopic(Long id, TopicRequest request) {
        Topic topic = findTopicOrThrow(id);
        int orderIndex = request.getOrderIndex() != null ? request.getOrderIndex() : topic.getOrderIndex();
        String codeExample = request.getCodeExample() != null ? request.getCodeExample().trim() : null;

        topic.setTitle(request.getTitle().trim());
        topic.setNotes(request.getNotes().trim());
        topic.setCodeExample(codeExample);
        topic.setOrderIndex(orderIndex);

        Topic updated = topicRepository.save(topic);
        return toResponse(updated);
    }

    public void deleteTopic(Long id) {
        Topic topic = findTopicOrThrow(id);
        topicRepository.delete(topic);
    }

    private Subject findSubjectOrThrow(Long subjectId) {
        return subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with id: " + subjectId));
    }

    private Topic findTopicOrThrow(Long id) {
        return topicRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Topic not found with id: " + id));
    }

    private TopicResponse toResponse(Topic topic) {
        return new TopicResponse(
                topic.getId(),
                topic.getSubject().getId(),
                topic.getSubject().getName(),
                topic.getTitle(),
                topic.getNotes(),
                topic.getCodeExample(),
                topic.getOrderIndex(),
                topic.getCreatedAt()
        );
    }
}