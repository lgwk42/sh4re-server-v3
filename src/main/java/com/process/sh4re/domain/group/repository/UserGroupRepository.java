package com.process.sh4re.domain.group.repository;

import com.process.sh4re.domain.group.domain.entity.UserGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserGroupRepository extends JpaRepository<UserGroup, Long> {
    Optional<UserGroup> findByGroup_Id(Long groupId);
    boolean existsByGroup_Id(Long groupId);
    // 이전의 컬렉션 기반 쿼리는 제거되었습니다 — 가입(멤버십) 작업은 각 행(UserGroup) 단위로 처리됩니다
    List<UserGroup> findAllByGroup_Id(Long groupId);
    
        // 가입(멤버십) 관련 쿼리
        Optional<UserGroup> findByGroup_IdAndUserInfo_Id(Long groupId, Long userInfoId);
        boolean existsByGroup_IdAndUserInfo_Id(Long groupId, Long userInfoId);
        void deleteByGroup_IdAndUserInfo_Id(Long groupId, Long userInfoId);
        List<UserGroup> findAllByUserInfo_Id(Long userInfoId);
}
