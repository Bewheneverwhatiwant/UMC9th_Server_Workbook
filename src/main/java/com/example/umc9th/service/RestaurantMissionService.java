package com.example.umc9th.service;

import com.example.umc9th.dto.RestaurantMissionResponseDTO;
import com.example.umc9th.repository.RestaurantMissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RestaurantMissionService {

    private final RestaurantMissionRepository restaurantMissionRepository;

    /**
     * 지역별 활성 미션 조회 (페이징 지원)
     * 원본 SQL 쿼리와 동일한 기능
     * - 지역 필터 (LIKE '%지역명%')
     * - 만료되지 않은 미션 (expireDate >= CURDATE())
     * - 만료일 오름차순 정렬
     * - 페이징 (LIMIT, OFFSET)
     */
    public List<RestaurantMissionResponseDTO> getActiveMissionsByLocation(
            String selectedLocation,
            int page,
            int pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize);
        LocalDate currentDate = LocalDate.now();
        return restaurantMissionRepository.findActiveMissionsByLocation(
                selectedLocation, currentDate, pageable);
    }

    /**
     * 지역별 활성 미션 조회 (페이징 없음)
     */
    public List<RestaurantMissionResponseDTO> getActiveMissionsByLocationWithoutPaging(
            String selectedLocation) {
        LocalDate currentDate = LocalDate.now();
        return restaurantMissionRepository.findActiveMissionsByLocationWithoutPaging(
                selectedLocation, currentDate);
    }

    /**
     * 모든 활성 미션 조회 (지역 필터 없음)
     */
    public List<RestaurantMissionResponseDTO> getAllActiveMissions(
            int page,
            int pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize);
        LocalDate currentDate = LocalDate.now();
        return restaurantMissionRepository.findAllActiveMissions(currentDate, pageable);
    }

    /**
     * 특정 카테고리의 활성 미션 조회
     */
    public List<RestaurantMissionResponseDTO> getActiveMissionsByCategory(
            String category,
            int page,
            int pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize);
        LocalDate currentDate = LocalDate.now();
        return restaurantMissionRepository.findActiveMissionsByCategory(
                category, currentDate, pageable);
    }

    /**
     * 지역 + 카테고리 조합 필터
     */
    public List<RestaurantMissionResponseDTO> getActiveMissionsByLocationAndCategory(
            String selectedLocation,
            String category,
            int page,
            int pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize);
        LocalDate currentDate = LocalDate.now();
        return restaurantMissionRepository.findActiveMissionsByLocationAndCategory(
                selectedLocation, category, currentDate, pageable);
    }

    /**
     * 특정 지역의 활성 미션 개수 조회
     */
    public Long countActiveMissionsByLocation(String selectedLocation) {
        LocalDate currentDate = LocalDate.now();
        return restaurantMissionRepository.countActiveMissionsByLocation(
                selectedLocation, currentDate);
    }

    /**
     * 특정 가게의 활성 미션 조회
     */
    public List<RestaurantMissionResponseDTO> getActiveMissionsByRestaurant(Long restaurantId) {
        LocalDate currentDate = LocalDate.now();
        return restaurantMissionRepository.findActiveMissionsByRestaurant(
                restaurantId, currentDate);
    }
}
