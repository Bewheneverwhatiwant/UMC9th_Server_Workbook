package com.example.umc9th.repository;

import com.example.umc9th.domain.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    // 메서드 이름으로 쿼리 생성 - 특정 가게의 리뷰 조회
    List<Review> findByRestaurantId(Long restaurantId);

    // 메서드 이름으로 쿼리 생성 - 특정 사용자의 리뷰 조회
    List<Review> findByUserId(Long userId);

    // 메서드 이름으로 쿼리 생성 - 특정 별점 이상의 리뷰 조회
    List<Review> findByRankGreaterThanEqual(Integer rank);

    // @Query 어노테이션 - 특정 가게의 평균 별점 조회
    @Query("SELECT AVG(r.rank) FROM Review r WHERE r.restaurant.id = :restaurantId")
    Double findAverageRankByRestaurantId(@Param("restaurantId") Long restaurantId);

    // @Query 어노테이션 - 특정 가게의 리뷰 개수 조회
    @Query("SELECT COUNT(r) FROM Review r WHERE r.restaurant.id = :restaurantId")
    Long countByRestaurantId(@Param("restaurantId") Long restaurantId);

    // @Query 어노테이션 - 특정 사용자가 특정 가게에 작성한 리뷰 조회
    @Query("SELECT r FROM Review r WHERE r.user.id = :userId AND r.restaurant.id = :restaurantId")
    List<Review> findByUserIdAndRestaurantId(@Param("userId") Long userId, @Param("restaurantId") Long restaurantId);

    // @Query 어노테이션 - 최근 리뷰 조회 (페이징)
    @Query("SELECT r FROM Review r WHERE r.restaurant.id = :restaurantId ORDER BY r.createdAt DESC")
    List<Review> findRecentReviewsByRestaurantId(@Param("restaurantId") Long restaurantId);
}
