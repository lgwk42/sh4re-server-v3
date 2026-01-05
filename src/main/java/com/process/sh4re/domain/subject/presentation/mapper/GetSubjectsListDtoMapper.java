package com.process.sh4re.domain.subject.presentation.mapper;

import com.process.sh4re.domain.subject.application.data.GetSubjectsListData;
import com.process.sh4re.domain.subject.presentation.dto.GetSubjectsListDto;
import com.process.sh4re.domain.subject.vo.StudentVo;
import com.process.sh4re.domain.subject.vo.SubjectVo;
import com.process.sh4re.domain.subject.vo.TeacherVo;

import java.util.List;
import java.util.stream.Collectors;

public class GetSubjectsListDtoMapper {
    private GetSubjectsListDtoMapper() {} // 유틸리티 클래스

    public static GetSubjectsListDto.Response toResponse(GetSubjectsListData.Result result) {
        return GetSubjectsListDto.Response.builder()
                .subjects(result.subjects().stream()
                        .map(GetSubjectsListDtoMapper::toSubjectVo)
                        .collect(Collectors.toList()))
                .build();
    }

    private static SubjectVo toSubjectVo(GetSubjectsListData.SubjectResult subjectResult) {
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

    private static TeacherVo toTeacherVo(GetSubjectsListData.TeacherResult teacherResult) {
        if (teacherResult == null) {
            return null;
        }
        return TeacherVo.builder()
                .id(teacherResult.id())
                .name(teacherResult.name())
                .profileUrl(teacherResult.profileUrl())
                .build();
    }

    private static List<StudentVo> toStudentVos(List<GetSubjectsListData.StudentResult> studentResults) {
        if (studentResults == null || studentResults.isEmpty()) {
            return List.of();
        }
        return studentResults.stream()
                .map(GetSubjectsListDtoMapper::toStudentVo)
                .collect(Collectors.toList());
    }

    private static StudentVo toStudentVo(GetSubjectsListData.StudentResult studentResult) {
        return StudentVo.builder()
                .id(studentResult.id())
                .name(studentResult.name())
                .profileUrl(studentResult.profileUrl())
                .build();
    }
}
