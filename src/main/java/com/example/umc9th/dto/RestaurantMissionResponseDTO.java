package com.example.umc9th.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantMissionResponseDTO {

    private Long missionId;
    private Long restaurantId;
    private String restaurantName;
    private String restaurantCategory;
    private String restaurantAddress;
    private LocalDate expireDate;
    private Integer conditionMoney;
    private Integer rewardPoint;
}
