package com.example.umc9th.service;

import com.example.umc9th.domain.Restaurant;
import com.example.umc9th.domain.Review;
import com.example.umc9th.domain.User;
import com.example.umc9th.dto.ReviewRequestDTO;
import com.example.umc9th.dto.ReviewResponseDTO;
import com.example.umc9th.repository.RestaurantRepository;
import com.example.umc9th.repository.ReviewRepository;
import com.example.umc9th.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final RestaurantRepository restaurantRepository;

    /**
     * 리뷰 작성 (INSERT 쿼리에 해당)
     * JPA save() 메서드를 사용하여 엔티티를 저장
     */
    @Transactional
    public ReviewResponseDTO createReview(ReviewRequestDTO requestDTO) {
        // 사용자 조회
        User user = userRepository.findById(requestDTO.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자입니다. ID: " + requestDTO.getUserId()));

        // 가게 조회
        Restaurant restaurant = restaurantRepository.findById(requestDTO.getRestaurantId())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 가게입니다. ID: " + requestDTO.getRestaurantId()));

        // 리뷰 엔티티 생성
        Review review = Review.builder()
                .user(user)
                .restaurant(restaurant)
                .rank(requestDTO.getRank())
                .content(requestDTO.getContent())
                // createdAt은 @CreationTimestamp로 자동 설정
                // comments는 null (초기값)
                .build();

        // 저장 (INSERT)
        Review savedReview = reviewRepository.save(review);

        return ReviewResponseDTO.from(savedReview);
    }

    /**
     * 특정 가게의 리뷰 목록 조회
     */
    public List<ReviewResponseDTO> getReviewsByRestaurant(Long restaurantId) {
        List<Review> reviews = reviewRepository.findByRestaurantId(restaurantId);
        return reviews.stream()
                .map(ReviewResponseDTO::from)
                .collect(Collectors.toList());
    }

    /**
     * 특정 사용자의 리뷰 목록 조회
     */
    public List<ReviewResponseDTO> getReviewsByUser(Long userId) {
        List<Review> reviews = reviewRepository.findByUserId(userId);
        return reviews.stream()
                .map(ReviewResponseDTO::from)
                .collect(Collectors.toList());
    }

    /**
     * 특정 가게의 평균 별점 조회
     */
    public Double getAverageRank(Long restaurantId) {
        Double average = reviewRepository.findAverageRankByRestaurantId(restaurantId);
        return average != null ? average : 0.0;
    }

    /**
     * 특정 가게의 리뷰 개수 조회
     */
    public Long getReviewCount(Long restaurantId) {
        return reviewRepository.countByRestaurantId(restaurantId);
    }

    /**
     * 리뷰 단건 조회
     */
    public ReviewResponseDTO getReview(Long reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 리뷰입니다. ID: " + reviewId));
        return ReviewResponseDTO.from(review);
    }

    /**
     * 최근 리뷰 조회
     */
    public List<ReviewResponseDTO> getRecentReviews(Long restaurantId) {
        List<Review> reviews = reviewRepository.findRecentReviewsByRestaurantId(restaurantId);
        return reviews.stream()
                .map(ReviewResponseDTO::from)
                .collect(Collectors.toList());
    }
}
