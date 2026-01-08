package com.process.sh4re.domain.assignment.application.mapper.student.find;

import com.process.sh4re.domain.assignment.application.data.student.FindUnitAssignmentsData;
import com.process.sh4re.domain.assignment.vo.UnitAssignmentVo;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FindUnitAssignmentsDataMapper {
    public static FindUnitAssignmentsData.Result toResult(List<UnitAssignmentVo> unitAssignmentsVo) {
        return FindUnitAssignmentsData.Result.builder()
                .unitAssignments(unitAssignmentsVo)
                .build();
    }
}
