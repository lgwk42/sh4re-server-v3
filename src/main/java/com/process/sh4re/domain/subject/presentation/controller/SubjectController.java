package com.process.sh4re.domain.subject.presentation.controller;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.common.dto.ApiResponse;
import com.process.sh4re.domain.subject.application.data.CreateSubjectUnitData;
import com.process.sh4re.domain.subject.application.data.GetSubjectsListData;
import com.process.sh4re.domain.subject.application.data.UpdateSubjectUnitData;
import com.process.sh4re.domain.subject.application.usecase.CreateSubjectUnitUseCase;
import com.process.sh4re.domain.subject.application.usecase.DeleteSubjectUnitUseCase;
import com.process.sh4re.domain.subject.application.usecase.GetSubjectsListUseCase;
import com.process.sh4re.domain.subject.application.usecase.UpdateSubjectUnitUseCase;
import com.process.sh4re.domain.subject.presentation.dto.CreateSubjectUnitDto;
import com.process.sh4re.domain.subject.presentation.dto.GetSubjectsListDto;
import com.process.sh4re.domain.subject.presentation.dto.UpdateSubjectUnitDto;
import com.process.sh4re.domain.subject.presentation.mapper.CreateSubjectUnitDtoMapper;
import com.process.sh4re.domain.subject.presentation.mapper.GetSubjectsListDtoMapper;
import com.process.sh4re.domain.subject.presentation.mapper.UpdateSubjectUnitDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/subjects")
@RequiredArgsConstructor
public class SubjectController {
    private final GetSubjectsListUseCase getSubjectsListUseCase;
    private final GetSubjectsListDtoMapper getSubjectsListDtoMapper;

    @GetMapping
    public ApiResponse<GetSubjectsListDto.Response> getSubjectsList(
            @AuthenticationPrincipal AuthUser authUser) {
        GetSubjectsListData.Command command = GetSubjectsListData.Command.builder()
                .actor(authUser.toActor())
                .build();
        GetSubjectsListData.Result result = getSubjectsListUseCase.getSubjectsList(command);
        GetSubjectsListDto.Response response = getSubjectsListDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과목 목록 조회를 성공했습니다.", HttpStatus.OK);
    }

}
