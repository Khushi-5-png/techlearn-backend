package com.techlearn.techlearnbackend.controller;

import com.techlearn.techlearnbackend.dto.BookmarkResponse;
import com.techlearn.techlearnbackend.service.BookmarkService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students/{studentId}/bookmarks")
public class BookmarkController {

    private final BookmarkService bookmarkService;

    public BookmarkController(BookmarkService bookmarkService) {
        this.bookmarkService = bookmarkService;
    }

    @GetMapping
    public ResponseEntity<List<BookmarkResponse>> getBookmarks(@PathVariable Long studentId) {
        return ResponseEntity.ok(bookmarkService.getBookmarksByStudent(studentId));
    }

    @PostMapping("/{questionId}")
    public ResponseEntity<BookmarkResponse> addBookmark(
            @PathVariable Long studentId,
            @PathVariable Long questionId) {
        BookmarkResponse created = bookmarkService.addBookmark(studentId, questionId);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @DeleteMapping("/{questionId}")
    public ResponseEntity<Map<String, String>> removeBookmark(
            @PathVariable Long studentId,
            @PathVariable Long questionId) {
        bookmarkService.removeBookmark(studentId, questionId);
        return ResponseEntity.ok(Map.of("message", "Bookmark removed successfully"));
    }
}