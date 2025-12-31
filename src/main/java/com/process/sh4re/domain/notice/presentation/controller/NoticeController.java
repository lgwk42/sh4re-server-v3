package com.process.sh4re.domain.notice.presentation.controller;

import com.process.sh4re.domain.notice.application.data.CreateNoticeData;
import com.process.sh4re.domain.notice.application.data.DeleteNoticeData;
import com.process.sh4re.domain.notice.application.data.GetNoticeFileAccessData;
import com.process.sh4re.domain.notice.application.data.GetAllNoticesData;
import com.process.sh4re.domain.notice.application.data.GetNoticeData;
import com.process.sh4re.domain.notice.application.data.IssueNoticeFilePresignData;
import com.process.sh4re.domain.notice.application.data.UpdateNoticeData;
import com.process.sh4re.domain.notice.application.usecase.CreateNoticeUseCase;
import com.process.sh4re.domain.notice.application.usecase.DeleteNoticeUseCase;
import com.process.sh4re.domain.notice.application.usecase.GetNoticeFileAccessUseCase;
import com.process.sh4re.domain.notice.application.usecase.GetAllNoticesUseCase;
import com.process.sh4re.domain.notice.application.usecase.GetNoticeUseCase;
import com.process.sh4re.domain.notice.application.usecase.IssueNoticeFilePresignUseCase;
import com.process.sh4re.domain.notice.application.usecase.UpdateNoticeUseCase;
import com.process.sh4re.domain.notice.presentation.dto.CreateNoticeDto;
import com.process.sh4re.domain.notice.presentation.dto.GetNoticeFileAccessDto;
import com.process.sh4re.domain.notice.presentation.dto.GetAllNoticesDto;
import com.process.sh4re.domain.notice.presentation.dto.GetNoticeDto;
import com.process.sh4re.domain.notice.presentation.dto.IssueNoticeFilePresignDto;
import com.process.sh4re.domain.notice.presentation.dto.UpdateNoticeDto;
import com.process.sh4re.domain.notice.presentation.mapper.GetNoticeFileAccessMapper;
import com.process.sh4re.domain.notice.presentation.mapper.GetAllNoticesDtoMapper;
import com.process.sh4re.domain.notice.presentation.mapper.GetNoticeDtoMapper;
import com.process.sh4re.domain.notice.presentation.mapper.IssueNoticeFilePresignMapper;
import com.process.sh4re.global.exception.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notices")
@RequiredArgsConstructor
public class NoticeController {
    private final GetAllNoticesUseCase getAllNoticesUseCase;
    private final GetNoticeUseCase getNoticeUseCase;
    private final GetNoticeFileAccessUseCase getNoticeFileAccessUseCase;
    private final IssueNoticeFilePresignUseCase issueNoticeFilePresignUseCase;
    private final CreateNoticeUseCase createNoticeUseCase;
    private final UpdateNoticeUseCase updateNoticeUseCase;
    private final DeleteNoticeUseCase deleteNoticeUseCase;

    @GetMapping
    public ResponseEntity<ApiResponse<GetAllNoticesDto.Response>> getAllNotice(
            @RequestParam String subjectId
    ) {
        GetAllNoticesData.Command command =
                GetAllNoticesData.Command.builder()
                        .subjectId(Long.parseLong(subjectId))
                        .build();

        GetAllNoticesData.Result result =
                getAllNoticesUseCase.execute(command);

        return ResponseEntity.ok(
                ApiResponse.success(
                        GetAllNoticesDtoMapper.toResponse(result),
                        "공지 목록 조회를 성공했습니다.",
                        HttpStatus.OK
                )
        );
    }


    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GetNoticeDto.Response>> getNotice(
            @PathVariable Long id
    ) {
        GetNoticeData.Command command =
                GetNoticeData.Command.builder()
                        .id(id)
                        .build();

        GetNoticeData.Result result =
                getNoticeUseCase.execute(command);

        return ResponseEntity.ok(
                ApiResponse.success(
                        GetNoticeDtoMapper.toResponse(result),
                        "공지 조회를 성공했습니다.",
                        HttpStatus.OK
                )
        );
    }


    @GetMapping("/files/{id}/access")
    public ResponseEntity<ApiResponse<GetNoticeFileAccessDto.Response>> getNoticeFileAccess(
            @PathVariable Long id
    ) {
        GetNoticeFileAccessData.Command command =
                GetNoticeFileAccessData.Command.builder()
                        .userId(0L)
                        .noticeId(id)
                        .build();

        GetNoticeFileAccessData.Result result =
                getNoticeFileAccessUseCase.execute(command);

        return ResponseEntity.ok(
                ApiResponse.success(
                        GetNoticeFileAccessMapper.toResponse(result),
                        "첨부 파일 조회 URL을 성공적으로 발급했습니다.",
                        HttpStatus.OK
                )
        );
    }


    @PostMapping("/files/presign")
    public ResponseEntity<ApiResponse<IssueNoticeFilePresignDto.Response>> issueNoticeFilePresign() {
        IssueNoticeFilePresignData.Command command =
                IssueNoticeFilePresignData.Command.builder()
                        .userId(0L)
                        .build();

        IssueNoticeFilePresignData.Result result =
                issueNoticeFilePresignUseCase.execute(command);

        return ResponseEntity.ok(
                ApiResponse.success(
                        IssueNoticeFilePresignMapper.toResponse(result),
                        "첨부 파일 업로드 URL을 성공적으로 발급했습니다.",
                        HttpStatus.OK
                )
        );
    }


    @PostMapping
    public ResponseEntity<ApiResponse<?>> createNotice(
            @Valid @RequestBody CreateNoticeDto.Request request
    ) {
        CreateNoticeData.Command command =
                request.toCommand(0L);

        createNoticeUseCase.execute(command);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "공지를 성공적으로 등록했습니다.",
                        HttpStatus.OK
                )
        );
    }


    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateNotice(
            @Valid @RequestBody UpdateNoticeDto.Request request,
            @PathVariable Long id
    ) {
        UpdateNoticeData.Command command =
                request.toCommand(id, 0L);

        updateNoticeUseCase.execute(command);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "공지를 성공적으로 수정했습니다.",
                        HttpStatus.OK
                )
        );
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> deleteNotice(
            @PathVariable Long id
    ) {
        DeleteNoticeData.Command command =
                DeleteNoticeData.Command.builder()
                        .noticeId(id)
                        .userId(0L)
                        .build();

        deleteNoticeUseCase.execute(command);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "공지를 성공적으로 삭제했습니다.",
                        HttpStatus.OK
                )
        );
    }
}
