package com.example.umc9th.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MissionStatsDTO {

    private Long userId;
    private Long totalMissions;
    private Long completedMissions;
    private Long incompleteMissions;
    private Double completionRate;

    public static MissionStatsDTO of(Long userId, Long totalMissions, Long completedMissions) {
        Long incompleteMissions = totalMissions - completedMissions;
        Double completionRate = totalMissions > 0
                ? (completedMissions.doubleValue() / totalMissions.doubleValue()) * 100.0
                : 0.0;

        return MissionStatsDTO.builder()
                .userId(userId)
                .totalMissions(totalMissions)
                .completedMissions(completedMissions)
                .incompleteMissions(incompleteMissions)
                .completionRate(completionRate)
                .build();
    }
}
