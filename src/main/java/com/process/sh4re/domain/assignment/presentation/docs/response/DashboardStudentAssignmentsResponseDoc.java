package com.process.sh4re.domain.assignment.presentation.docs.response;

import com.process.sh4re.domain.assignment.vo.legacy.AssignmentsVo;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "특정 학생 과제 수행 현황 조회 성공 응답", example = """
    {
        "success": true,
        "message": "특정 학생의 과제 수행 현황을 성공적으로 조회했습니다.",
        "data": {
            "assignments": [
                {
                    "id": 10,
                    "title": "정렬 과제",
                    "unit": {
                        "id": 2,
                        "name": "정렬",
                        "order_index": 1
                    },
                    "deadline": "2026-01-20T23:59:59.000+00:00",
                    "performance_rate": 0.72
                }
            ]
        }
    }
""")
public class DashboardStudentAssignmentsResponseDoc extends SuccessResponseDoc {

    @Schema(description = "학생별 과제 수행 현황")
    public AssignmentsVo data;
}
