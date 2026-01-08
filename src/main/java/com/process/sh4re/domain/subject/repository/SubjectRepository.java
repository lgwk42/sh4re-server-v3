package com.process.sh4re.domain.subject.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.process.sh4re.domain.subject.domain.entity.Subject;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {
    @Query("SELECT DISTINCT s FROM Subject s " +
           "LEFT JOIN FETCH s.teacher " +
           "WHERE s.teacher.id = :teacherId " +
           "ORDER BY s.createdAt DESC")
    List<Subject> findAllByTeacherId(@Param("teacherId") Long teacherId);
    
    @Query("SELECT DISTINCT s FROM UserGroup ug " +
           "JOIN ug.group g " +
           "JOIN g.subject s " +
           "LEFT JOIN FETCH s.teacher " +
           "JOIN ug.userInfo ui " +
           "WHERE ui.user.id = :studentId " +
           "ORDER BY s.createdAt DESC")
    List<Subject> findAllByStudentId(@Param("studentId") Long studentId);

}
