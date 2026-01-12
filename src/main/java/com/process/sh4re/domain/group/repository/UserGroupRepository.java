package com.process.sh4re.domain.group.repository;

import com.process.sh4re.domain.group.domain.entity.UserGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserGroupRepository extends JpaRepository<UserGroup, Long> {

    // --- 그룹 기준 조회 ---
    
    // 특정 그룹에 속한 모든 멤버십 조회 (리스트 반환이 안전함)
    List<UserGroup> findAllByGroup_Id(Long groupId);

    // 특정 그룹의 멤버 수 카운트 (develop 브랜치 기능 유지 + 네이밍 통일)
    Long countByGroup_Id(Long groupId);

    
    // --- 멤버십(가입 여부) 상세 처리 ---

    // 특정 그룹과 특정 유저(UserInfo)의 매핑 정보 단건 조회
    Optional<UserGroup> findByGroup_IdAndUserInfo_Id(Long groupId, Long userInfoId);

    // 가입 여부 확인
    boolean existsByGroup_IdAndUserInfo_Id(Long groupId, Long userInfoId);

    // 가입 정보 삭제 (탈퇴 등)
    void deleteByGroup_IdAndUserInfo_Id(Long groupId, Long userInfoId);


    // --- 유저 기준 조회 ---

    // 특정 유저(UserInfo)가 가입한 모든 그룹 조회
    List<UserGroup> findAllByUserInfo_Id(Long userInfoId);

    // (옵션) User의 계정 ID(User_Id)로 가입된 그룹들을 찾고 싶을 경우를 위해 유지
    // develop 브랜치의 의도를 살리되, 1명이 여러 그룹에 속할 수 있으므로 List로 변경
    List<UserGroup> findAllByUserInfo_User_Id(Long userId);

    boolean existsByGroup_Id(Long groupId);

    @Query("""
        SELECT e
        FROM UserGroup e
        WHERE e.group.id = :groupId
          AND e.userInfo.user.id = :userId
    """)
    Optional<UserGroup> findByGroupIdAndUserId(
            @Param("groupId") Long groupId,
            @Param("userId") Long userId
    );

}