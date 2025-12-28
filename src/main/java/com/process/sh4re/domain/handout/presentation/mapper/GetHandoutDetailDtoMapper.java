package com.process.sh4re.domain.handout.presentation.mapper;

import com.process.sh4re.domain.handout.application.data.GetHandoutDetailData;
import com.process.sh4re.domain.handout.presentation.dto.GetHandoutDetailDto;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class GetHandoutDetailDtoMapper {

    public GetHandoutDetailDto.Response toResponse(GetHandoutDetailData.Result result) {
        GetHandoutDetailDto.SubjectInfo subjectInfo = null;
        if (result.subject() != null) {
            subjectInfo = GetHandoutDetailDto.SubjectInfo.builder()
                    .id(result.subject().id())
                    .name(result.subject().name())
                    .grade(result.subject().grade())
                    .classNumber(result.subject().classNumber())
                    .build();
        }
        
        return GetHandoutDetailDto.Response.builder()
                .id(result.id())
                .title(result.title())
                .description(result.description())
                .attachedFiles(result.attachedFiles().stream()
                        .map(file -> GetHandoutDetailDto.AttachedFileInfo.builder()
                                .id(file.id())
                                .title(file.title())
                                .filename(file.filename())
                                .contentType(file.contentType())
                                .size(file.size())
                                .accessUrl(file.accessUrl())
                                .build())
                        .collect(Collectors.toList()))
                .authorId(result.authorId())
                .createdAt(result.createdAt())
                .updatedAt(result.updatedAt())
                .subject(subjectInfo)
                .build();
    }
}
