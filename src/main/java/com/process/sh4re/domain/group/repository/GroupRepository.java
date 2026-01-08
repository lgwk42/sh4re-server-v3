package com.process.sh4re.domain.group.repository;

import com.process.sh4re.domain.group.domain.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {
    
    // N+1 문제 해결: JOIN FETCH로 Subject 함께 조회
    @Query("SELECT g FROM Group g " +
           "LEFT JOIN FETCH g.subject " +
           "WHERE g.subject.id = :subjectId")
    List<Group> findAllBySubjectId(@Param("subjectId") Long subjectId);

    // 교사별 그룹 조회 (년도/학년 필터)
    // 인덱스: subjects(fk_teacher_id, year, grade), groups(fk_subject_id)
    @Query("SELECT DISTINCT g FROM Group g " +
           "JOIN FETCH g.subject s " +
           "WHERE s.teacher.id = :teacherId " +
           "AND (:year IS NULL OR s.year = :year) " +
           "AND (:grade IS NULL OR s.grade = :grade) " +
           "ORDER BY g.createdAt DESC")
    List<Group> findAllByTeacherIdAndYearAndGrade(
            @Param("teacherId") Long teacherId, 
            @Param("year") Integer year, 
            @Param("grade") Integer grade
    );

    // 학생별 그룹 조회 (년도/학년 필터)
    // 인덱스: user_info(fk_user_id, year), user_groups(fk_user_info_id, fk_group_id)
    @Query("SELECT DISTINCT g FROM UserGroup ug " +
           "JOIN ug.group g " +
           "JOIN FETCH g.subject s " +
           "JOIN ug.userInfo ui " +
           "WHERE ui.user.id = :studentId " +
           "AND (:year IS NULL OR s.year = :year) " +
           "AND (:grade IS NULL OR s.grade = :grade) " +
           "ORDER BY g.createdAt DESC")
    List<Group> findAllByStudentIdAndYearAndGrade(
            @Param("studentId") Long studentId, 
            @Param("year") Integer year, 
            @Param("grade") Integer grade
    );
}
