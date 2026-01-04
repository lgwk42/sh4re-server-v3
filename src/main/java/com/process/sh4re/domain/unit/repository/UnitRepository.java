package com.process.sh4re.domain.unit.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.process.sh4re.domain.unit.domain.entity.Unit;

@Repository
public interface UnitRepository extends JpaRepository<Unit, Long> {
    List<Unit> findAllBySubjectIdOrderByUnitOrderIndex(Long subjectId);
    
    Optional<Unit> findByUnitIdAndSubjectId(Long unitId, Long subjectId);
    
    @Query("SELECT COALESCE(MAX(u.unitOrderIndex), 0) FROM Unit u WHERE u.subjectId = :subjectId")
    Integer findMaxOrderIndexBySubjectId(@Param("subjectId") Long subjectId);
}