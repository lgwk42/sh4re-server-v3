//package com.process.sh4re.domain.handout.legacy.dto;
//
//import com.process.sh4re.domain.handout.domain.Handout;
//import jakarta.validation.constraints.NotNull;
//import lombok.Builder;
//
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//@Builder
//public record GetAllHandoutsResponse(
//        @NotNull(message = "과제 제출 정보는 필수 반환값입니다.")
//        List<HandoutInfoResponse> handouts,
//        @NotNull(message = "페이지는 필수 반환값입니다.")
//        Integer page,
//        @NotNull(message = "크기는 필수 반환값입니다.")
//        Integer size
//) {
//    public static GetAllHandoutsResponse from(Map<List<Handout>, Integer> response) {
//        Map.Entry<List<Handout>, Integer> entry = response.entrySet().iterator().next();
//        List<Handout> handouts = entry.getKey();
//        Integer page = entry.getValue();
//
//        List<HandoutInfoResponse> handoutResponses = handouts.stream()
//                .map(HandoutInfoResponse::from)
//                .collect(Collectors.toList());
//
//        return GetAllHandoutsResponse.builder()
//                .handouts(handoutResponses)
//                .page(page)
//                .size(handouts.size())
//                .build();
//    }
//}
