package com.process.sh4re.domain.handout.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.process.sh4re.domain.handout.domain.Handout;
import com.process.sh4re.domain.subject.domain.Subject;

@Repository
public interface HandoutRepository extends JpaRepository<Handout, Long> {
    @Query("SELECT h FROM Handout h JOIN FETCH h.unit WHERE h.subject = :subject")
    List<Handout> findAllBySubject(Subject subject);

    @Query("SELECT h FROM Handout h JOIN FETCH h.unit WHERE h.subject = :subject")
    Page<Handout> findAllBySubject(Subject subject, Pageable pageable);

    List<Handout> findAllByUnitIdOrderByCreatedAtDesc(Long unitId);
}