package com.example.umc9th.repository;

import com.example.umc9th.domain.User;
import com.example.umc9th.dto.UserResponseDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // 메서드 이름으로 쿼리 생성 - 이메일로 사용자 조회
    Optional<User> findByEmail(String email);

    // 메서드 이름으로 쿼리 생성 - ID로 사용자 조회 (기본 제공되는 findById와 동일하지만 명시적)
    Optional<User> findById(Long id);

    // @Query 어노테이션 - 특정 사용자의 기본 정보 조회 (SELECT 구문)
    @Query("SELECT u FROM User u WHERE u.id = :userId")
    Optional<User> findUserById(@Param("userId") Long userId);

    // @Query 어노테이션 - 특정 사용자의 특정 필드만 조회 (DTO Projection)
    @Query("SELECT new com.example.umc9th.dto.UserResponseDTO(" +
           "u.id, u.nickname, u.email, u.phone, u.isPhoneVerify, u.point) " +
           "FROM User u WHERE u.id = :userId")
    Optional<UserResponseDTO> findUserDtoById(@Param("userId") Long userId);

    // 메서드 이름으로 쿼리 생성 - 닉네임으로 사용자 조회
    Optional<User> findByNickname(String nickname);

    // 메서드 이름으로 쿼리 생성 - 전화번호로 사용자 조회
    Optional<User> findByPhone(String phone);

    // @Query 어노테이션 - 삭제되지 않은 사용자 조회
    @Query("SELECT u FROM User u WHERE u.id = :userId AND u.isDeleted = false")
    Optional<User> findActiveUserById(@Param("userId") Long userId);

    // @Query 어노테이션 - 전화번호 인증 완료된 사용자만 조회
    @Query("SELECT u FROM User u WHERE u.id = :userId AND u.isPhoneVerify = true")
    Optional<User> findVerifiedUserById(@Param("userId") Long userId);

    // @Query 어노테이션 - 특정 포인트 이상 보유한 사용자 수 조회
    @Query("SELECT COUNT(u) FROM User u WHERE u.point >= :minPoint")
    Long countUsersWithMinPoint(@Param("minPoint") Integer minPoint);
}
