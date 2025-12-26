package com.process.sh4re.domain.handout.presentation.mapper;

import com.process.sh4re.domain.handout.application.data.CreateHandoutData;
import com.process.sh4re.domain.handout.presentation.dto.CreateHandoutDto;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class CreateHandoutDtoMapper {

    public CreateHandoutDto.Response toResponse(CreateHandoutData.Result result) {
        return CreateHandoutDto.Response.builder()
                .id(result.id())
                .title(result.title())
                .description(result.description())
                .subjectId(result.subjectId())
                .attachedFiles(result.attachedFiles().stream()
                        .map(file -> CreateHandoutDto.AttachedFileResponse.builder()
                                .id(file.id())
                                .title(file.title())
                                .filename(file.filename())
                                .contentType(file.contentType())
                                .size(file.size())
                                .accessUrl(file.accessUrl())
                                .build())
                        .collect(Collectors.toList()))
                .build();
    }
}
