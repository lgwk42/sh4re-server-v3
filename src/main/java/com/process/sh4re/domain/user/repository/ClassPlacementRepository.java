package com.process.sh4re.domain.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.process.sh4re.domain.user.domain.entity.ClassPlacement;

@Repository
public interface ClassPlacementRepository extends JpaRepository<ClassPlacement, Long> {
}
