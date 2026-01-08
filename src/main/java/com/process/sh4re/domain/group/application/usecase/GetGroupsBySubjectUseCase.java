package com.process.sh4re.domain.group.application.usecase;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.process.sh4re.domain.group.application.data.GetGroupsBySubjectData;
import com.process.sh4re.domain.group.domain.entity.Group;
import com.process.sh4re.domain.group.repository.GroupRepository;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.exception.SubjectNotFoundException;
import com.process.sh4re.domain.subject.policy.SubjectAccessPolicy;
import com.process.sh4re.domain.subject.repository.SubjectRepository;

import lombok.RequiredArgsConstructor;

@Component
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class GetGroupsBySubjectUseCase {
    private final GroupRepository groupRepository;
    private final SubjectRepository subjectRepository;
    private final SubjectAccessPolicy subjectAccessPolicy;

    public GetGroupsBySubjectData.Result getGroups(GetGroupsBySubjectData.Command command) {
        Subject subject = subjectRepository.findById(command.subjectId())
                .orElseThrow(SubjectNotFoundException::new);
        
        // 권한 체크: 접근 가능한 과목인지 확인 (교사: 본인 과목, 학생: 본인 수강 과목?)
        // 기획상 그룹 관리는 교사 페이지에서 이루어질 가능성이 높으므로 교사 본인 과목인지 체크.
        // 학생이 그룹 목록을 봐야 한다면(과제 제출 등) 로직이 달라질 수 있음. 
        // 일단 "그룹 API"는 생성/관리 측면이 강하므로 교사 권한 체크를 수행.
        subjectAccessPolicy.assertCanModify(command.actor(), subject);

        List<Group> groups = groupRepository.findAllBySubjectId(command.subjectId());

        List<GetGroupsBySubjectData.GroupInfo> groupInfos = groups.stream()
                .map(group -> new GetGroupsBySubjectData.GroupInfo(
                        group.getId(),
                        group.getName(),
                        group.getCreatedAt(),
                        group.getUpdatedAt()
                ))
                .collect(Collectors.toList());

        return new GetGroupsBySubjectData.Result(groupInfos);
    }
}
