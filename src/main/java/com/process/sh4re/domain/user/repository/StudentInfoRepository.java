package com.process.sh4re.domain.user.repository;

import com.process.sh4re.domain.user.domain.entity.ClassInfo;
import com.process.sh4re.domain.user.domain.entity.StudentInfo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface StudentInfoRepository extends JpaRepository<StudentInfo, Long> {

    List<StudentInfo> findAllByUser_Id(Long userId);

    List<StudentInfo> findAllByClassInfo(ClassInfo classInfo);
}
