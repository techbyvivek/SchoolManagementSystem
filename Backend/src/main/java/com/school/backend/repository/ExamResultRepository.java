package com.school.backend.repository;

import com.school.backend.entity.ExamResult;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ExamResultRepository extends JpaRepository<ExamResult, Long> {
    List<ExamResult> findByStudentId(Long studentId);
    List<ExamResult> findByClassName(String className);
    List<ExamResult> findByExamName(String examName);
}
