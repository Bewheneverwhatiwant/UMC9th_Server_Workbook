package com.example.umc9th.controller;

import com.example.umc9th.dto.MissionStatsDTO;
import com.example.umc9th.dto.UserMissionResponseDTO;
import com.example.umc9th.service.UserMissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-missions")
@RequiredArgsConstructor
public class UserMissionController {

    private final UserMissionService userMissionService;

    /**
     * 특정 사용자의 미션 목록 조회 API (전체)
     * GET /api/user-missions/user/{userId}
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserMissionResponseDTO>> getUserMissions(
            @PathVariable Long userId) {
        List<UserMissionResponseDTO> missions = userMissionService.getUserMissions(userId);
        return ResponseEntity.ok(missions);
    }

    /**
     * 특정 사용자의 미션 목록 조회 API (페이징)
     * GET /api/user-missions/user/{userId}/paging?page=0&pageSize=10
     *
     * 원본 SQL의 LIMIT :pageSize OFFSET :offset 구현
     */
    @GetMapping("/user/{userId}/paging")
    public ResponseEntity<List<UserMissionResponseDTO>> getUserMissionsWithPaging(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        List<UserMissionResponseDTO> missions =
                userMissionService.getUserMissionsWithPaging(userId, page, pageSize);
        return ResponseEntity.ok(missions);
    }

    /**
     * 특정 사용자의 완료/미완료 미션 조회 API
     * GET /api/user-missions/user/{userId}/status?isComplete=true&page=0&pageSize=10
     */
    @GetMapping("/user/{userId}/status")
    public ResponseEntity<List<UserMissionResponseDTO>> getUserMissionsByStatus(
            @PathVariable Long userId,
            @RequestParam Boolean isComplete,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        List<UserMissionResponseDTO> missions =
                userMissionService.getUserMissionsByStatus(userId, isComplete, page, pageSize);
        return ResponseEntity.ok(missions);
    }

    /**
     * 특정 사용자의 특정 가게 미션 조회 API
     * GET /api/user-missions/user/{userId}/restaurant/{restaurantId}
     */
    @GetMapping("/user/{userId}/restaurant/{restaurantId}")
    public ResponseEntity<List<UserMissionResponseDTO>> getUserMissionsByRestaurant(
            @PathVariable Long userId,
            @PathVariable Long restaurantId) {
        List<UserMissionResponseDTO> missions =
                userMissionService.getUserMissionsByRestaurant(userId, restaurantId);
        return ResponseEntity.ok(missions);
    }

    /**
     * 사용자의 전체 미션 개수 조회 API
     * GET /api/user-missions/user/{userId}/count
     */
    @GetMapping("/user/{userId}/count")
    public ResponseEntity<Long> getUserMissionCount(@PathVariable Long userId) {
        Long count = userMissionService.getUserMissionCount(userId);
        return ResponseEntity.ok(count);
    }

    /**
     * 사용자의 완료된 미션 개수 조회 API
     * GET /api/user-missions/user/{userId}/completed-count
     */
    @GetMapping("/user/{userId}/completed-count")
    public ResponseEntity<Long> getCompletedMissionCount(@PathVariable Long userId) {
        Long count = userMissionService.getCompletedMissionCount(userId);
        return ResponseEntity.ok(count);
    }

    /**
     * 사용자의 미션 완료율 조회 API
     * GET /api/user-missions/user/{userId}/completion-rate
     */
    @GetMapping("/user/{userId}/completion-rate")
    public ResponseEntity<Double> getMissionCompletionRate(@PathVariable Long userId) {
        Double rate = userMissionService.getMissionCompletionRate(userId);
        return ResponseEntity.ok(rate);
    }

    // ========== 원본 SQL COUNT 쿼리 API ==========

    /**
     * 전체 미션 수 조회 API (@Query 어노테이션)
     * GET /api/user-missions/user/{userId}/total-with-query
     *
     * 원본 SQL: SELECT COUNT(*) AS totalMissions FROM user_mission WHERE user_id = :userId
     */
    @GetMapping("/user/{userId}/total-with-query")
    public ResponseEntity<Long> getTotalMissionsWithQuery(@PathVariable Long userId) {
        Long count = userMissionService.getTotalMissionsWithQuery(userId);
        return ResponseEntity.ok(count);
    }

    /**
     * 전체 미션 수 조회 API (메서드 이름 쿼리)
     * GET /api/user-missions/user/{userId}/total-with-method
     *
     * 원본 SQL: SELECT COUNT(*) AS totalMissions FROM user_mission WHERE user_id = :userId
     */
    @GetMapping("/user/{userId}/total-with-method")
    public ResponseEntity<Long> getTotalMissionsWithMethodName(@PathVariable Long userId) {
        Long count = userMissionService.getTotalMissionsWithMethodName(userId);
        return ResponseEntity.ok(count);
    }

    /**
     * 완료한 미션 수 조회 API (@Query 어노테이션)
     * GET /api/user-missions/user/{userId}/completed-with-query
     *
     * 원본 SQL: SELECT COUNT(*) AS completedMissions FROM user_mission
     *           WHERE user_id = :userId AND isComplete = TRUE
     */
    @GetMapping("/user/{userId}/completed-with-query")
    public ResponseEntity<Long> getCompletedMissionsWithQuery(@PathVariable Long userId) {
        Long count = userMissionService.getCompletedMissionsWithQuery(userId);
        return ResponseEntity.ok(count);
    }

    /**
     * 완료한 미션 수 조회 API (메서드 이름 쿼리)
     * GET /api/user-missions/user/{userId}/completed-with-method
     *
     * 원본 SQL: SELECT COUNT(*) AS completedMissions FROM user_mission
     *           WHERE user_id = :userId AND isComplete = TRUE
     */
    @GetMapping("/user/{userId}/completed-with-method")
    public ResponseEntity<Long> getCompletedMissionsWithMethodName(@PathVariable Long userId) {
        Long count = userMissionService.getCompletedMissionsWithMethodName(userId);
        return ResponseEntity.ok(count);
    }

    /**
     * 미완료 미션 수 조회 API (@Query 어노테이션)
     * GET /api/user-missions/user/{userId}/incomplete-with-query
     */
    @GetMapping("/user/{userId}/incomplete-with-query")
    public ResponseEntity<Long> getIncompleteMissionsWithQuery(@PathVariable Long userId) {
        Long count = userMissionService.getIncompleteMissionsWithQuery(userId);
        return ResponseEntity.ok(count);
    }

    /**
     * 미완료 미션 수 조회 API (메서드 이름 쿼리)
     * GET /api/user-missions/user/{userId}/incomplete-with-method
     */
    @GetMapping("/user/{userId}/incomplete-with-method")
    public ResponseEntity<Long> getIncompleteMissionsWithMethodName(@PathVariable Long userId) {
        Long count = userMissionService.getIncompleteMissionsWithMethodName(userId);
        return ResponseEntity.ok(count);
    }

    /**
     * 사용자 미션 통계 종합 조회 API
     * GET /api/user-missions/user/{userId}/stats
     *
     * 전체 미션 수, 완료한 미션 수, 미완료 미션 수, 완료율을 한번에 반환
     */
    @GetMapping("/user/{userId}/stats")
    public ResponseEntity<MissionStatsDTO> getMissionStats(@PathVariable Long userId) {
        MissionStatsDTO stats = userMissionService.getMissionStats(userId);
        return ResponseEntity.ok(stats);
    }
}
