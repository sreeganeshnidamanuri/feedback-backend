package com.feedback.repository;

import com.feedback.entity.Feedback;
import com.feedback.entity.Feedback.FeedbackStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {

    List<Feedback> findByStatus(FeedbackStatus status);

    List<Feedback> findByEmailIgnoreCase(String email);

    List<Feedback> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);

    List<Feedback> findAllByOrderByCreatedAtDesc();

    @Query("SELECT f FROM Feedback f WHERE LOWER(f.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(f.message) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Feedback> searchByKeyword(@Param("keyword") String keyword);

    long countByStatus(FeedbackStatus status);
}
