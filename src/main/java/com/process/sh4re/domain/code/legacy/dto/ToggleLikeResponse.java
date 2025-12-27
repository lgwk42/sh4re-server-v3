//package com.process.sh4re.domain.code.legacy.dto;
//
//import jakarta.validation.constraints.NotNull;
//import lombok.Builder;
//
//@Builder
//public record ToggleLikeResponse(
//        @NotNull(message = "좋아요 유무의 정보는 필수 반환값입니다.")
//        Boolean isLiked,
//        @NotNull(message = "좋아요 수는 필수 반환값입니다.")
//        Long likeCount
//) {
//        public static ToggleLikeResponse from(Boolean isLiked, Long likeCount) {
//                return ToggleLikeResponse.builder()
//                        .isLiked(isLiked)
//                        .likeCount(likeCount)
//                        .build();
//        }
//}