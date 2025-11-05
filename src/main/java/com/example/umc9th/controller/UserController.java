package com.example.umc9th.controller;

import com.example.umc9th.dto.UserResponseDTO;
import com.example.umc9th.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * 사용자 ID로 사용자 조회 API (메서드 이름 쿼리 사용)
     * GET /api/users/{userId}
     */
    @GetMapping("/{userId}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long userId) {
        UserResponseDTO response = userService.getUserById(userId);
        return ResponseEntity.ok(response);
    }

    /**
     * 사용자 ID로 사용자 조회 API (@Query 어노테이션 사용)
     * GET /api/users/{userId}/query
     * DTO Projection을 사용하여 필요한 필드만 조회
     */
    @GetMapping("/{userId}/query")
    public ResponseEntity<UserResponseDTO> getUserByIdWithQuery(@PathVariable Long userId) {
        UserResponseDTO response = userService.getUserByIdWithQuery(userId);
        return ResponseEntity.ok(response);
    }

    /**
     * 이메일로 사용자 조회 API
     * GET /api/users/email/{email}
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<UserResponseDTO> getUserByEmail(@PathVariable String email) {
        UserResponseDTO response = userService.getUserByEmail(email);
        return ResponseEntity.ok(response);
    }

    /**
     * 닉네임으로 사용자 조회 API
     * GET /api/users/nickname/{nickname}
     */
    @GetMapping("/nickname/{nickname}")
    public ResponseEntity<UserResponseDTO> getUserByNickname(@PathVariable String nickname) {
        UserResponseDTO response = userService.getUserByNickname(nickname);
        return ResponseEntity.ok(response);
    }

    /**
     * 전화번호로 사용자 조회 API
     * GET /api/users/phone/{phone}
     */
    @GetMapping("/phone/{phone}")
    public ResponseEntity<UserResponseDTO> getUserByPhone(@PathVariable String phone) {
        UserResponseDTO response = userService.getUserByPhone(phone);
        return ResponseEntity.ok(response);
    }

    /**
     * 활성 사용자 조회 API (삭제되지 않은 사용자만)
     * GET /api/users/{userId}/active
     */
    @GetMapping("/{userId}/active")
    public ResponseEntity<UserResponseDTO> getActiveUser(@PathVariable Long userId) {
        UserResponseDTO response = userService.getActiveUser(userId);
        return ResponseEntity.ok(response);
    }

    /**
     * 전화번호 인증 완료된 사용자 조회 API
     * GET /api/users/{userId}/verified
     */
    @GetMapping("/{userId}/verified")
    public ResponseEntity<UserResponseDTO> getVerifiedUser(@PathVariable Long userId) {
        UserResponseDTO response = userService.getVerifiedUser(userId);
        return ResponseEntity.ok(response);
    }

    /**
     * 특정 포인트 이상 보유한 사용자 수 조회 API
     * GET /api/users/count/min-point/{minPoint}
     */
    @GetMapping("/count/min-point/{minPoint}")
    public ResponseEntity<Long> countUsersWithMinPoint(@PathVariable Integer minPoint) {
        Long count = userService.countUsersWithMinPoint(minPoint);
        return ResponseEntity.ok(count);
    }
}
