package com.example.umc9th.repository;

import com.example.umc9th.domain.UserMission;
import com.example.umc9th.dto.UserMissionResponseDTO;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserMissionRepository extends JpaRepository<UserMission, Long> {

    // 메서드 이름으로 쿼리 생성 - 특정 사용자의 미션 조회
    List<UserMission> findByUserId(Long userId);

    // 메서드 이름으로 쿼리 생성 - 특정 사용자의 완료된 미션 조회
    List<UserMission> findByUserIdAndIsComplete(Long userId, Boolean isComplete);

    // 메서드 이름으로 쿼리 생성 - 특정 사용자의 미션을 최신순으로 조회
    List<UserMission> findByUserIdOrderByJoinedAtDesc(Long userId);

    // @Query 어노테이션 - 복잡한 JOIN 쿼리 (원본 SQL과 동일한 구조)
    // DTO Projection을 사용하여 필요한 필드만 조회
    @Query("SELECT new com.example.umc9th.dto.UserMissionResponseDTO(" +
           "um.id, " +                    // userMissionId
           "m.id, " +                     // missionId
           "r.id, " +                     // restaurantId
           "r.name, " +                   // restaurantName
           "m.point, " +                  // missionPoint
           "m.money, " +                  // missionMoney
           "rm.expireDate, " +            // expireDate
           "um.isComplete, " +            // isComplete
           "um.joinedAt) " +              // joinedAt
           "FROM UserMission um " +
           "JOIN um.mission m " +
           "JOIN m.restaurantMissions rm " +
           "JOIN rm.restaurant r " +
           "WHERE um.user.id = :userId " +
           "ORDER BY um.joinedAt DESC")
    List<UserMissionResponseDTO> findUserMissionsByUserId(@Param("userId") Long userId);

    // @Query 어노테이션 - 페이징을 지원하는 버전 (LIMIT, OFFSET)
    @Query("SELECT new com.example.umc9th.dto.UserMissionResponseDTO(" +
           "um.id, " +
           "m.id, " +
           "r.id, " +
           "r.name, " +
           "m.point, " +
           "m.money, " +
           "rm.expireDate, " +
           "um.isComplete, " +
           "um.joinedAt) " +
           "FROM UserMission um " +
           "JOIN um.mission m " +
           "JOIN m.restaurantMissions rm " +
           "JOIN rm.restaurant r " +
           "WHERE um.user.id = :userId " +
           "ORDER BY um.joinedAt DESC")
    List<UserMissionResponseDTO> findUserMissionsByUserIdWithPaging(
            @Param("userId") Long userId,
            Pageable pageable);

    // @Query 어노테이션 - 완료 여부로 필터링
    @Query("SELECT new com.example.umc9th.dto.UserMissionResponseDTO(" +
           "um.id, " +
           "m.id, " +
           "r.id, " +
           "r.name, " +
           "m.point, " +
           "m.money, " +
           "rm.expireDate, " +
           "um.isComplete, " +
           "um.joinedAt) " +
           "FROM UserMission um " +
           "JOIN um.mission m " +
           "JOIN m.restaurantMissions rm " +
           "JOIN rm.restaurant r " +
           "WHERE um.user.id = :userId " +
           "AND um.isComplete = :isComplete " +
           "ORDER BY um.joinedAt DESC")
    List<UserMissionResponseDTO> findUserMissionsByUserIdAndIsComplete(
            @Param("userId") Long userId,
            @Param("isComplete") Boolean isComplete,
            Pageable pageable);

    // @Query 어노테이션 - 특정 가게의 미션만 조회
    @Query("SELECT new com.example.umc9th.dto.UserMissionResponseDTO(" +
           "um.id, " +
           "m.id, " +
           "r.id, " +
           "r.name, " +
           "m.point, " +
           "m.money, " +
           "rm.expireDate, " +
           "um.isComplete, " +
           "um.joinedAt) " +
           "FROM UserMission um " +
           "JOIN um.mission m " +
           "JOIN m.restaurantMissions rm " +
           "JOIN rm.restaurant r " +
           "WHERE um.user.id = :userId " +
           "AND r.id = :restaurantId " +
           "ORDER BY um.joinedAt DESC")
    List<UserMissionResponseDTO> findUserMissionsByUserIdAndRestaurantId(
            @Param("userId") Long userId,
            @Param("restaurantId") Long restaurantId);

    // @Query 어노테이션 - 사용자의 미션 개수 조회 (전체 미션 수)
    @Query("SELECT COUNT(um) FROM UserMission um WHERE um.user.id = :userId")
    Long countByUserId(@Param("userId") Long userId);

    // @Query 어노테이션 - 사용자의 완료된 미션 개수 조회 (완료한 미션 수)
    @Query("SELECT COUNT(um) FROM UserMission um " +
           "WHERE um.user.id = :userId AND um.isComplete = true")
    Long countCompletedMissionsByUserId(@Param("userId") Long userId);

    // 메서드 이름으로 쿼리 생성 - 전체 미션 수 (원본 SQL: COUNT(*) WHERE user_id = :userId)
    Long countByUser_Id(Long userId);

    // 메서드 이름으로 쿼리 생성 - 완료한 미션 수 (원본 SQL: COUNT(*) WHERE user_id = :userId AND isComplete = TRUE)
    Long countByUser_IdAndIsComplete(Long userId, Boolean isComplete);

    // @Query 어노테이션 - 미완료 미션 개수 조회
    @Query("SELECT COUNT(um) FROM UserMission um " +
           "WHERE um.user.id = :userId AND um.isComplete = false")
    Long countIncompleteMissionsByUserId(@Param("userId") Long userId);

    // 메서드 이름으로 쿼리 생성 - 미완료 미션 개수
    Long countByUser_IdAndIsCompleteFalse(Long userId);
}
