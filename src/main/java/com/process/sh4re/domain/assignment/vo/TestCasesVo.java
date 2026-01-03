package com.process.sh4re.domain.assignment.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;

public class TestCasesVo {
        @Builder
        public record TestCase(
                @NotNull(message = "테스트케이스 ID는 필수입니다.")
                Long id,

                @NotBlank(message = "입력값은 필수입니다.")
                String input,

                @NotBlank(message = "출력값은 필수입니다.")
                String output,

                @JsonProperty("is_public")
                @NotNull(message = "공개 여부는 필수입니다.")
                Boolean isPublic
        ) {
        }

        @Builder
        public record Response(
                @JsonProperty("test_cases")
                @NotEmpty(message = "테스트케이스 목록은 비어 있을 수 없습니다.")
                List<TestCase> testCases
        ) {
        }
}
