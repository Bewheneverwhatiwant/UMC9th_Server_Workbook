package com.example.umc9th.repository;

import com.example.umc9th.domain.RestaurantMission;
import com.example.umc9th.dto.RestaurantMissionResponseDTO;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface RestaurantMissionRepository extends JpaRepository<RestaurantMission, Long> {

    // 메서드 이름으로 쿼리 생성 - 만료 날짜 이후의 미션 조회 (활성 미션)
    List<RestaurantMission> findByExpireDateGreaterThanEqual(LocalDate date);

    // 메서드 이름으로 쿼리 생성 - 특정 가게의 활성 미션 조회
    List<RestaurantMission> findByRestaurantIdAndExpireDateGreaterThanEqual(Long restaurantId, LocalDate date);

    // 메서드 이름으로 쿼리 생성 - 만료일 기준 정렬
    List<RestaurantMission> findByExpireDateGreaterThanEqualOrderByExpireDateAsc(LocalDate date);

    // @Query 어노테이션 - 지역별 활성 미션 조회 (복잡한 JOIN 쿼리)
    // 원본 SQL과 동일한 구조: restaurant_mission + mission + restaurant + location 조인
    @Query("SELECT new com.example.umc9th.dto.RestaurantMissionResponseDTO(" +
           "m.id, " +                    // missionId
           "r.id, " +                    // restaurantId
           "r.name, " +                  // restaurantName
           "r.category, " +              // restaurantCategory
           "r.address, " +               // restaurantAddress
           "rm.expireDate, " +           // expireDate
           "m.money, " +                 // conditionMoney
           "m.point) " +                 // rewardPoint
           "FROM RestaurantMission rm " +
           "JOIN rm.mission m " +
           "JOIN rm.restaurant r " +
           "WHERE r.address LIKE CONCAT('%', :selectedLocation, '%') " +
           "AND rm.expireDate >= :currentDate " +
           "ORDER BY rm.expireDate ASC")
    List<RestaurantMissionResponseDTO> findActiveMissionsByLocation(
            @Param("selectedLocation") String selectedLocation,
            @Param("currentDate") LocalDate currentDate,
            Pageable pageable);

    // @Query 어노테이션 - 지역별 활성 미션 조회 (페이징 없는 버전)
    @Query("SELECT new com.example.umc9th.dto.RestaurantMissionResponseDTO(" +
           "m.id, " +
           "r.id, " +
           "r.name, " +
           "r.category, " +
           "r.address, " +
           "rm.expireDate, " +
           "m.money, " +
           "m.point) " +
           "FROM RestaurantMission rm " +
           "JOIN rm.mission m " +
           "JOIN rm.restaurant r " +
           "WHERE r.address LIKE CONCAT('%', :selectedLocation, '%') " +
           "AND rm.expireDate >= :currentDate " +
           "ORDER BY rm.expireDate ASC")
    List<RestaurantMissionResponseDTO> findActiveMissionsByLocationWithoutPaging(
            @Param("selectedLocation") String selectedLocation,
            @Param("currentDate") LocalDate currentDate);

    // @Query 어노테이션 - 모든 활성 미션 조회 (지역 필터 없음)
    @Query("SELECT new com.example.umc9th.dto.RestaurantMissionResponseDTO(" +
           "m.id, " +
           "r.id, " +
           "r.name, " +
           "r.category, " +
           "r.address, " +
           "rm.expireDate, " +
           "m.money, " +
           "m.point) " +
           "FROM RestaurantMission rm " +
           "JOIN rm.mission m " +
           "JOIN rm.restaurant r " +
           "WHERE rm.expireDate >= :currentDate " +
           "ORDER BY rm.expireDate ASC")
    List<RestaurantMissionResponseDTO> findAllActiveMissions(
            @Param("currentDate") LocalDate currentDate,
            Pageable pageable);

    // @Query 어노테이션 - 특정 카테고리의 활성 미션 조회
    @Query("SELECT new com.example.umc9th.dto.RestaurantMissionResponseDTO(" +
           "m.id, " +
           "r.id, " +
           "r.name, " +
           "r.category, " +
           "r.address, " +
           "rm.expireDate, " +
           "m.money, " +
           "m.point) " +
           "FROM RestaurantMission rm " +
           "JOIN rm.mission m " +
           "JOIN rm.restaurant r " +
           "WHERE r.category = :category " +
           "AND rm.expireDate >= :currentDate " +
           "ORDER BY rm.expireDate ASC")
    List<RestaurantMissionResponseDTO> findActiveMissionsByCategory(
            @Param("category") String category,
            @Param("currentDate") LocalDate currentDate,
            Pageable pageable);

    // @Query 어노테이션 - 지역 + 카테고리 조합 필터
    @Query("SELECT new com.example.umc9th.dto.RestaurantMissionResponseDTO(" +
           "m.id, " +
           "r.id, " +
           "r.name, " +
           "r.category, " +
           "r.address, " +
           "rm.expireDate, " +
           "m.money, " +
           "m.point) " +
           "FROM RestaurantMission rm " +
           "JOIN rm.mission m " +
           "JOIN rm.restaurant r " +
           "WHERE r.address LIKE CONCAT('%', :selectedLocation, '%') " +
           "AND r.category = :category " +
           "AND rm.expireDate >= :currentDate " +
           "ORDER BY rm.expireDate ASC")
    List<RestaurantMissionResponseDTO> findActiveMissionsByLocationAndCategory(
            @Param("selectedLocation") String selectedLocation,
            @Param("category") String category,
            @Param("currentDate") LocalDate currentDate,
            Pageable pageable);

    // @Query 어노테이션 - 특정 지역의 활성 미션 개수
    @Query("SELECT COUNT(rm) FROM RestaurantMission rm " +
           "JOIN rm.restaurant r " +
           "WHERE r.address LIKE CONCAT('%', :selectedLocation, '%') " +
           "AND rm.expireDate >= :currentDate")
    Long countActiveMissionsByLocation(
            @Param("selectedLocation") String selectedLocation,
            @Param("currentDate") LocalDate currentDate);

    // @Query 어노테이션 - 특정 가게의 활성 미션 조회
    @Query("SELECT new com.example.umc9th.dto.RestaurantMissionResponseDTO(" +
           "m.id, " +
           "r.id, " +
           "r.name, " +
           "r.category, " +
           "r.address, " +
           "rm.expireDate, " +
           "m.money, " +
           "m.point) " +
           "FROM RestaurantMission rm " +
           "JOIN rm.mission m " +
           "JOIN rm.restaurant r " +
           "WHERE r.id = :restaurantId " +
           "AND rm.expireDate >= :currentDate " +
           "ORDER BY rm.expireDate ASC")
    List<RestaurantMissionResponseDTO> findActiveMissionsByRestaurant(
            @Param("restaurantId") Long restaurantId,
            @Param("currentDate") LocalDate currentDate);
}
