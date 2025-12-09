package com.mycoliving.matchingservice.Domain.Entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

/**
 * MatchingScore entity - represents compatibility score between user and ad
 */
@Entity
@Table(name = "matching_scores")
public class MatchingScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId; // Reference to user-service

    @Column(nullable = false)
    private Long adId; // Reference to ad-service

    @Column(nullable = false)
    private Double score; // Matching score (0.0 to 100.0)

    @Column(columnDefinition = "TEXT")
    private String details; // JSON or text with matching details

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    // Default constructor
    public MatchingScore() {
    }

    // Parameterized constructor
    public MatchingScore(Long userId, Long adId, Double score, String details) {
        this.userId = userId;
        this.adId = adId;
        this.score = score;
        this.details = details;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getAdId() {
        return adId;
    }

    public void setAdId(Long adId) {
        this.adId = adId;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
