package com.process.sh4re.domain.assignment.presentation.vo;

import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;

import java.util.List;

@Builder
public record Folders(
        @NotEmpty
        List<Folder> folders
) {
}
