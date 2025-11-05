package com.example.umc9th.controller;

import com.example.umc9th.dto.ReviewRequestDTO;
import com.example.umc9th.dto.ReviewResponseDTO;
import com.example.umc9th.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    /**
     * 리뷰 작성 API
     * POST /api/reviews
     */
    @PostMapping
    public ResponseEntity<ReviewResponseDTO> createReview(@Valid @RequestBody ReviewRequestDTO requestDTO) {
        ReviewResponseDTO response = reviewService.createReview(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * 리뷰 단건 조회 API
     * GET /api/reviews/{reviewId}
     */
    @GetMapping("/{reviewId}")
    public ResponseEntity<ReviewResponseDTO> getReview(@PathVariable Long reviewId) {
        ReviewResponseDTO response = reviewService.getReview(reviewId);
        return ResponseEntity.ok(response);
    }

    /**
     * 특정 가게의 리뷰 목록 조회 API
     * GET /api/reviews/restaurant/{restaurantId}
     */
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<ReviewResponseDTO>> getReviewsByRestaurant(@PathVariable Long restaurantId) {
        List<ReviewResponseDTO> reviews = reviewService.getReviewsByRestaurant(restaurantId);
        return ResponseEntity.ok(reviews);
    }

    /**
     * 특정 사용자의 리뷰 목록 조회 API
     * GET /api/reviews/user/{userId}
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ReviewResponseDTO>> getReviewsByUser(@PathVariable Long userId) {
        List<ReviewResponseDTO> reviews = reviewService.getReviewsByUser(userId);
        return ResponseEntity.ok(reviews);
    }

    /**
     * 특정 가게의 평균 별점 조회 API
     * GET /api/reviews/restaurant/{restaurantId}/average
     */
    @GetMapping("/restaurant/{restaurantId}/average")
    public ResponseEntity<Double> getAverageRank(@PathVariable Long restaurantId) {
        Double average = reviewService.getAverageRank(restaurantId);
        return ResponseEntity.ok(average);
    }

    /**
     * 특정 가게의 리뷰 개수 조회 API
     * GET /api/reviews/restaurant/{restaurantId}/count
     */
    @GetMapping("/restaurant/{restaurantId}/count")
    public ResponseEntity<Long> getReviewCount(@PathVariable Long restaurantId) {
        Long count = reviewService.getReviewCount(restaurantId);
        return ResponseEntity.ok(count);
    }

    /**
     * 특정 가게의 최근 리뷰 조회 API
     * GET /api/reviews/restaurant/{restaurantId}/recent
     */
    @GetMapping("/restaurant/{restaurantId}/recent")
    public ResponseEntity<List<ReviewResponseDTO>> getRecentReviews(@PathVariable Long restaurantId) {
        List<ReviewResponseDTO> reviews = reviewService.getRecentReviews(restaurantId);
        return ResponseEntity.ok(reviews);
    }
}
