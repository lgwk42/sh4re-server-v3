package com.process.sh4re.domain.subject.application.mapper;

import com.process.sh4re.domain.subject.application.data.GetSubjectsListData;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.user.domain.entity.User;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class GetSubjectsListDataMapper {
    public GetSubjectsListData.Result toResult(List<Subject> subjects) {
        return new GetSubjectsListData.Result(
                subjects.stream()
                        .map(this::toSubjectResult)
                        .collect(Collectors.toList())
        );
    }

    private GetSubjectsListData.SubjectResult toSubjectResult(Subject subject) {
        return new GetSubjectsListData.SubjectResult(
                subject.getId(),
                subject.getName(),
                subject.getDescription(),
                subject.getYear(),
                subject.getGrade(),
                subject.getCreatedAt().toString(),
                toTeacherResult(subject),
                toStudentResults(subject)
        );
    }

    private GetSubjectsListData.TeacherResult toTeacherResult(Subject subject) {
        if (subject.getTeacher() == null) {
            return null;
        }
        User teacher = subject.getTeacher();
        return new GetSubjectsListData.TeacherResult(
                teacher.getId(),
                teacher.getName(),
                null // TODO: User 엔티티에 프로필 이미지 필드 추가 필요
        );
    }

    private List<GetSubjectsListData.StudentResult> toStudentResults(Subject subject) {
        if (subject.getStudents() == null || subject.getStudents().isEmpty()) {
            return List.of();
        }
        return subject.getStudents().stream()
                .map(this::toStudentResult)
                .collect(Collectors.toList());
    }

    private GetSubjectsListData.StudentResult toStudentResult(User student) {
        return new GetSubjectsListData.StudentResult(
                student.getId(),
                student.getName(),
                null // TODO: User 엔티티에 프로필 이미지 필드 추가 필요
        );
    }
}
