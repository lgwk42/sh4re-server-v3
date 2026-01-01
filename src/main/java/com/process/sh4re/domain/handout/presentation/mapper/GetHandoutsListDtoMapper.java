package com.process.sh4re.domain.handout.presentation.mapper;

import com.process.sh4re.domain.handout.application.data.GetHandoutsListData;
import com.process.sh4re.domain.handout.presentation.dto.GetHandoutsListDto;
import com.process.sh4re.domain.handout.vo.AttachedFileVo;
import com.process.sh4re.domain.handout.vo.HandoutVo;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class GetHandoutsListDtoMapper {
    public GetHandoutsListDto.Response toResponse(GetHandoutsListData.Result result) {
        return GetHandoutsListDto.Response.builder()
                .content(result.content().stream()
                        .map(handout -> HandoutVo.builder()
                                .id(handout.id())
                                .title(handout.title())
                                .description(handout.description())
                                .orderIndex(handout.orderIndex())
                                .attachedFiles(handout.attachedFiles().stream()
                                        .map(file -> AttachedFileVo.builder()
                                                .id(file.id())
                                                .title(file.title())
                                                .filename(file.filename())
                                                .contentType(file.contentType())
                                                .size(file.size())
                                                .accessUrl(file.accessUrl())
                                                .build())
                                        .collect(Collectors.toList()))
                                .build())
                        .collect(Collectors.toList()))
                .page(result.page())
                .size(result.size())
                .totalElements(result.totalElements())
                .totalPages(result.totalPages())
                .build();
    }
}
