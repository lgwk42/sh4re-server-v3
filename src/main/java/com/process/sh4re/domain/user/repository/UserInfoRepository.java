package com.process.sh4re.domain.user.repository;

import com.process.sh4re.domain.user.domain.entity.UserInfo;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UserInfoRepository extends JpaRepository<UserInfo, Long> {

    Optional<UserInfo> findAllByUser_IdAndGrade(Long userId, Integer grade);
}
