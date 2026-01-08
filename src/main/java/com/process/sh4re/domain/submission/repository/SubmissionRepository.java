package com.process.sh4re.domain.submission.repository;

import com.process.sh4re.domain.submission.domain.entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    Optional<Submission> findByUserInfo_User_IdAndGroupAssignment_Id(Long userId, Long groupAssignmentId);
}
