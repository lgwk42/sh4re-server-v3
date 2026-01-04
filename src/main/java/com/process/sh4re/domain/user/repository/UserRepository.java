package com.process.sh4re.domain.user.repository;

import java.util.Optional;

import com.process.sh4re.domain.user.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // 유저 조회 - username
    Optional<User> findUserByUsername(String username);
    // 유저가 존재하는지 확인 - username
    boolean existsUserByUsername(String username);
    // 유저가 존재하는지 확인 - email
    boolean existsUserByEmail(String email);
}
