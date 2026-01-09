package com.process.sh4re.domain.group.application.usecase;

import com.process.sh4re.domain.group.application.data.GetMyGroupsData;
import com.process.sh4re.domain.group.domain.entity.Group;
import com.process.sh4re.domain.group.policy.GroupAccessPolicy;
import com.process.sh4re.domain.group.repository.GroupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Component
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class GetMyGroupsUseCase {
    private final GroupRepository groupRepository;
    private final GroupAccessPolicy groupAccessPolicy;

    public GetMyGroupsData.Result getMyGroups(GetMyGroupsData.Command command) {
        List<Group> groups;
        
        if (groupAccessPolicy.isTeacher(command.actor())) {
             groups = groupRepository.findAllByTeacherIdAndYearAndGrade(
                     command.actor().userId(),
                     command.year(),
                     command.grade()
             );
        } else {
             groups = groupRepository.findAllByStudentIdAndYearAndGrade(
                     command.actor().userId(),
                     command.year(),
                     command.grade()
             );
        }

        List<GetMyGroupsData.GroupInfo> groupInfos = groups.stream()
                .map(group -> new GetMyGroupsData.GroupInfo(
                        group.getId(),
                        group.getName(),
                        group.getSubject().getName(),
                        group.getYear(),
                        group.getGrade(),
                        group.getCreatedAt(),
                        group.getUpdatedAt()
                ))
                .collect(Collectors.toList());

        return new GetMyGroupsData.Result(groupInfos);
    }
}
