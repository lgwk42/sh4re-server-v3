package com.process.sh4re.domain.code.repository;

import com.process.sh4re.domain.code.domain.entity.Code;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CodeRepository extends JpaRepository<Code, Long> {

    @Modifying(clearAutomatically = true)
    @Query("UPDATE Code c SET c.likeCount = c.likeCount + 1 WHERE c.id = :codeId")
    int increaseLikeCount(@Param("codeId") Long codeId);

    @Modifying(clearAutomatically = true)
    @Query("UPDATE Code c SET c.likeCount = c.likeCount - 1 WHERE c.id = :codeId AND c.likeCount > 0")
    int decreaseLikeCount(@Param("codeId") Long codeId);

    @Query("SELECT c FROM Code c " +
            "LEFT JOIN FETCH c.subject s " +
            "LEFT JOIN FETCH c.user u " +
            "WHERE (:subjectId IS NULL OR c.subject.id = :subjectId) " +
            "AND (:authorId IS NULL OR c.user.id = :authorId) " +
            "AND (:isHidden IS NULL OR c.isHidden = :isHidden OR c.user.id = :currentUserId) " +
            "ORDER BY " +
            "CASE WHEN :sortType = 'POPULAR' THEN c.likeCount END DESC, " +
            "CASE WHEN :sortType = 'RECENT' THEN c.createdAt END DESC, " +
            "c.id DESC")
    List<Code> findCodesWithFilters(
            @Param("subjectId") Long subjectId,
            @Param("authorId") Long authorId,
            @Param("isHidden") Boolean isHidden,
            @Param("currentUserId") Long currentUserId,
            @Param("sortType") String sortType
    );
}