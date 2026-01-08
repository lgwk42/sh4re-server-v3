package com.process.sh4re.domain.assignment.repository;

import com.process.sh4re.domain.assignment.domain.entity.GroupAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroupAssignmentRepository extends JpaRepository<GroupAssignment, Long> {
    List<GroupAssignment> findAllByGroup_IdAndGroup_Subject_Id(Long groupId, Long subjectId);

    List<GroupAssignment> findByGroup_UserInfo_User_IdAndGroupAssignment_Id(Long userId, Long groupAssignmentId);
}
