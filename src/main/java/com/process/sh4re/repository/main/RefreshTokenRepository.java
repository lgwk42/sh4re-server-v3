package com.process.sh4re.repository.main;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.process.sh4re.domain.auth.domain.UserRefreshToken;
import org.springframework.stereotype.Repository;

@Repository
public interface RefreshTokenRepository extends JpaRepository<UserRefreshToken, Long> {
  Optional<UserRefreshToken> findByUsername(String username);
  void deleteByUsername(String username);
}