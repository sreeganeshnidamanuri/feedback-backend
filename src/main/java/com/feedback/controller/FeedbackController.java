package com.feedback.controller;

import com.feedback.entity.Feedback;
import com.feedback.entity.Feedback.FeedbackStatus;
import com.feedback.service.FeedbackService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/feedbacks")
@CrossOrigin(origins = "*")
public class FeedbackController {

    private final FeedbackService feedbackService;

    @Autowired
    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    // POST /api/feedbacks — Submit new feedback
    @PostMapping
    public ResponseEntity<Feedback> submitFeedback(@Valid @RequestBody Feedback feedback) {
        Feedback saved = feedbackService.submitFeedback(feedback);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // GET /api/feedbacks — Get all feedbacks
    @GetMapping
    public ResponseEntity<List<Feedback>> getAllFeedbacks() {
        return ResponseEntity.ok(feedbackService.getAllFeedbacks());
    }

    // GET /api/feedbacks/{id} — Get feedback by ID
    @GetMapping("/{id}")
    public ResponseEntity<Feedback> getFeedbackById(@PathVariable Long id) {
        return feedbackService.getFeedbackById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/feedbacks/status/{status} — Get feedbacks by status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Feedback>> getFeedbacksByStatus(@PathVariable FeedbackStatus status) {
        return ResponseEntity.ok(feedbackService.getFeedbacksByStatus(status));
    }

    // GET /api/feedbacks/email/{email} — Get feedbacks by email
    @GetMapping("/email/{email}")
    public ResponseEntity<List<Feedback>> getFeedbacksByEmail(@PathVariable String email) {
        return ResponseEntity.ok(feedbackService.getFeedbacksByEmail(email));
    }

    // GET /api/feedbacks/search?keyword=xxx — Search feedbacks
    @GetMapping("/search")
    public ResponseEntity<List<Feedback>> searchFeedbacks(@RequestParam String keyword) {
        return ResponseEntity.ok(feedbackService.searchFeedbacks(keyword));
    }

    // GET /api/feedbacks/stats — Get feedback statistics
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Long>> getFeedbackStats() {
        return ResponseEntity.ok(feedbackService.getFeedbackStats());
    }

    // GET /api/feedbacks/range?start=...&end=... — Get feedbacks by date range
    @GetMapping("/range")
    public ResponseEntity<List<Feedback>> getFeedbacksByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return ResponseEntity.ok(feedbackService.getFeedbacksByDateRange(start, end));
    }

    // PUT /api/feedbacks/{id} — Update feedback
    @PutMapping("/{id}")
    public ResponseEntity<Feedback> updateFeedback(
            @PathVariable Long id,
            @Valid @RequestBody Feedback feedback) {
        try {
            return ResponseEntity.ok(feedbackService.updateFeedback(id, feedback));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // PATCH /api/feedbacks/{id}/status — Update status only
    @PatchMapping("/{id}/status")
    public ResponseEntity<Feedback> updateStatus(
            @PathVariable Long id,
            @RequestParam FeedbackStatus status) {
        try {
            return ResponseEntity.ok(feedbackService.updateFeedbackStatus(id, status));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /api/feedbacks/{id} — Delete feedback
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFeedback(@PathVariable Long id) {
        try {
            feedbackService.deleteFeedback(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
