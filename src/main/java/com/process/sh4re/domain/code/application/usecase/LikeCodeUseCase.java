package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.code.application.data.LikeCodeData;
import com.process.sh4re.domain.code.domain.entity.Code;
import com.process.sh4re.domain.code.domain.entity.CodeLike;
import com.process.sh4re.domain.code.exception.CodeNotFoundException;
import com.process.sh4re.domain.code.repository.CodeLikeRepository;
import com.process.sh4re.domain.code.repository.CodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class LikeCodeUseCase {
    private final CodeRepository codeRepository;
    private final CodeLikeRepository codeLikeRepository;

    public LikeCodeData.Result execute(LikeCodeData.Command command) {
        // Code 조회
        Code code = codeRepository.findById(command.codeId())
                .orElseThrow(CodeNotFoundException::new);

        // 좋아요 여부 확인
        Optional<CodeLike> existingLike = codeLikeRepository
                .findByCodeIdAndUserId(command.codeId(), command.actor().userId());

        boolean isLiked;
        if (existingLike.isPresent()) {
            // 좋아요 취소
            codeLikeRepository.delete(existingLike.get());
            codeRepository.decreaseLikeCount(code.getId());
            isLiked = false;
        } else {
            // 좋아요 추가
            CodeLike codeLike = CodeLike.builder()
                    .codeId(code.getId())
                    .userId(command.actor().userId())
                    .build();
            codeLikeRepository.save(codeLike);
            codeRepository.increaseLikeCount(code.getId());
            isLiked = true;
        }

        // 갱신된 코드 조회
        Code updatedCode = codeRepository.findById(command.codeId())
                .orElseThrow(CodeNotFoundException::new);

        return LikeCodeData.Result.builder()
                .id(updatedCode.getId())
                .isLiked(isLiked)
                .likeCount(updatedCode.getLikeCount())
                .build();
    }
}
