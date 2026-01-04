package com.process.sh4re.domain.subject.repository;

import com.process.sh4re.domain.subject.domain.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {
    List<Subject> findAllByTeacherId(Long teacherId);
    
    @Query("SELECT s FROM Subject s JOIN s.students st WHERE st.id = :studentId")
    List<Subject> findAllByStudentId(@Param("studentId") Long studentId);
    
    // 단원 정보까지 함께 조회 (N+1 방지)
    @Query("SELECT DISTINCT s FROM Subject s " +
           "LEFT JOIN FETCH s.teacher " +
           "LEFT JOIN FETCH s.units " +
           "WHERE s.teacher.id = :teacherId " +
           "ORDER BY s.createdAt DESC")
    List<Subject> findAllByTeacherIdWithUnits(@Param("teacherId") Long teacherId);
    
    @Query("SELECT DISTINCT s FROM Subject s " +
           "LEFT JOIN FETCH s.teacher " +
           "LEFT JOIN FETCH s.units " +
           "JOIN s.students st " +
           "WHERE st.id = :studentId " +
           "ORDER BY s.createdAt DESC")
    List<Subject> findAllByStudentIdWithUnits(@Param("studentId") Long studentId);
}
