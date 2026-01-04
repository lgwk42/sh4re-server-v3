package com.process.sh4re.domain.unit.repository;

import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.unit.domain.entity.Unit;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class UnitRepositoryTest {

    @Autowired
    private UnitRepository unitRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    @DisplayName("COALESCE 테스트: subjectId에 Unit이 없을 때 0을 반환한다")
    void findMaxOrderIndexBySubjectId_NoUnits_ReturnsZero() {
        // given
        Long subjectId = 999L; // 존재하지 않는 subjectId

        // when
        Integer maxOrderIndex = unitRepository.findMaxOrderIndexBySubjectId(subjectId);

        // then
        assertThat(maxOrderIndex).isEqualTo(0);
    }

    @Test
    @DisplayName("subjectId에 Unit이 하나만 있을 때 해당 orderIndex를 반환한다")
    void findMaxOrderIndexBySubjectId_OneUnit_ReturnsOrderIndex() {
        // given
        Subject subject = Subject.builder()
                .name("Test Subject")
                .year(2024)
                .grade(1)
                .build();
        entityManager.persist(subject);
        entityManager.flush();
        
        Long subjectId = subject.getId();
        Unit unit = Unit.builder()
                .subjectId(subjectId)
                .unitTitle("Test Unit")
                .unitDescription("Test Description")
                .unitOrderIndex(5)
                .userId(1L)
                .build();
        entityManager.persist(unit);
        entityManager.flush();

        // when
        Integer maxOrderIndex = unitRepository.findMaxOrderIndexBySubjectId(subjectId);

        // then
        assertThat(maxOrderIndex).isEqualTo(5);
    }

    @Test
    @DisplayName("subjectId에 여러 Unit이 있을 때 최대 orderIndex를 반환한다")
    void findMaxOrderIndexBySubjectId_MultipleUnits_ReturnsMaxOrderIndex() {
        // given
        Subject subject = Subject.builder()
                .name("Test Subject")
                .year(2024)
                .grade(1)
                .build();
        entityManager.persist(subject);
        entityManager.flush();
        
        Long subjectId = subject.getId();
        
        Unit unit1 = Unit.builder()
                .subjectId(subjectId)
                .unitTitle("Unit 1")
                .unitDescription("Description 1")
                .unitOrderIndex(1)
                .userId(1L)
                .build();
        
        Unit unit2 = Unit.builder()
                .subjectId(subjectId)
                .unitTitle("Unit 2")
                .unitDescription("Description 2")
                .unitOrderIndex(3)
                .userId(1L)
                .build();
        
        Unit unit3 = Unit.builder()
                .subjectId(subjectId)
                .unitTitle("Unit 3")
                .unitDescription("Description 3")
                .unitOrderIndex(2)
                .userId(1L)
                .build();
        
        entityManager.persist(unit1);
        entityManager.persist(unit2);
        entityManager.persist(unit3);
        entityManager.flush();

        // when
        Integer maxOrderIndex = unitRepository.findMaxOrderIndexBySubjectId(subjectId);

        // then
        assertThat(maxOrderIndex).isEqualTo(3); // 1, 2, 3 중 최대값
    }

    @Test
    @DisplayName("다른 subjectId의 Unit은 영향을 주지 않는다")
    void findMaxOrderIndexBySubjectId_DifferentSubjects_ReturnsCorrectMax() {
        // given
        Subject targetSubject = Subject.builder()
                .name("Target Subject")
                .year(2024)
                .grade(1)
                .build();
        Subject otherSubject = Subject.builder()
                .name("Other Subject")
                .year(2024)
                .grade(2)
                .build();
        entityManager.persist(targetSubject);
        entityManager.persist(otherSubject);
        entityManager.flush();
        
        Long targetSubjectId = targetSubject.getId();
        Long otherSubjectId = otherSubject.getId();
        
        // targetSubjectId의 Unit들
        Unit unit1 = Unit.builder()
                .subjectId(targetSubjectId)
                .unitTitle("Target Unit")
                .unitDescription("Description")
                .unitOrderIndex(2)
                .userId(1L)
                .build();
        
        // otherSubjectId의 Unit (더 큰 orderIndex)
        Unit unit2 = Unit.builder()
                .subjectId(otherSubjectId)
                .unitTitle("Other Unit")
                .unitDescription("Description")
                .unitOrderIndex(10)
                .userId(1L)
                .build();
        
        entityManager.persist(unit1);
        entityManager.persist(unit2);
        entityManager.flush();

        // when
        Integer maxOrderIndex = unitRepository.findMaxOrderIndexBySubjectId(targetSubjectId);

        // then
        assertThat(maxOrderIndex).isEqualTo(2); // 다른 subject의 10은 무시됨
    }
}
