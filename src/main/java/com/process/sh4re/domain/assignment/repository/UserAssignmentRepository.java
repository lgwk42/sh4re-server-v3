package com.process.sh4re.domain.assignment.repository;

import com.process.sh4re.domain.assignment.domain.entity.UserAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserAssignmentRepository extends JpaRepository<UserAssignment, Long> {
    @Query("SELECT ua FROM UserAssignment ua " +
            "JOIN FETCH ua.classAssignment ca " +
            "JOIN FETCH ca.assignment a " +
            "JOIN FETCH a.subject s " +
            "WHERE ua.user.id = :userId " +
            "AND s.id = :subjectId")
    List<UserAssignment> findByUserIdAndSubjectId(
            @Param("userId") Long userId,
            @Param("subjectId") Long subjectId
    );

    @Query("SELECT ua FROM UserAssignment ua " +
            "JOIN FETCH ua.user u " +
            "JOIN FETCH ua.classAssignment ca " +
            "JOIN FETCH ca.assignment a " +
            "LEFT JOIN FETCH a.testCases tc " +
            "LEFT JOIN FETCH a.attachedFiles af " +
            "WHERE a.id = :assignmentId and u.id = :userId")
    Optional<UserAssignment> findByAssignmentIdAndUserId(
            @Param("assignmentId") Long assignmentId,
            @Param("userId") Long userId
    );
}
