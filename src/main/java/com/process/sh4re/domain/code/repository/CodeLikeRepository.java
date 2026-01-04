package com.process.sh4re.domain.code.repository;

import com.process.sh4re.domain.code.domain.entity.CodeLike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CodeLikeRepository extends JpaRepository<CodeLike, Long> {

    Optional<CodeLike> findByCode_IdAndUser_Id(Long codeId, Long userId);

    boolean existsByCode_IdAndUser_Id(Long codeId, Long userId);
}