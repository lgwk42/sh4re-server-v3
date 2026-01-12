package com.process.sh4re.domain.assignment.presentation.docs.response;

import com.process.sh4re.domain.assignment.vo.legacy.StudentsVo;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "특정 과제 학생별 수행 현황 조회 성공 응답", example = """
    {
        "success": true,
        "message": "특정 과제의 학생별 수행 현황을 성공적으로 조회했습니다.",
        "data": {
            "students": [
                {
                    "id": 5,
                    "name": "김철수",
                    "student_number": 12,
                    "status": "SUBMITTED"
                }
            ]
        }
    }
""")
public class DashboardAssignmentStudentsResponseDoc extends SuccessResponseDoc {

    @Schema(description = "학생별 수행 현황")
    public StudentsVo data;
}
