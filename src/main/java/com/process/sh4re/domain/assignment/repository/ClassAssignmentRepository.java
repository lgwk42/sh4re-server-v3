package com.process.sh4re.domain.assignment.repository;

import com.process.sh4re.domain.assignment.domain.entity.ClassAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClassAssignmentRepository extends JpaRepository<ClassAssignment, Long> {
    Optional<ClassAssignment> findByClassPlacement_IdAndAssignment_Id(Long classPlacementId, Long assignmentId);
}
