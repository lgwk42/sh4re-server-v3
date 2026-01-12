package com.process.sh4re.domain.assignment.presentation.docs.response;

import com.process.sh4re.domain.assignment.vo.legacy.ClassesVo;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "반별 종합 과제 수행 현황 조회 성공 응답", example = """
    {
        "success": true,
        "message": "반별 종홥 과제 수행 현황을 성공적으로 조회했습니다.",
        "data": {
            "classes": [
                {
                    "class_number": 1,
                    "performance_rate": 0.85
                }
            ]
        }
    }
""")
public class DashboardClassesResponseDoc extends SuccessResponseDoc {

    @Schema(description = "반별 수행 현황")
    public ClassesVo data;
}
