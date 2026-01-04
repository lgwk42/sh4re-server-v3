package com.process.sh4re.domain.subject.presentation.mapper;

import com.process.sh4re.domain.subject.application.data.GetSubjectsListData;
import com.process.sh4re.domain.subject.presentation.dto.GetSubjectsListDto;
import com.process.sh4re.domain.subject.vo.StudentVo;
import com.process.sh4re.domain.subject.vo.SubjectVo;
import com.process.sh4re.domain.subject.vo.TeacherVo;
import com.process.sh4re.domain.subject.vo.UnitVo;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class GetSubjectsListDtoMapper {
    public GetSubjectsListDto.Response toResponse(GetSubjectsListData.Result result) {
        return GetSubjectsListDto.Response.builder()
                .subjects(result.subjects().stream()
                        .map(this::toSubjectVo)
                        .collect(Collectors.toList()))
                .build();
    }

    private SubjectVo toSubjectVo(GetSubjectsListData.SubjectResult subjectResult) {
        return SubjectVo.builder()
                .id(subjectResult.id())
                .name(subjectResult.name())
                .description(subjectResult.description())
                .year(subjectResult.year())
                .grade(subjectResult.grade())
                .createdAt(subjectResult.createdAt())
                .teacher(toTeacherVo(subjectResult.teacher()))
                .students(toStudentVos(subjectResult.students()))
                .units(toUnitVos(subjectResult.units()))
                .build();
    }

    private TeacherVo toTeacherVo(GetSubjectsListData.TeacherResult teacherResult) {
        if (teacherResult == null) {
            return null;
        }
        return TeacherVo.builder()
                .id(teacherResult.id())
                .name(teacherResult.name())
                .profileUrl(teacherResult.profileUrl())
                .build();
    }

    private List<StudentVo> toStudentVos(List<GetSubjectsListData.StudentResult> studentResults) {
        if (studentResults == null || studentResults.isEmpty()) {
            return List.of();
        }
        return studentResults.stream()
                .map(this::toStudentVo)
                .collect(Collectors.toList());
    }

    private StudentVo toStudentVo(GetSubjectsListData.StudentResult studentResult) {
        return StudentVo.builder()
                .id(studentResult.id())
                .name(studentResult.name())
                .profileUrl(studentResult.profileUrl())
                .build();
    }

    private List<UnitVo> toUnitVos(List<GetSubjectsListData.UnitResult> unitResults) {
        if (unitResults == null || unitResults.isEmpty()) {
            return List.of();
        }
        return unitResults.stream()
                .map(this::toUnitVo)
                .collect(Collectors.toList());
    }

    private UnitVo toUnitVo(GetSubjectsListData.UnitResult unitResult) {
        return UnitVo.builder()
                .id(unitResult.id())
                .title(unitResult.title())
                .description(unitResult.description())
                .orderIndex(unitResult.orderIndex())
                .build();
    }
}
