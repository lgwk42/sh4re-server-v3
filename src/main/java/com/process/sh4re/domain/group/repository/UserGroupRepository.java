package com.process.sh4re.domain.group.repository;

import com.process.sh4re.domain.group.domain.entity.UserGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserGroupRepository extends JpaRepository<UserGroup, Long> {
    Optional<UserGroup> findByUserInfo_User_Id(Long userId);
}
