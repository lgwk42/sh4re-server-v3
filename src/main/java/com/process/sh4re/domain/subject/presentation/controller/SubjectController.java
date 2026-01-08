package com.process.sh4re.domain.subject.presentation.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.common.dto.ApiResponse;
import com.process.sh4re.domain.subject.application.data.GetSubjectsListData;
import com.process.sh4re.domain.subject.application.usecase.GetSubjectsListUseCase;
import com.process.sh4re.domain.subject.presentation.dto.GetSubjectsListDto;
import com.process.sh4re.domain.subject.presentation.mapper.GetSubjectsListDtoMapper;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/subjects")
@RequiredArgsConstructor
public class SubjectController implements com.process.sh4re.domain.subject.presentation.docs.controller.SubjectControllerDocument {
    private final GetSubjectsListUseCase getSubjectsListUseCase;

    @GetMapping
    public ResponseEntity<ApiResponse<GetSubjectsListDto.Response>> getSubjectsList(
            @AuthenticationPrincipal AuthUser authUser,
            @RequestParam(required = false) Integer year) {

        GetSubjectsListDto.Request request = new GetSubjectsListDto.Request();
        GetSubjectsListData.Command command = request.toCommand(authUser.toActor());

        GetSubjectsListData.Result result = getSubjectsListUseCase.getSubjectsList(command);
        GetSubjectsListDto.Response response = GetSubjectsListDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과목 목록 조회를 성공했습니다.", HttpStatus.OK);
    }
}
