package com.process.sh4re.domain.subject.policy;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.exception.SubjectAccessDeniedException;
import com.process.sh4re.domain.subject.exception.SubjectCreatePermissionDeniedException;
import com.process.sh4re.domain.subject.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class SubjectAccessPolicy {

    private final SubjectRepository subjectRepository;

    // 교사만 과목을 생성할 수 있음
    public void assertCanCreate(Actor actor) {
        if (!actor.isTeacher()) {
            throw new SubjectCreatePermissionDeniedException();
        }
    }

    // 교사이면서 해당 과목을 생성한 사용자만 수정/삭제 가능
    public void assertCanModify(Actor actor, Subject subject) {
        if (!actor.isTeacher() || !subject.isOwnedBy(actor.userId())) {
            throw new SubjectAccessDeniedException();
        }
    }

    // Actor가 조회 가능한 과목 목록 반환 (교사: 자신이 생성한 과목, 학생: 자신이 속한 과목)
    public List<Subject> getAccessibleSubjects(Actor actor) {
        if (actor.isTeacher()) {
            return subjectRepository.findAllByTeacherId(actor.userId());
        } else {
            return subjectRepository.findAllByStudentId(actor.userId());
        }
    }

    public List<Subject> getAccessibleSubjectsWithYear(Actor actor, Integer year) {
        if (actor.isTeacher()) {
            return subjectRepository.findAllByTeacherIdAndYear(actor.userId(), year);
        } else {
            return subjectRepository.findAllByStudentIdAndYear(actor.userId(), year);
        }
    }
}
