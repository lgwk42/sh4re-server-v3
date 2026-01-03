package com.process.sh4re.domain.assignment.repository;

import com.process.sh4re.domain.assignment.domain.entity.MySubmission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MySubmissionRepository extends JpaRepository<MySubmission, Long> {
    Optional<MySubmission> findByAssignmentIdAndActorId(Long assignmentId, Long actorId);
}
