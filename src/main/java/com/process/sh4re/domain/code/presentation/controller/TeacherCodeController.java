package com.process.sh4re.domain.code.presentation.controller;

import com.process.sh4re.domain.code.application.data.DeleteCodeData;
import com.process.sh4re.domain.code.application.data.HideCodeByTeacherData;
import com.process.sh4re.domain.code.application.usecase.DeleteCodeByTeacherUseCase;
import com.process.sh4re.domain.code.application.usecase.HideCodeByTeacherUseCase;
import com.process.sh4re.domain.code.presentation.dto.DeleteCodeDto;
import com.process.sh4re.domain.code.presentation.dto.HideCodeByTeacherDto;
import com.process.sh4re.domain.code.presentation.mapper.DeleteCodeDtoMapper;
import com.process.sh4re.domain.code.presentation.mapper.HideCodeByTeacherDtoMapper;
import com.process.sh4re.global.exception.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/teacher/codes")
@RequiredArgsConstructor
public class TeacherCodeController {
    private final DeleteCodeByTeacherUseCase deleteCodeByTeacherUseCase;
    private final DeleteCodeDtoMapper deleteCodeDtoMapper;
    private final HideCodeByTeacherUseCase hideCodeByTeacherUseCase;
    private final HideCodeByTeacherDtoMapper hideCodeByTeacherDtoMapper;

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<DeleteCodeDto.Response>> deleteCodeByTeacher(@PathVariable Long id) {
        DeleteCodeData.DeleteCodeCommand command = DeleteCodeData.DeleteCodeCommand.from(id);
        DeleteCodeData.DeleteCodeResult result = deleteCodeByTeacherUseCase.deleteCode(command);
        DeleteCodeDto.Response response = deleteCodeDtoMapper.toResponse(result);

        return ResponseEntity
                .ok()
                .body(ApiResponse.success(response, "코드 삭제를 성공했습니다.", HttpStatus.OK));
    }

    @PatchMapping("/{id}/hide")
    public ResponseEntity<ApiResponse<HideCodeByTeacherDto.Response>> hideCodeByTeacher(@PathVariable Long id, @Valid @RequestBody HideCodeByTeacherDto.Request request) {
        HideCodeByTeacherData.HideCodeByTeacherCommand command = HideCodeByTeacherData.HideCodeByTeacherCommand.from(id, request.isHidden());
        HideCodeByTeacherData.HideCodeByTeacherResult result = hideCodeByTeacherUseCase.hideCode(command);
        HideCodeByTeacherDto.Response response = hideCodeByTeacherDtoMapper.toResponse(result);

        return ResponseEntity
                .ok()
                .body(ApiResponse.success(response, "코드 숨김 처리를 성공했습니다.", HttpStatus.OK));
    }
}
