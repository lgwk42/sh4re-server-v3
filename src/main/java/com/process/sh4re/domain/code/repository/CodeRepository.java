package com.process.sh4re.domain.code.repository;

import com.process.sh4re.domain.code.domain.entity.Code;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface CodeRepository extends JpaRepository<Code, Long> {

    @Query("SELECT c FROM Code c " +
            "JOIN FETCH c.assignment a " +
            "JOIN FETCH c.classPlacement cp " +
            "WHERE cp.classPlacementUserGrade = :grade " +
            "AND cp.classPlacementUserClassNumber = :classNumber " +
            "AND a.assignmentDeadline < :currentTime")
    Page<Code> findAllByGradeAndClassNumberWithExpiredAssignments(
            @Param("grade") Integer grade,
            @Param("classNumber") Integer classNumber,
            @Param("currentTime") LocalDateTime currentTime,
            Pageable pageable
    );
}