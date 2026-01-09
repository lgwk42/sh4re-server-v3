package com.process.sh4re.domain.handout.presentation.mapper;

import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.process.sh4re.domain.handout.application.data.GetHandoutDetailData;
import com.process.sh4re.domain.handout.presentation.dto.GetHandoutDetailDto;
import com.process.sh4re.domain.handout.vo.AttachedFileVo;
import com.process.sh4re.domain.handout.vo.SubjectVo;

@Component
public class GetHandoutDetailDtoMapper {
    public GetHandoutDetailDto.Response toResponse(GetHandoutDetailData.Result result) {
        SubjectVo subjectVo = null;
        if (result.subject() != null) {
            subjectVo = SubjectVo.builder()
                    .id(result.subject().id())
                    .name(result.subject().name())
                    .classNumber(result.subject().classNumber())
                    .build();
        }
        
        return GetHandoutDetailDto.Response.builder()
                .id(result.id())
                .title(result.title())
                .description(result.description())
                .attachedFiles(result.attachedFiles().stream()
                        .map(file -> AttachedFileVo.builder()
                                .id(file.id())
                                .filename(file.filename())  // 원본 파일명
                                .contentType(file.contentType())
                                .size(file.size())
                                .accessUrl(file.accessUrl())
                                .build())
                        .collect(Collectors.toList()))
                .authorId(result.authorId())
                .createdAt(result.createdAt())
                .updatedAt(result.updatedAt())
                .subject(subjectVo)
                .build();
    }
}
