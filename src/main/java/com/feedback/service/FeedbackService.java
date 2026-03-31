package com.feedback.service;

import com.feedback.entity.Feedback;
import com.feedback.entity.Feedback.FeedbackStatus;
import com.feedback.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@Transactional
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;

    @Autowired
    public FeedbackService(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    // Create
    public Feedback submitFeedback(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }

    // Read all
    @Transactional(readOnly = true)
    public List<Feedback> getAllFeedbacks() {
        return feedbackRepository.findAllByOrderByCreatedAtDesc();
    }

    // Read by ID
    @Transactional(readOnly = true)
    public Optional<Feedback> getFeedbackById(Long id) {
        return feedbackRepository.findById(id);
    }

    // Read by status
    @Transactional(readOnly = true)
    public List<Feedback> getFeedbacksByStatus(FeedbackStatus status) {
        return feedbackRepository.findByStatus(status);
    }

    // Read by email
    @Transactional(readOnly = true)
    public List<Feedback> getFeedbacksByEmail(String email) {
        return feedbackRepository.findByEmailIgnoreCase(email);
    }

    // Search by keyword
    @Transactional(readOnly = true)
    public List<Feedback> searchFeedbacks(String keyword) {
        return feedbackRepository.searchByKeyword(keyword);
    }

    // Update status
    public Feedback updateFeedbackStatus(Long id, FeedbackStatus status) {
        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback not found with id: " + id));
        feedback.setStatus(status);
        return feedbackRepository.save(feedback);
    }

    // Update feedback
    public Feedback updateFeedback(Long id, Feedback updatedFeedback) {
        Feedback existing = feedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback not found with id: " + id));
        existing.setName(updatedFeedback.getName());
        existing.setEmail(updatedFeedback.getEmail());
        existing.setMessage(updatedFeedback.getMessage());
        return feedbackRepository.save(existing);
    }

    // Delete
    public void deleteFeedback(Long id) {
        if (!feedbackRepository.existsById(id)) {
            throw new RuntimeException("Feedback not found with id: " + id);
        }
        feedbackRepository.deleteById(id);
    }

    // Stats
    @Transactional(readOnly = true)
    public Map<String, Long> getFeedbackStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("total", feedbackRepository.count());
        stats.put("pending", feedbackRepository.countByStatus(FeedbackStatus.PENDING));
        stats.put("reviewed", feedbackRepository.countByStatus(FeedbackStatus.REVIEWED));
        stats.put("resolved", feedbackRepository.countByStatus(FeedbackStatus.RESOLVED));
        return stats;
    }

    // Date range
    @Transactional(readOnly = true)
    public List<Feedback> getFeedbacksByDateRange(LocalDateTime start, LocalDateTime end) {
        return feedbackRepository.findByCreatedAtBetween(start, end);
    }
}
