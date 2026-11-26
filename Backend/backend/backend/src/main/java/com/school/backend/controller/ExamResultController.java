package com.school.backend.controller;

import com.school.backend.entity.ExamResult;
import com.school.backend.service.ExamResultService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/results")
@CrossOrigin(origins = "*")
public class ExamResultController {

    private final ExamResultService resultService;

    public ExamResultController(ExamResultService resultService) {
        this.resultService = resultService;
    }

    @PostMapping
    public ExamResult saveResult(@RequestBody ExamResult result) {
        return resultService.saveResult(result);
    }

    @GetMapping
    public List<ExamResult> getAllResults(@RequestParam(required = false) String className) {
        if (className != null && !className.isEmpty()) {
            return resultService.getResultsByClass(className);
        }
        return resultService.getAllResults();
    }

    @GetMapping("/student/{studentId}")
    public List<ExamResult> getResultsByStudent(@PathVariable Long studentId) {
        return resultService.getResultsByStudent(studentId);
    }

    @DeleteMapping("/{id}")
    public String deleteResult(@PathVariable Long id) {
        resultService.deleteResult(id);
        return "Result deleted successfully";
    }
}
