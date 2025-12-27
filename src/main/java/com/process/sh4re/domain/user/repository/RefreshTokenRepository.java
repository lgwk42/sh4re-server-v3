package com.process.sh4re.domain.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.process.sh4re.domain.auth.domain.entity.UserRefreshToken;
import org.springframework.stereotype.Repository;

@Repository
public interface RefreshTokenRepository extends JpaRepository<UserRefreshToken, Long> {
//    Optional<UserRefreshToken> findByUser_UserUsername(String username);
//
//    void deleteByUser_UserUsername(String username);
}