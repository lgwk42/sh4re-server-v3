package com.process.sh4re.domain.code.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.process.sh4re.domain.code.domain.Code;

@Repository
public interface CodeRepository extends JpaRepository<Code, Long> {
    List<Code> findAllBySchoolYear(Integer schoolYear);

    @Query("SELECT c FROM Code c " +
            "JOIN FETCH c.assignment a " +
            "JOIN FETCH c.classPlacement cp " +
            "WHERE cp.schoolYear = :schoolYear " +
            "AND cp.grade = :grade " +
            "AND cp.classNumber = :classNumber " +
            "AND a.deadline < :currentTime")
    List<Code> findAllBySchoolYearAndGradeAndClassNumberWithExpiredAssignments(
            @Param("schoolYear") Integer schoolYear,
            @Param("grade") Integer grade,
            @Param("classNumber") Integer classNumber,
            @Param("currentTime") LocalDateTime currentTime
    );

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

    @Query("SELECT COUNT(cl) FROM CodeLike cl WHERE cl.codeId = :codeId")
    Long countLikesByCodeId(@Param("codeId") Long codeId);
}