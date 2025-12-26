package com.process.sh4re.domain.code.presentation.controller;

import java.net.URI;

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

import com.process.sh4re.domain.code.application.data.CreateCodeData;
import com.process.sh4re.domain.code.application.data.DeleteCodeData;
import com.process.sh4re.domain.code.application.data.GetCodeDetailData;
import com.process.sh4re.domain.code.application.data.GetCodesListData;
import com.process.sh4re.domain.code.application.data.LikeCodeData;
import com.process.sh4re.domain.code.application.data.UpdateCodeData;
import com.process.sh4re.domain.code.application.usecase.CreateCodeUseCase;
import com.process.sh4re.domain.code.application.usecase.DeleteCodeUseCase;
import com.process.sh4re.domain.code.application.usecase.GetCodeDetailUseCase;
import com.process.sh4re.domain.code.application.usecase.GetCodesListUseCase;
import com.process.sh4re.domain.code.application.usecase.LikeCodeUseCase;
import com.process.sh4re.domain.code.application.usecase.UpdateCodeUseCase;
import com.process.sh4re.domain.code.presentation.dto.CreateCodeDto;
import com.process.sh4re.domain.code.presentation.dto.DeleteCodeDto;
import com.process.sh4re.domain.code.presentation.dto.GetCodeDetailDto;
import com.process.sh4re.domain.code.presentation.dto.GetCodesListDto;
import com.process.sh4re.domain.code.presentation.dto.LikeCodeDto;
import com.process.sh4re.domain.code.presentation.dto.UpdateCodeDto;
import com.process.sh4re.domain.code.presentation.mapper.CreateCodeDtoMapper;
import com.process.sh4re.domain.code.presentation.mapper.DeleteCodeDtoMapper;
import com.process.sh4re.domain.code.presentation.mapper.GetCodeDetailDtoMapper;
import com.process.sh4re.domain.code.presentation.mapper.GetCodesListDtoMapper;
import com.process.sh4re.domain.code.presentation.mapper.LikeCodeDtoMapper;
import com.process.sh4re.domain.code.presentation.mapper.UpdateCodeDtoMapper;
import com.process.sh4re.global.dto.ApiResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/codes")
@RequiredArgsConstructor
public class CodeController {

    private final CreateCodeUseCase createCodeUseCase;
    private final UpdateCodeUseCase updateCodeUseCase;
    private final LikeCodeUseCase likeCodeUseCase;
    private final DeleteCodeUseCase deleteCodeUseCase;
    private final GetCodeDetailUseCase getCodeDetailUseCase;
    private final GetCodesListUseCase getCodesListUseCase;
    private final CreateCodeDtoMapper createCodeMapper;
    private final UpdateCodeDtoMapper updateCodeDtoMapper;
    private final LikeCodeDtoMapper likeCodeDtoMapper;
    private final DeleteCodeDtoMapper deleteCodeDtoMapper;
    private final GetCodeDetailDtoMapper getCodeDetailDtoMapper;
    private final GetCodesListDtoMapper getCodesListDtoMapper;

    @GetMapping
    public ResponseEntity<ApiResponse<GetCodesListDto.Response>> getCodesList(
            @RequestParam(name = "subject_id") Long subjectId,
            @RequestParam(name = "author_id", required = false) Long authorId,
            @RequestParam(name = "sort", required = false, defaultValue = "POPULAR") String sort) {

        GetCodesListDto.Request request = new GetCodesListDto.Request(subjectId, authorId, sort);
        GetCodesListData.GetCodesListCommand command = request.toCommand();
        GetCodesListData.GetCodesListResult result = getCodesListUseCase.getCodesList(command);
        GetCodesListDto.Response response = getCodesListDtoMapper.toResponse(result);

        return ResponseEntity
                .ok()
                .body(ApiResponse.success(response, "코드 목록 조회를 성공했습니다.", HttpStatus.OK));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GetCodeDetailDto.Response>> getCodeDetail(@PathVariable Long id) {

        GetCodeDetailData.GetCodeDetailCommand command = GetCodeDetailData.GetCodeDetailCommand.from(id);
        GetCodeDetailData.GetCodeDetailResult result = getCodeDetailUseCase.getCodeDetail(command);
        GetCodeDetailDto.Response response = getCodeDetailDtoMapper.toResponse(result);

        return ResponseEntity
                .ok()
                .body(ApiResponse.success(response, "코드 상세 조회를 성공했습니다.", HttpStatus.OK));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CreateCodeDto.Response>> createCode(@Valid @RequestBody CreateCodeDto.Request request) {

        CreateCodeData.CreateCodeCommand command = request.toCommand();
        CreateCodeData.CreateCodeResult result = createCodeUseCase.createCode(command);
        CreateCodeDto.Response response = createCodeMapper.toResponse(result);

        return ResponseEntity
                .created(URI.create("/api/codes/" + result.codeId()))
                .body(ApiResponse.success(response, "코드 등록을 성공했습니다.", HttpStatus.CREATED));

    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<UpdateCodeDto.Response>> updateCode(@PathVariable Long id, @Valid @RequestBody UpdateCodeDto.Request request) {

        UpdateCodeData.UpdateCodeCommand command = request.toCommand(id);
        UpdateCodeData.UpdateCodeResult result = updateCodeUseCase.updateCode(command);
        UpdateCodeDto.Response response = updateCodeDtoMapper.toResponse(result);

        return ResponseEntity
                .ok()
                .body(ApiResponse.success(response, "코드 수정을 성공했습니다.", HttpStatus.OK));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<DeleteCodeDto.Response>> deleteCode(@PathVariable Long id) {

        DeleteCodeData.DeleteCodeCommand command = DeleteCodeData.DeleteCodeCommand.from(id);
        DeleteCodeData.DeleteCodeResult result = deleteCodeUseCase.deleteCode(command);
        DeleteCodeDto.Response response = deleteCodeDtoMapper.toResponse(result);

        return ResponseEntity
                .ok()
                .body(ApiResponse.success(response, "코드 삭제를 성공했습니다.", HttpStatus.OK));
    }

    @PostMapping("/{id}/like")
    public ResponseEntity<ApiResponse<LikeCodeDto.Response>> likeCode(@PathVariable Long id) {

        LikeCodeData.LikeCodeCommand command = LikeCodeData.LikeCodeCommand.from(id);
        LikeCodeData.LikeCodeResult result = likeCodeUseCase.likeCode(command);
        LikeCodeDto.Response response = likeCodeDtoMapper.toResponse(result);

        return ResponseEntity
                .ok()
                .body(ApiResponse.success(response, "좋아요 상태 변경을 성공했습니다.", HttpStatus.OK));
    }
}
