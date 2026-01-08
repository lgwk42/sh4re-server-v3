package com.process.sh4re.domain.group.application.usecase;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.process.sh4re.domain.group.application.data.GetMyGroupsData;
import com.process.sh4re.domain.group.domain.entity.Group;
import com.process.sh4re.domain.group.repository.GroupRepository;

import lombok.RequiredArgsConstructor;

@Component
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class GetMyGroupsUseCase {
    private final GroupRepository groupRepository;

    public GetMyGroupsData.Result getMyGroups(GetMyGroupsData.Command command) {
        List<Group> groups;
        
        if (command.actor().isTeacher()) {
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
                        group.getSubject().getYear(),
                        group.getSubject().getGrade(),
                        group.getCreatedAt(),
                        group.getUpdatedAt()
                ))
                .collect(Collectors.toList());

        return new GetMyGroupsData.Result(groupInfos);
    }
}
