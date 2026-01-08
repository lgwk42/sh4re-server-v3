package com.process.sh4re.domain.subject.presentation.mapper;

import java.util.stream.Collectors;

import com.process.sh4re.domain.subject.application.data.GetSubjectsListData;
import com.process.sh4re.domain.subject.presentation.dto.GetSubjectsListDto;
import com.process.sh4re.domain.subject.vo.SubjectVo;
import com.process.sh4re.domain.subject.vo.TeacherVo;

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
                .createdAt(subjectResult.createdAt())
                .teacher(toTeacherVo(subjectResult.teacher()))
                .build();
    }

    private static TeacherVo toTeacherVo(GetSubjectsListData.TeacherResult teacherResult) {
        if (teacherResult == null) {
            return null;
        }
        return TeacherVo.builder()
                .id(teacherResult.id())
                .name(teacherResult.name())
                .build();
    }
}
