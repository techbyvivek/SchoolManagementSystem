package com.school.backend.service;

import com.school.backend.entity.ExamResult;
import com.school.backend.repository.ExamResultRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExamResultServiceImpl implements ExamResultService {

    private final ExamResultRepository resultRepository;

    public ExamResultServiceImpl(ExamResultRepository resultRepository) {
        this.resultRepository = resultRepository;
    }

    @Override
    public ExamResult saveResult(ExamResult result) {
        if (result.getPercentage() == null && result.getMarksObtained() != null && result.getMaxMarks() != null && result.getMaxMarks() > 0) {
            double pct = (result.getMarksObtained() / result.getMaxMarks()) * 100.0;
            result.setPercentage(Math.round(pct * 100.0) / 100.0);
            if (result.getGrade() == null) {
                if (pct >= 90) result.setGrade("A+");
                else if (pct >= 80) result.setGrade("A");
                else if (pct >= 70) result.setGrade("B");
                else if (pct >= 60) result.setGrade("C");
                else if (pct >= 40) result.setGrade("D");
                else result.setGrade("F");
            }
            result.setStatus(pct >= 33 ? "Passed" : "Failed");
        }
        return resultRepository.save(result);
    }

    @Override
    public List<ExamResult> getAllResults() {
        return resultRepository.findAll();
    }

    @Override
    public List<ExamResult> getResultsByStudent(Long studentId) {
        return resultRepository.findByStudentId(studentId);
    }

    @Override
    public List<ExamResult> getResultsByClass(String className) {
        return resultRepository.findByClassName(className);
    }

    @Override
    public void deleteResult(Long id) {
        resultRepository.deleteById(id);
    }
}
