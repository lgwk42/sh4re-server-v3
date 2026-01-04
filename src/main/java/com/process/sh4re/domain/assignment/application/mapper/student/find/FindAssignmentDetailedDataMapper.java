package com.process.sh4re.domain.assignment.application.mapper.student.find;

import com.process.sh4re.domain.assignment.application.data.student.find.FindAssignmentDetailedData;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import com.process.sh4re.domain.assignment.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.vo.MySubmissionVo;
import com.process.sh4re.domain.assignment.vo.TestCasesVo;
import org.springframework.stereotype.Component;

@Component
public class FindAssignmentDetailedDataMapper {
    public static FindAssignmentDetailedData.Result toResult(
            Assignment assignment,
            TestCasesVo.Vo testCasesVo,
            MySubmissionVo mySubmissionVo,
            String authorName,
            AttachedFilesVo.Vo attachedFiles
    ) {
        return FindAssignmentDetailedData.Result.builder()
                .id(assignment.getId())
                .subjectId(assignment.getSubject().getId())
                .unitId(assignment.getUnit().getId())
                .title(assignment.getTitle())
                .description(assignment.getDescription())
                .testCases(testCasesVo)
                .mySubmission(mySubmissionVo)
                //TODO: 유저의 고유 데드라인으로 수정
                .deadline(assignment.getDefaultDeadline())
                .status(assignment.getStatus())
                .authorName(authorName)
                .attachedFiles(attachedFiles)
                .build();
    }
}
