package com.process.sh4re.domain.subject.presentation.mapper;

import com.process.sh4re.domain.subject.application.data.GetSubjectsListData;
import com.process.sh4re.domain.subject.presentation.dto.GetSubjectsListDto;
import com.process.sh4re.domain.subject.vo.StudentVo;
import com.process.sh4re.domain.subject.vo.SubjectVo;
import com.process.sh4re.domain.subject.vo.TeacherVo;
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
}
