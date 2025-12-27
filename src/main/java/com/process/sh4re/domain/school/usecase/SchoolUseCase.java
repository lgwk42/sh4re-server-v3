package com.process.sh4re.domain.school.usecase;

import java.util.Optional;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.process.sh4re.domain.school.domain.School;
import com.process.sh4re.domain.school.repository.SchoolRepository;

@Service
@Transactional(transactionManager = "mainTransactionManager")
@RequiredArgsConstructor
public class SchoolUseCase {

    private final SchoolRepository schoolRepository;

    public Optional<School> findByCode(String code) {
        return schoolRepository.findBySchoolCode(code);
    }

    public Optional<School> findById(Long id) {
        return schoolRepository.findById(id);
    }

    public School save(School school) {
        return schoolRepository.save(school);
    }
}
