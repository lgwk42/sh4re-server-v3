package com.process.sh4re.domain.code.repository;

import com.process.sh4re.domain.code.domain.entity.Code;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface CodeRepository extends JpaRepository<Code, Long> {

    @Modifying(clearAutomatically = true)
    @Query("UPDATE Code c SET c.likeCount = c.likeCount + 1 WHERE c.codeId = :codeId")
    int increaseLikeCount(@Param("codeId") Long codeId);

    @Modifying(clearAutomatically = true)
    @Query("UPDATE Code c SET c.likeCount = c.likeCount - 1 WHERE c.codeId = :codeId AND c.likeCount > 0")
    int decreaseLikeCount(@Param("codeId") Long codeId);
}