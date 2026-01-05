package com.process.sh4re.domain.assignment.application.usecase.all;

import com.process.sh4re.domain.assignment.application.data.legacy.MakeFileAccessUrlData;
import com.process.sh4re.domain.assignment.domain.entity.File;
import com.process.sh4re.domain.assignment.exception.notfound.FileNotFoundException;
import com.process.sh4re.domain.assignment.repository.FileRepository;
import com.process.sh4re.global.s3.S3Service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MakeFileAccessUrlUseCase {
    private final S3Service s3Service;
    private final FileRepository fileRepository;

    // 파일 접근 url 생성
    public MakeFileAccessUrlData.Result makeFileAccessUrl(Long id) {
        File file = fileRepository.findById(id)
                    .orElseThrow(FileNotFoundException::new);

        String accessUrl = s3Service.generatePresignedAccessUrl(file.getFileKey());

        file.setAccessUrl(accessUrl);

        fileRepository.save(file);

        return MakeFileAccessUrlData.Result.builder()
                .url(accessUrl)
                .build();
    }
}
