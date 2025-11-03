package com.process.sh4re.domain.assignment.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.process.sh4re.domain.assignment.domain.Assignment;
import com.process.sh4re.domain.subject.domain.Subject;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
    @Query("SELECT a FROM Assignment a " +
            "JOIN FETCH a.unit u " +
            "JOIN FETCH u.subject " +   // unit.subject까지 fetch
            "JOIN FETCH a.subject " +   // Assignment.subject도 fetch
            "WHERE a.subject = :subject")
    List<Assignment> findAllBySubject(Subject subject);

    @Query("SELECT a FROM Assignment a " +
            "JOIN FETCH a.unit u " +
            "JOIN FETCH u.subject " +
            "JOIN FETCH a.subject " +
            "WHERE a.subject = :subject")
    Page<Assignment> findAllBySubject(Subject subject, Pageable pageable);

    List<Assignment> findAllByUnitIdOrderByCreatedAtDesc(Long unitId);
}