package com.process.sh4re.domain.handout.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.process.sh4re.domain.handout.domain.Handout;

@Repository
public interface HandoutRepository extends JpaRepository<Handout, Long> {
//    @Query("SELECT h FROM Handout h JOIN FETCH h.unit WHERE h.subject = :subject")
//    Page<Handout> findAllBySubject(Subject subject, Pageable pageable);
//
//    List<Handout> findAllByUnitIdOrderByCreatedAtDesc(Long unitId);
}