package com.process.sh4re.domain.code.repository;

import com.process.sh4re.domain.code.domain.CodeLike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CodeLikeRepository extends JpaRepository<CodeLike, Long> {
    Optional<CodeLike> findByCodeIdAndUserId(Long codeId, Long userId);

    Long countByCodeId(Long codeId);

    boolean existsByCodeIdAndUserId(Long codeId, Long userId);
}