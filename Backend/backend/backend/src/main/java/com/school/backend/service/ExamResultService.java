package com.school.backend.service;

import com.school.backend.entity.ExamResult;
import java.util.List;

public interface ExamResultService {
    ExamResult saveResult(ExamResult result);
    List<ExamResult> getAllResults();
    List<ExamResult> getResultsByStudent(Long studentId);
    List<ExamResult> getResultsByClass(String className);
    void deleteResult(Long id);
}
