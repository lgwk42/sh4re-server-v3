package com.process.sh4re.domain.code.presentation.controller;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.code.application.data.DeleteCodeData;
import com.process.sh4re.domain.code.application.data.HideCodeByTeacherData;
import com.process.sh4re.domain.code.application.usecase.DeleteCodeByTeacherUseCase;
import com.process.sh4re.domain.code.application.usecase.HideCodeByTeacherUseCase;
import com.process.sh4re.domain.code.presentation.docs.controller.TeacherCodeControllerDocument;
import com.process.sh4re.domain.code.presentation.dto.DeleteCodeDto;
import com.process.sh4re.domain.code.presentation.dto.HideCodeByTeacherDto;
import com.process.sh4re.domain.code.presentation.mapper.DeleteCodeDtoMapper;
import com.process.sh4re.domain.code.presentation.mapper.HideCodeByTeacherDtoMapper;
import com.process.sh4re.domain.common.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/teacher/codes")
@RequiredArgsConstructor
public class TeacherCodeController implements TeacherCodeControllerDocument {
    private final DeleteCodeByTeacherUseCase deleteCodeByTeacherUseCase;
    private final DeleteCodeDtoMapper deleteCodeDtoMapper;
    private final HideCodeByTeacherUseCase hideCodeByTeacherUseCase;
    private final HideCodeByTeacherDtoMapper hideCodeByTeacherDtoMapper;

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<DeleteCodeDto.Response>> deleteCodeByTeacher(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id) {

        Actor actor = authUser.toActor();
        DeleteCodeData.Command command = DeleteCodeData.Command.builder()
                .actor(actor)
                .codeId(id)
                .build();
        DeleteCodeData.Result result = deleteCodeByTeacherUseCase.execute(command);
        DeleteCodeDto.Response response = deleteCodeDtoMapper.toResponse(result);

        return ApiResponse.success(response, "코드 삭제를 성공했습니다.", HttpStatus.OK);
    }

    @PatchMapping("/{id}/hide")
    public ResponseEntity<ApiResponse<HideCodeByTeacherDto.Response>> hideCodeByTeacher(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id,
            @Valid @RequestBody HideCodeByTeacherDto.Request request) {

        Actor actor = authUser.toActor();
        HideCodeByTeacherData.Command command = HideCodeByTeacherData.Command.builder()
                .actor(actor)
                .codeId(id)
                .isHidden(request.isHidden())
                .build();
        HideCodeByTeacherData.Result result = hideCodeByTeacherUseCase.execute(command);
        HideCodeByTeacherDto.Response response = hideCodeByTeacherDtoMapper.toResponse(result);

        return ApiResponse.success(response, "코드 숨김 혹은 보임 처리를 성공했습니다.", HttpStatus.OK);
    }
}
