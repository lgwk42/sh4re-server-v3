package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.GetCodeDetailData;
import com.process.sh4re.domain.code.application.mapper.GetCodeDetailDataMapper;
import com.process.sh4re.domain.code.domain.entity.Code;
import com.process.sh4re.domain.code.domain.entity.Comment;
import com.process.sh4re.domain.code.exception.CodeNotFoundException;
import com.process.sh4re.domain.code.policy.CodeAccessPolicy;
import com.process.sh4re.domain.code.repository.CodeLikeRepository;
import com.process.sh4re.domain.code.repository.CodeRepository;
import com.process.sh4re.domain.code.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Transactional(transactionManager = "tenantTransactionManager", readOnly = true)
@RequiredArgsConstructor
public class GetCodeDetailUseCase {
    private final GetCodeDetailDataMapper getCodeDetailDataMapper;
    private final CodeRepository codeRepository;
    private final CodeLikeRepository codeLikeRepository;
    private final CommentRepository commentRepository;
    private final CodeAccessPolicy codeAccessPolicy;

    public GetCodeDetailData.Result execute(GetCodeDetailData.Command command) {
        // Code 조회
        Code code = codeRepository.findById(command.codeId())
                .orElseThrow(CodeNotFoundException::new);

        // 인가 검증
        codeAccessPolicy.assertCanView(command.actor(), code);

        // 좋아요 여부 확인
        boolean isLiked = codeLikeRepository.existsByCode_IdAndUser_Id(
                command.codeId(),
                command.actor().userId()
        );

        // 댓글 조회
        List<Comment> comments = commentRepository.findAllByCodeId(command.codeId());

        return getCodeDetailDataMapper.toResult(code, isLiked, comments);
    }
}
