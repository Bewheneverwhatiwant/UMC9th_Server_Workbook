package com.example.umc9th.service;

import com.example.umc9th.domain.User;
import com.example.umc9th.dto.UserResponseDTO;
import com.example.umc9th.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;

    /**
     * 사용자 ID로 사용자 조회 (SELECT 쿼리에 해당)
     * 메서드 이름 쿼리 사용
     */
    public UserResponseDTO getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자입니다. ID: " + userId));
        return UserResponseDTO.from(user);
    }

    /**
     * 사용자 ID로 사용자 조회 (@Query 어노테이션 사용)
     * JPQL의 DTO Projection 사용하여 필요한 필드만 조회
     */
    public UserResponseDTO getUserByIdWithQuery(Long userId) {
        return userRepository.findUserDtoById(userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자입니다. ID: " + userId));
    }

    /**
     * 이메일로 사용자 조회
     */
    public UserResponseDTO getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자입니다. Email: " + email));
        return UserResponseDTO.from(user);
    }

    /**
     * 닉네임으로 사용자 조회
     */
    public UserResponseDTO getUserByNickname(String nickname) {
        User user = userRepository.findByNickname(nickname)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자입니다. Nickname: " + nickname));
        return UserResponseDTO.from(user);
    }

    /**
     * 전화번호로 사용자 조회
     */
    public UserResponseDTO getUserByPhone(String phone) {
        User user = userRepository.findByPhone(phone)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자입니다. Phone: " + phone));
        return UserResponseDTO.from(user);
    }

    /**
     * 활성 사용자 조회 (삭제되지 않은 사용자만)
     */
    public UserResponseDTO getActiveUser(Long userId) {
        User user = userRepository.findActiveUserById(userId)
                .orElseThrow(() -> new IllegalArgumentException("활성화된 사용자가 아닙니다. ID: " + userId));
        return UserResponseDTO.from(user);
    }

    /**
     * 전화번호 인증 완료된 사용자 조회
     */
    public UserResponseDTO getVerifiedUser(Long userId) {
        User user = userRepository.findVerifiedUserById(userId)
                .orElseThrow(() -> new IllegalArgumentException("전화번호 인증이 완료되지 않은 사용자입니다. ID: " + userId));
        return UserResponseDTO.from(user);
    }

    /**
     * 특정 포인트 이상 보유한 사용자 수 조회
     */
    public Long countUsersWithMinPoint(Integer minPoint) {
        return userRepository.countUsersWithMinPoint(minPoint);
    }
}
