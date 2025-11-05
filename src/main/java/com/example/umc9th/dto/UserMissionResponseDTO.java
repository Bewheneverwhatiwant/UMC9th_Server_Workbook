package com.example.umc9th.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserMissionResponseDTO {

    private Long userMissionId;
    private Long missionId;
    private Long restaurantId;
    private String restaurantName;
    private Integer missionPoint;
    private Integer missionMoney;
    private LocalDate expireDate;
    private Boolean isComplete;
    private LocalDateTime joinedAt;
}
