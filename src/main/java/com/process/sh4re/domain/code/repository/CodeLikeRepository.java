package com.process.sh4re.domain.code.repository;

import com.process.sh4re.domain.code.domain.entity.CodeLike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CodeLikeRepository extends JpaRepository<CodeLike, Long> {

//    Optional<CodeLike> findByCode_CodeIdAndUser_UserId(Long codeId, Long userId);
//
//    Long countByCode_CodeId(Long codeId);
//
//    boolean existsByCode_CodeIdAndUser_UserId(Long codeId, Long userId);
}