package com.process.sh4re.domain.assignment.application.data;

import lombok.Builder;

import java.util.List;

public class FindAttachedFilesData {
    @Builder
    public record Result(
            List<FindAttachedFileData.Result> attachedFiles
    ) {
    }
}
