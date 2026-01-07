package com.process.sh4re.domain.subject.repository;

import com.process.sh4re.domain.subject.domain.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {
    @Query("SELECT DISTINCT s FROM Subject s " +
           "LEFT JOIN FETCH s.teacher " +
           "LEFT JOIN FETCH s.students " +
           "WHERE s.teacher.id = :teacherId " +
           "ORDER BY s.createdAt DESC")
    List<Subject> findAllByTeacherId(@Param("teacherId") Long teacherId);
    
    @Query("SELECT DISTINCT s FROM Subject s " +
           "LEFT JOIN FETCH s.teacher " +
           "LEFT JOIN FETCH s.students " +
           "JOIN s.students st " +
           "WHERE st.id = :studentId " +
           "ORDER BY s.createdAt DESC")
    List<Subject> findAllByStudentId(@Param("studentId") Long studentId);

    @Query("SELECT DISTINCT s FROM Subject s " +
            "LEFT JOIN FETCH s.teacher " +
            "LEFT JOIN FETCH s.students " +
            "WHERE s.teacher.id = :teacherId AND s.year = :year " +
            "ORDER BY s.createdAt DESC")
    List<Subject> findAllByTeacherIdAndYear(@Param("teacherId") Long teacherId, @Param("year") Integer year);

    @Query("SELECT DISTINCT s FROM Subject s " +
            "LEFT JOIN FETCH s.teacher " +
            "LEFT JOIN FETCH s.students " +
            "JOIN s.students st " +
            "WHERE st.id = :studentId AND s.year = :year " +
            "ORDER BY s.createdAt DESC")
    List<Subject> findAllByStudentIdAndYear(@Param("studentId") Long studentId, @Param("year") Integer year);
}
