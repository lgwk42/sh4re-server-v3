package com.process.sh4re.domain.group.repository;

import com.process.sh4re.domain.group.domain.entity.UserGroup;
import com.process.sh4re.domain.user.domain.entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserGroupRepository extends JpaRepository<UserGroup, Long> {
    Optional<UserGroup> findByGroupIdAndUserInfo(Long groupId, UserInfo userInfo);
    boolean existsByGroupIdAndUserInfo(Long groupId, UserInfo userInfo);
}
