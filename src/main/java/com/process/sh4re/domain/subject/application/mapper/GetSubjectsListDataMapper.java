package com.process.sh4re.domain.subject.application.mapper;

import com.process.sh4re.domain.subject.application.data.GetSubjectsListData;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.unit.domain.entity.Unit;
import com.process.sh4re.domain.user.domain.entity.User;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class GetSubjectsListDataMapper {
    public GetSubjectsListData.Result toResult(List<Subject> subjects) {
        return GetSubjectsListData.Result.builder()
                .subjects(subjects.stream()
                        .map(this::toSubjectResult)
                        .collect(Collectors.toList()))
                .build();
    }

    private GetSubjectsListData.SubjectResult toSubjectResult(Subject subject) {
        return GetSubjectsListData.SubjectResult.builder()
                .id(subject.getId())
                .name(subject.getName())
                .description(subject.getDescription())
                .year(subject.getYear())
                .grade(subject.getGrade())
                .createdAt(subject.getCreatedAt().toString())
                .teacher(toTeacherResult(subject))
                .students(toStudentResults(subject))
                .units(toUnitResults(subject))
                .build();
    }

    private GetSubjectsListData.TeacherResult toTeacherResult(Subject subject) {
        if (subject.getTeacher() == null) {
            return null;
        }
        User teacher = subject.getTeacher();
        return GetSubjectsListData.TeacherResult.builder()
                .id(teacher.getId())
                .name(teacher.getName())
                .profileUrl(null) // TODO: User 엔티티에 프로필 이미지 필드 추가 필요
                .build();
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
        return GetSubjectsListData.StudentResult.builder()
                .id(student.getId())
                .name(student.getName())
                .profileUrl(null) // TODO: User 엔티티에 프로필 이미지 필드 추가 필요
                .build();
    }
    
    private List<GetSubjectsListData.UnitResult> toUnitResults(Subject subject) {
        if (subject.getUnits() == null || subject.getUnits().isEmpty()) {
            return List.of();
        }
        return subject.getUnits().stream()
                .sorted(Comparator.comparing(Unit::getUnitOrderIndex))
                .map(this::toUnitResult)
                .collect(Collectors.toList());
    }
    
    private GetSubjectsListData.UnitResult toUnitResult(Unit unit) {
        return GetSubjectsListData.UnitResult.builder()
                .id(unit.getUnitId())
                .title(unit.getUnitTitle())
                .description(unit.getUnitDescription())
                .orderIndex(unit.getUnitOrderIndex())
                .build();
    }
}
