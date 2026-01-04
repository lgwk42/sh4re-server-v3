package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.LikeCodeData;
import com.process.sh4re.domain.code.domain.entity.Code;
import com.process.sh4re.domain.code.domain.entity.CodeLike;
import com.process.sh4re.domain.code.exception.CodeNotFoundException;
import com.process.sh4re.domain.code.policy.CodeAccessPolicy;
import com.process.sh4re.domain.code.repository.CodeLikeRepository;
import com.process.sh4re.domain.code.repository.CodeRepository;
import com.process.sh4re.domain.user.repository.UserRepository;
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
    private final CodeAccessPolicy codeAccessPolicy;
    private final UserRepository userRepository;

    public LikeCodeData.Result execute(LikeCodeData.Command command) {

        Code code = codeRepository.findById(command.codeId())
                .orElseThrow(CodeNotFoundException::new);

        codeAccessPolicy.assertCanView(command.actor(), code);

        // 좋아요 여부 확인
        Optional<CodeLike> existingLike = codeLikeRepository
                .findByCode_IdAndUser_Id(command.codeId(), command.actor().userId());

        boolean isLiked;
        if (existingLike.isPresent()) {
            // 좋아요 취소
            codeLikeRepository.delete(existingLike.get());
            codeRepository.decreaseLikeCount(command.codeId());
            isLiked = false;
        } else {
            // 좋아요 추가
            CodeLike codeLike = CodeLike.builder()
                    .code(codeRepository.getReferenceById(command.codeId()))
                    .user(userRepository.getReferenceById(command.actor().userId()))
                    .build();
            codeLikeRepository.save(codeLike);
            codeRepository.increaseLikeCount(command.codeId());
            isLiked = true;
        }

        // 업데이트된 좋아요 수 조회
        code = codeRepository.findById(command.codeId())
                .orElseThrow(CodeNotFoundException::new);

        return LikeCodeData.Result.builder()
                .id(code.getId())
                .isLiked(isLiked)
                .likeCount(code.getLikeCount())
                .build();
    }
}
