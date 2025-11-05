package com.example.umc9th.controller;

import com.example.umc9th.dto.RestaurantMissionResponseDTO;
import com.example.umc9th.service.RestaurantMissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurant-missions")
@RequiredArgsConstructor
public class RestaurantMissionController {

    private final RestaurantMissionService restaurantMissionService;

    /**
     * 지역별 활성 미션 조회 API (페이징)
     * GET /api/restaurant-missions/active/location?location=안암동&page=0&pageSize=10
     *
     * 원본 SQL 쿼리 구현:
     * - 지역 필터: WHERE l.address LIKE CONCAT('%', :selectedLocation, '%')
     * - 활성 미션: AND rm.expireDate >= CURDATE()
     * - 정렬: ORDER BY rm.expireDate ASC
     * - 페이징: LIMIT :pageSize OFFSET :offset
     */
    @GetMapping("/active/location")
    public ResponseEntity<List<RestaurantMissionResponseDTO>> getActiveMissionsByLocation(
            @RequestParam String location,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        List<RestaurantMissionResponseDTO> missions =
                restaurantMissionService.getActiveMissionsByLocation(location, page, pageSize);
        return ResponseEntity.ok(missions);
    }

    /**
     * 지역별 활성 미션 조회 API (페이징 없음)
     * GET /api/restaurant-missions/active/location/{location}/all
     */
    @GetMapping("/active/location/{location}/all")
    public ResponseEntity<List<RestaurantMissionResponseDTO>> getActiveMissionsByLocationAll(
            @PathVariable String location) {
        List<RestaurantMissionResponseDTO> missions =
                restaurantMissionService.getActiveMissionsByLocationWithoutPaging(location);
        return ResponseEntity.ok(missions);
    }

    /**
     * 모든 활성 미션 조회 API (지역 필터 없음)
     * GET /api/restaurant-missions/active?page=0&pageSize=10
     */
    @GetMapping("/active")
    public ResponseEntity<List<RestaurantMissionResponseDTO>> getAllActiveMissions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        List<RestaurantMissionResponseDTO> missions =
                restaurantMissionService.getAllActiveMissions(page, pageSize);
        return ResponseEntity.ok(missions);
    }

    /**
     * 특정 카테고리의 활성 미션 조회 API
     * GET /api/restaurant-missions/active/category?category=한식&page=0&pageSize=10
     */
    @GetMapping("/active/category")
    public ResponseEntity<List<RestaurantMissionResponseDTO>> getActiveMissionsByCategory(
            @RequestParam String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        List<RestaurantMissionResponseDTO> missions =
                restaurantMissionService.getActiveMissionsByCategory(category, page, pageSize);
        return ResponseEntity.ok(missions);
    }

    /**
     * 지역 + 카테고리 조합 필터 API
     * GET /api/restaurant-missions/active/location-category?location=안암동&category=한식&page=0&pageSize=10
     */
    @GetMapping("/active/location-category")
    public ResponseEntity<List<RestaurantMissionResponseDTO>> getActiveMissionsByLocationAndCategory(
            @RequestParam String location,
            @RequestParam String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        List<RestaurantMissionResponseDTO> missions =
                restaurantMissionService.getActiveMissionsByLocationAndCategory(
                        location, category, page, pageSize);
        return ResponseEntity.ok(missions);
    }

    /**
     * 특정 지역의 활성 미션 개수 조회 API
     * GET /api/restaurant-missions/active/location/{location}/count
     */
    @GetMapping("/active/location/{location}/count")
    public ResponseEntity<Long> countActiveMissionsByLocation(@PathVariable String location) {
        Long count = restaurantMissionService.countActiveMissionsByLocation(location);
        return ResponseEntity.ok(count);
    }

    /**
     * 특정 가게의 활성 미션 조회 API
     * GET /api/restaurant-missions/active/restaurant/{restaurantId}
     */
    @GetMapping("/active/restaurant/{restaurantId}")
    public ResponseEntity<List<RestaurantMissionResponseDTO>> getActiveMissionsByRestaurant(
            @PathVariable Long restaurantId) {
        List<RestaurantMissionResponseDTO> missions =
                restaurantMissionService.getActiveMissionsByRestaurant(restaurantId);
        return ResponseEntity.ok(missions);
    }
}
