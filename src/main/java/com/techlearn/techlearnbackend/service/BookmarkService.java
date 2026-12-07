package com.techlearn.techlearnbackend.service;

import com.techlearn.techlearnbackend.dto.BookmarkResponse;
import com.techlearn.techlearnbackend.entity.Bookmark;
import com.techlearn.techlearnbackend.entity.Question;
import com.techlearn.techlearnbackend.entity.User;
import com.techlearn.techlearnbackend.exception.BadRequestException;
import com.techlearn.techlearnbackend.exception.ResourceNotFoundException;
import com.techlearn.techlearnbackend.repository.BookmarkRepository;
import com.techlearn.techlearnbackend.repository.QuestionRepository;
import com.techlearn.techlearnbackend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookmarkService {

    private final BookmarkRepository bookmarkRepository;
    private final UserRepository userRepository;
    private final QuestionRepository questionRepository;

    public BookmarkService(BookmarkRepository bookmarkRepository,
                           UserRepository userRepository,
                           QuestionRepository questionRepository) {
        this.bookmarkRepository = bookmarkRepository;
        this.userRepository = userRepository;
        this.questionRepository = questionRepository;
    }

    @Transactional(readOnly = true)
    public List<BookmarkResponse> getBookmarksByStudent(Long studentId) {
        findStudentOrThrow(studentId);
        return bookmarkRepository.findByStudentIdOrderByCreatedAtDesc(studentId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public BookmarkResponse addBookmark(Long studentId, Long questionId) {
        User student = findStudentOrThrow(studentId);
        Question question = findQuestionOrThrow(questionId);

        if (bookmarkRepository.existsByStudentIdAndQuestionId(studentId, questionId)) {
            throw new BadRequestException("Question is already bookmarked");
        }

        Bookmark bookmark = new Bookmark(student, question);
        Bookmark saved = bookmarkRepository.save(bookmark);
        return toResponse(saved);
    }

    public void removeBookmark(Long studentId, Long questionId) {
        findStudentOrThrow(studentId);

        if (!bookmarkRepository.existsByStudentIdAndQuestionId(studentId, questionId)) {
            throw new ResourceNotFoundException("Bookmark not found for this student and question");
        }

        bookmarkRepository.deleteByStudentIdAndQuestionId(studentId, questionId);
    }

    private User findStudentOrThrow(Long studentId) {
        return userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId));
    }

    private Question findQuestionOrThrow(Long questionId) {
        return questionRepository.findById(questionId)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found with id: " + questionId));
    }

    private BookmarkResponse toResponse(Bookmark bookmark) {
        Question q = bookmark.getQuestion();
        return new BookmarkResponse(
                bookmark.getId(),
                q.getId(),
                q.getSubject().getId(),
                q.getSubject().getName(),
                q.getQuestionText(),
                q.getOptionA(),
                q.getOptionB(),
                q.getOptionC(),
                q.getOptionD(),
                q.getCorrectOption(),
                q.getExplanation(),
                bookmark.getCreatedAt()
        );
    }
}