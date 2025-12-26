package com.process.sh4re.domain.handout.repository;

import com.process.sh4re.domain.handout.domain.Handout;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface HandoutRepository extends JpaRepository<Handout, Long> {
    
    Page<Handout> findBySubject_SubjectIdOrderByHandOutOrderIndexAsc(Long subjectId, Pageable pageable);
    
    @Query("SELECT h FROM Handout h LEFT JOIN FETCH h.attachedFiles WHERE h.subject.subjectId = :subjectId ORDER BY h.handOutOrderIndex ASC")
    Page<Handout> findBySubjectIdWithFiles(Long subjectId, Pageable pageable);
    
    @Query("SELECT h FROM Handout h LEFT JOIN FETCH h.attachedFiles LEFT JOIN FETCH h.subject WHERE h.handOutId = :handoutId")
    Handout findByIdWithFilesAndSubject(Long handoutId);
}