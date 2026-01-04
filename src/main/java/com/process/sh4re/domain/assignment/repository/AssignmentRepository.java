package com.process.sh4re.domain.assignment.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
    // 수업별 과제 조회 - subjectId
    List<Assignment> findAllBySubject_id( Long subjectId);
}