package com.process.sh4re.domain.group.repository;

import com.process.sh4re.domain.group.domain.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {
    List<Group> findAllBySubjectId(Long subjectId);

    @Query("SELECT DISTINCT g FROM Group g " +
           "JOIN FETCH g.subject s " +
           "WHERE s.teacher.id = :teacherId " +
           "AND (:year IS NULL OR s.year = :year) " +
           "AND (:grade IS NULL OR s.grade = :grade)")
    List<Group> findAllByTeacherIdAndYearAndGrade(
            @Param("teacherId") Long teacherId, 
            @Param("year") Integer year, 
            @Param("grade") Integer grade
    );

    @Query("SELECT DISTINCT g FROM UserGroup ug " +
           "JOIN ug.group g " +
           "JOIN FETCH g.subject s " +
           "JOIN ug.userInfo ui " +
           "WHERE ui.user.id = :studentId " +
           "AND (:year IS NULL OR s.year = :year) " +
           "AND (:grade IS NULL OR s.grade = :grade)")
    List<Group> findAllByStudentIdAndYearAndGrade(
            @Param("studentId") Long studentId, 
            @Param("year") Integer year, 
            @Param("grade") Integer grade
    );
}
