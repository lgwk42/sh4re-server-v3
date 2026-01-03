package com.process.sh4re.domain.assignment.repository;

import com.process.sh4re.domain.assignment.domain.entity.MySubmission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MySubmissionRepository extends JpaRepository<MySubmission, Long> {
    @Query("""
        select ms
        from MySubmission ms
        where ms.assignment.id = :assignmentId
          and ms.actorId = :actorId
          and ms.status <> 'CANCELED'
    """)
    Optional<MySubmission> findByAssignmentIdAndActorId(
            @Param("assignmentId") Long assignmentId,
            @Param("actorId") Long actorId
    );
}
