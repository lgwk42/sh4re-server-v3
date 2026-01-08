package com.process.sh4re.domain.assignment.application.mapper.student.find;

import com.process.sh4re.domain.assignment.application.data.student.FindAssignmentDetailedData;
import com.process.sh4re.domain.assignment.application.mapper.vo.TestCasesVoMapper;
import com.process.sh4re.domain.assignment.domain.entity.GroupAssignment;
import com.process.sh4re.domain.assignment.domain.entity.TestCase;
import com.process.sh4re.domain.submission.domain.entity.Submission;
import com.process.sh4re.domain.submission.presentation.mapper.vo.MySubmissionVoMapper;
import com.process.sh4re.domain.submission.vo.MySubmissionVo;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FindAssignmentDetailedDataMapper {

    public static FindAssignmentDetailedData.Result toResult(
            GroupAssignment groupAssignment, Submission submission, List<TestCase> testCases
    ) {
        return FindAssignmentDetailedData.Result.builder()
                .id(groupAssignment.getId())
                .subjectId(groupAssignment.getGroup().getSubject().getId())
                .unitId(groupAssignment.getAssignment().getUnit().getId())
                .title(groupAssignment.getAssignment().getTitle())
                .description(groupAssignment.getAssignment().getDescription())
                .authorName(groupAssignment.getAssignment().getUser().getName())
                .testCases(TestCasesVoMapper.toVo(testCases))
                .mySubmission(MySubmissionVoMapper.toVo(submission))
                .attachedFiles(groupAssignment.getAssignment().getAttachedFiles())
                .deadline(groupAssignment.getDeadline())
                .status(groupAssignment.getStatus())
                .build();
    }
}
