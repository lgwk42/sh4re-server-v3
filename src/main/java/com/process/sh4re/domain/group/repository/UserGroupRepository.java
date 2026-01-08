package com.process.sh4re.domain.group.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.process.sh4re.domain.group.domain.entity.UserGroup;
import com.process.sh4re.domain.user.domain.entity.UserInfo;

@Repository
public interface UserGroupRepository extends JpaRepository<UserGroup, Long> {
    Optional<UserGroup> findByGroupIdAndUserInfo(Long groupId, UserInfo userInfo);
    boolean existsByGroupIdAndUserInfo(Long groupId, UserInfo userInfo);
    Long countByGroupId(Long groupId);
    void deleteByGroupIdAndUserInfoId(Long groupId, Long userInfoId);

    // N+1 문제 해결용: 그룹에 속한 모든 UserGroup 조회
    List<UserGroup> findAllByGroupId(Long groupId);
}
