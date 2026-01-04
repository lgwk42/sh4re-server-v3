package com.process.sh4re.domain.code.repository;

import com.process.sh4re.domain.code.domain.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    @Query("""
        select c
        from Comment c
        left join fetch c.user
        where c.code.id = :codeId
        order by c.createdAt asc
    """)
    List<Comment> findAllByCodeId(@Param("codeId") Long codeId);
}
