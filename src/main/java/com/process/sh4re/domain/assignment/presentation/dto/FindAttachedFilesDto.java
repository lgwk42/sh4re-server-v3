package com.process.sh4re.domain.assignment.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.util.List;

public class FindAttachedFilesDto {
    @Builder
    public record Response(
            @JsonProperty("attached_files")
            List<FindAttachedFileDto.Response> attachedFiles
    ) {
    }
}
