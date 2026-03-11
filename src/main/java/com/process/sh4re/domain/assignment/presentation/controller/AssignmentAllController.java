package com.process.sh4re.domain.assignment.presentation.controller;

import com.process.sh4re.domain.assignment.application.data.all.MakeFileAccessUrlData;
import com.process.sh4re.domain.assignment.application.data.all.PresignAssignmentData;
import com.process.sh4re.domain.assignment.application.usecase.all.MakeFileAccessUrlUseCase;
import com.process.sh4re.domain.assignment.application.usecase.all.PresignAssignmentUseCase;
import com.process.sh4re.domain.assignment.presentation.dto.all.MakeFileAccessUrlDto;
import com.process.sh4re.domain.assignment.presentation.dto.all.PresignAssignmentDto;
import com.process.sh4re.domain.assignment.presentation.docs.controller.AssignmentAllControllerDocument;
import com.process.sh4re.domain.assignment.presentation.mapper.all.MakeFileAccessUrlDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.all.PresignAssignmentDtoMapper;
import com.process.sh4re.domain.common.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentAllController implements AssignmentAllControllerDocument {
    private final PresignAssignmentUseCase presignAssignmentUseCase;
    private final MakeFileAccessUrlUseCase makeFileAccessUrlUseCase;

    // 파일 업로드 - uploadUrl 생성
    @PostMapping("/files/presign")
    public ResponseEntity<ApiResponse<PresignAssignmentDto.Response>> uploadAssignment(
            @Valid @RequestBody PresignAssignmentDto.Request request
    ) {
        PresignAssignmentData.Command command = request.toCommand();
        PresignAssignmentData.Result result = presignAssignmentUseCase.execute(command);
        PresignAssignmentDto.Response response = PresignAssignmentDtoMapper.toResponse(result);

        return ApiResponse.success(response, "첨부 파일이 성공적으로 업로드됐습니다.", HttpStatus.CREATED);
    }

    // 파일 접근 - accessUrl 생성
    @GetMapping("files/{id}/access")
    public ResponseEntity<ApiResponse<MakeFileAccessUrlDto.Response>> makeFileAccessUrl(
            @PathVariable Long id
    ) {
        MakeFileAccessUrlData.Result result = makeFileAccessUrlUseCase.execute(id);
        MakeFileAccessUrlDto.Response response = MakeFileAccessUrlDtoMapper.toResponse(result);

        return ApiResponse.success(response, "첨부 파일 조회 URL을 성공적으로 발급했습니다.", HttpStatus.OK);
    }
}
