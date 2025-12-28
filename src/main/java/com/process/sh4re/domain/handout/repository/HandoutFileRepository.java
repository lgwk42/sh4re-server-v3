package com.process.sh4re.domain.handout.repository;

import com.process.sh4re.domain.handout.domain.entity.HandoutFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HandoutFileRepository extends JpaRepository<HandoutFile, Long> {
    
    List<HandoutFile> findByHandout_HandOutIdOrderByHandoutFileOrderIndexAsc(Long handoutId);
}
