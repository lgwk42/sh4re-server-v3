package com.process.sh4re.domain.unit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.process.sh4re.domain.unit.domain.Unit;

@Repository
public interface UnitRepository extends JpaRepository<Unit, Long> {
    List<Unit> findAllBySubjectIdOrderByOrderIndex(Long subjectId);

    List<Unit> findAllByAuthorId(Long authorId);

    List<Unit> findAllBySubjectIdAndAuthorId(Long subjectId, Long authorId);
}