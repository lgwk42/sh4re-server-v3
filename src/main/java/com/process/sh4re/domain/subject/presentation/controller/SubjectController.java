package com.process.sh4re.domain.subject.presentation.controller;

import com.process.sh4re.domain.subject.application.data.GetSubjectsListData;
import com.process.sh4re.domain.subject.application.usecase.GetSubjectsListUseCase;
import com.process.sh4re.domain.subject.presentation.dto.GetSubjectsListDto;
import com.process.sh4re.domain.subject.presentation.mapper.GetSubjectsListDtoMapper;
import com.process.sh4re.global.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/subjects")
@RequiredArgsConstructor
public class SubjectController {

    private final GetSubjectsListUseCase getSubjectsListUseCase;
    private final GetSubjectsListDtoMapper getSubjectsListDtoMapper;

    @GetMapping
    public ResponseEntity<ApiResponse<GetSubjectsListDto.Response>> getSubjectsList() {
        GetSubjectsListData.GetSubjectsListCommand command = GetSubjectsListData.GetSubjectsListCommand.builder().build();
        GetSubjectsListData.GetSubjectsListResult result = getSubjectsListUseCase.getSubjectsList(command);
        GetSubjectsListDto.Response response = getSubjectsListDtoMapper.toResponse(result);

        return ResponseEntity
                .ok()
                .body(ApiResponse.success(response, "과목 목록 조회를 성공했습니다.", HttpStatus.OK));
    }
}
