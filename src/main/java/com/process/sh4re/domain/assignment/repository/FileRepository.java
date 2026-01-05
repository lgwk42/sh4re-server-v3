package com.process.sh4re.domain.assignment.repository;

import com.process.sh4re.domain.assignment.domain.entity.File;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FileRepository extends JpaRepository<File, Long> {
}
