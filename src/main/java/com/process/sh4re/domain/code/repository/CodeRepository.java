package com.process.sh4re.domain.code.repository;

import com.process.sh4re.domain.code.domain.Code;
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
            "WHERE cp.schoolYear = :schoolYear " +
            "AND cp.grade = :grade " +
            "AND cp.classNumber = :classNumber " +
            "AND a.deadline < :currentTime")
    Page<Code> findAllBySchoolYearAndGradeAndClassNumberWithExpiredAssignments(
            @Param("schoolYear") Integer schoolYear,
            @Param("grade") Integer grade,
            @Param("classNumber") Integer classNumber,
            @Param("currentTime") LocalDateTime currentTime,
            Pageable pageable
    );
}