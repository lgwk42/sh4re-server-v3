package com.process.sh4re.domain.user.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.process.sh4re.domain.user.domain.entity.ClassPlacement;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClassPlacementRepository extends JpaRepository<ClassPlacement, Long> {
    List<ClassPlacement> findAllByYearAndGradeAndClassNumber(Integer year, Integer grade, Integer classNumber);
    Optional<ClassPlacement> findByUserId(Long userId);
}
