package com.process.sh4re.domain.group.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.process.sh4re.domain.group.domain.entity.UserGroup;
import com.process.sh4re.domain.user.domain.entity.UserInfo;

@Repository
public interface UserGroupRepository extends JpaRepository<UserGroup, Long> {
    Optional<UserGroup> findByGroup_IdAndUserInfo_User_Id(Long groupId, Long userId);
    boolean existsByGroupIdAndUserInfo(Long groupId, UserInfo userInfo);
    Long countByGroupId(Long groupId);
    void deleteByGroupIdAndUserInfoId(Long groupId, Long userInfoId);
    Optional<UserGroup> findByUserInfo_User_Id(Long userId);
}
