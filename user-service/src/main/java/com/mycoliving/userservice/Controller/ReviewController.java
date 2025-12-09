package com.mycoliving.userservice.Controller;

import com.mycoliving.userservice.Domain.DTO.review.ReviewReadDto;
import com.mycoliving.userservice.Domain.Entity.Review;
import com.mycoliving.userservice.Mapper.ReviewMapper;
import com.mycoliving.userservice.Service.IServiceReview;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Review management
 * Provides CRUD operations for user reviews
 */
@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final IServiceReview reviewService;
    private final ReviewMapper reviewMapper;

    @Autowired
    public ReviewController(IServiceReview reviewService, ReviewMapper reviewMapper) {
        this.reviewService = reviewService;
        this.reviewMapper = reviewMapper;
    }

    /**
     * Get all reviews
     * @return List of all reviews
     */
    @GetMapping
    public ResponseEntity<List<ReviewReadDto>> getAllReviews() {
        List<Review> reviews = reviewService.getAllReviews();
        List<ReviewReadDto> reviewDtos = reviews.stream()
                .map(reviewMapper::toReadDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(reviewDtos);
    }

    /**
     * Get review by ID
     * @param id Review ID
     * @return Review details
     */
    @GetMapping("/{id}")
    public ResponseEntity<ReviewReadDto> getReviewById(@PathVariable Long id) {
        Review review = reviewService.getReviewById(id);
        return ResponseEntity.ok(reviewMapper.toReadDto(review));
    }

    /**
     * Create a new review
     * @param reviewDto Review creation data
     * @return Created review
     */
    @PostMapping
    public ResponseEntity<ReviewReadDto> createReview(@Valid @RequestBody ReviewReadDto reviewDto) {
        Review review = reviewMapper.toEntity(reviewDto);
        Review createdReview = reviewService.createReview(review);
        return ResponseEntity.status(HttpStatus.CREATED).body(reviewMapper.toReadDto(createdReview));
    }

    /**
     * Update an existing review
     * @param id Review ID
     * @param reviewDto Updated review data
     * @return Updated review
     */
    @PutMapping("/{id}")
    public ResponseEntity<ReviewReadDto> updateReview(@PathVariable Long id,
                                                        @Valid @RequestBody ReviewReadDto reviewDto) {
        Review review = reviewMapper.toEntity(reviewDto);
        review.setId(id);
        Review updatedReview = reviewService.updateReview(review);
        return ResponseEntity.ok(reviewMapper.toReadDto(updatedReview));
    }

    /**
     * Delete a review
     * @param id Review ID
     * @return No content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long id) {
        reviewService.deleteReview(id);
        return ResponseEntity.noContent().build();
    }
}
