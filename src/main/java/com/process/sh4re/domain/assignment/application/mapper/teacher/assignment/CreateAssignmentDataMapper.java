package com.process.sh4re.domain.assignment.application.mapper.teacher.assignment;

import com.process.sh4re.domain.assignment.application.data.teacher.assignment.CreateAssignmentData;
import com.process.sh4re.domain.assignment.application.mapper.vo.TestCasesVoMapper;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import com.process.sh4re.domain.assignment.domain.entity.TestCase;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CreateAssignmentDataMapper {
    public static CreateAssignmentData.Result toResult(Assignment assignment, List<TestCase> testCases) {
        return CreateAssignmentData.Result.builder()
                .id(assignment.getId())
                .subjectId(assignment.getUnit().getSubject().getId())
                .title(assignment.getTitle())
                .description(assignment.getDescription())
                .inputDescription(assignment.getInputDescription())
                .outputDescription(assignment.getOutputDescription())
                .attachedFiles(assignment.getAttachedFiles())
                .testCases(TestCasesVoMapper.toVo(testCases))
                .deadline(assignment.getDeadline())
                .unitId(assignment.getUnit().getId())
                .build();
    }
}
