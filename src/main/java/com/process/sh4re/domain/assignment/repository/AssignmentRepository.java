package com.process.sh4re.domain.assignment.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import com.process.sh4re.domain.subject.domain.entity.Subject;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
    @Query("SELECT a FROM Assignment a " +
            "JOIN FETCH a.assignmentUnit u " +
            "JOIN FETCH u.subject " +   // unit.subject까지 fetch
            "JOIN FETCH a.assignmentSubject " +   // Assignment.subject도 fetch
            "WHERE a.assignmentSubject = :subject")
    List<Assignment> findAllBySubject(Subject subject);

    @Query("SELECT a FROM Assignment a " +
            "JOIN FETCH a.assignmentUnit u " +
            "JOIN FETCH u.subject " +
            "JOIN FETCH a.assignmentSubject " +
            "WHERE a.assignmentSubject = :subject")
    Page<Assignment> findAllBySubject(Subject subject, Pageable pageable);
}