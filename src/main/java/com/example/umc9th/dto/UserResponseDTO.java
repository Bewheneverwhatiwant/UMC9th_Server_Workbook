package com.example.umc9th.dto;

import com.example.umc9th.domain.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDTO {

    private Long id;
    private String nickname;
    private String email;
    private String phone;
    private Boolean isPhoneVerify;
    private Integer point;

    public static UserResponseDTO from(User user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .nickname(user.getNickname())
                .email(user.getEmail())
                .phone(user.getPhone())
                .isPhoneVerify(user.getIsPhoneVerify())
                .point(user.getPoint())
                .build();
    }
}
