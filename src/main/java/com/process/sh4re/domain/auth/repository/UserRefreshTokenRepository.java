package com.process.sh4re.domain.auth.repository;

import com.process.sh4re.domain.auth.domain.entity.UserRefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRefreshTokenRepository extends JpaRepository<UserRefreshToken, Long> {
    // 토큰 삭제 - username
    void deleteUserRefreshTokenById(Long id);
}
