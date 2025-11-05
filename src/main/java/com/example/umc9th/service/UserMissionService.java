package com.example.umc9th.service;

import com.example.umc9th.dto.MissionStatsDTO;
import com.example.umc9th.dto.UserMissionResponseDTO;
import com.example.umc9th.repository.UserMissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserMissionService {

    private final UserMissionRepository userMissionRepository;

    /**
     * 특정 사용자의 미션 목록 조회 (JOIN 쿼리 사용)
     * 원본 SQL SELECT 쿼리와 동일한 결과
     */
    public List<UserMissionResponseDTO> getUserMissions(Long userId) {
        return userMissionRepository.findUserMissionsByUserId(userId);
    }

    /**
     * 특정 사용자의 미션 목록 조회 (페이징 지원)
     * LIMIT :pageSize OFFSET :offset 구현
     */
    public List<UserMissionResponseDTO> getUserMissionsWithPaging(
            Long userId,
            int page,
            int pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize);
        return userMissionRepository.findUserMissionsByUserIdWithPaging(userId, pageable);
    }

    /**
     * 특정 사용자의 완료/미완료 미션 조회
     */
    public List<UserMissionResponseDTO> getUserMissionsByStatus(
            Long userId,
            Boolean isComplete,
            int page,
            int pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize);
        return userMissionRepository.findUserMissionsByUserIdAndIsComplete(
                userId, isComplete, pageable);
    }

    /**
     * 특정 사용자의 특정 가게 미션 조회
     */
    public List<UserMissionResponseDTO> getUserMissionsByRestaurant(
            Long userId,
            Long restaurantId) {
        return userMissionRepository.findUserMissionsByUserIdAndRestaurantId(
                userId, restaurantId);
    }

    /**
     * 사용자의 전체 미션 개수 조회
     */
    public Long getUserMissionCount(Long userId) {
        return userMissionRepository.countByUserId(userId);
    }

    /**
     * 사용자의 완료된 미션 개수 조회
     */
    public Long getCompletedMissionCount(Long userId) {
        return userMissionRepository.countCompletedMissionsByUserId(userId);
    }

    /**
     * 사용자의 미션 완료율 조회 (백분율)
     */
    public Double getMissionCompletionRate(Long userId) {
        Long totalCount = userMissionRepository.countByUserId(userId);
        if (totalCount == 0) {
            return 0.0;
        }
        Long completedCount = userMissionRepository.countCompletedMissionsByUserId(userId);
        return (completedCount.doubleValue() / totalCount.doubleValue()) * 100.0;
    }

    // ========== 원본 SQL COUNT 쿼리 구현 ==========

    /**
     * 전체 미션 수 조회 (@Query 어노테이션 사용)
     * 원본 SQL: SELECT COUNT(*) AS totalMissions FROM user_mission WHERE user_id = :userId
     */
    public Long getTotalMissionsWithQuery(Long userId) {
        return userMissionRepository.countByUserId(userId);
    }

    /**
     * 전체 미션 수 조회 (메서드 이름으로 쿼리 생성)
     * 원본 SQL: SELECT COUNT(*) AS totalMissions FROM user_mission WHERE user_id = :userId
     */
    public Long getTotalMissionsWithMethodName(Long userId) {
        return userMissionRepository.countByUser_Id(userId);
    }

    /**
     * 완료한 미션 수 조회 (@Query 어노테이션 사용)
     * 원본 SQL: SELECT COUNT(*) AS completedMissions FROM user_mission WHERE user_id = :userId AND isComplete = TRUE
     */
    public Long getCompletedMissionsWithQuery(Long userId) {
        return userMissionRepository.countCompletedMissionsByUserId(userId);
    }

    /**
     * 완료한 미션 수 조회 (메서드 이름으로 쿼리 생성)
     * 원본 SQL: SELECT COUNT(*) AS completedMissions FROM user_mission WHERE user_id = :userId AND isComplete = TRUE
     */
    public Long getCompletedMissionsWithMethodName(Long userId) {
        return userMissionRepository.countByUser_IdAndIsComplete(userId, true);
    }

    /**
     * 미완료 미션 수 조회 (@Query 어노테이션 사용)
     */
    public Long getIncompleteMissionsWithQuery(Long userId) {
        return userMissionRepository.countIncompleteMissionsByUserId(userId);
    }

    /**
     * 미완료 미션 수 조회 (메서드 이름으로 쿼리 생성)
     */
    public Long getIncompleteMissionsWithMethodName(Long userId) {
        return userMissionRepository.countByUser_IdAndIsCompleteFalse(userId);
    }

    /**
     * 사용자의 미션 통계 종합 조회
     * 전체 미션 수, 완료한 미션 수, 미완료 미션 수, 완료율을 한번에 반환
     */
    public MissionStatsDTO getMissionStats(Long userId) {
        Long totalMissions = userMissionRepository.countByUserId(userId);
        Long completedMissions = userMissionRepository.countCompletedMissionsByUserId(userId);
        return MissionStatsDTO.of(userId, totalMissions, completedMissions);
    }
}
