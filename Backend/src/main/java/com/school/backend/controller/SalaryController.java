package com.school.backend.controller;

import com.school.backend.entity.Salary;
import com.school.backend.service.SalaryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salaries")
@CrossOrigin(origins = "*")
public class SalaryController {

    private final SalaryService salaryService;

    public SalaryController(SalaryService salaryService) {
        this.salaryService = salaryService;
    }

    @PostMapping
    public Salary recordSalary(@RequestBody Salary salary) {
        return salaryService.recordSalary(salary);
    }

    @GetMapping
    public List<Salary> getAllSalaries() {
        return salaryService.getAllSalaries();
    }

    @GetMapping("/teacher/{teacherId}")
    public List<Salary> getSalariesByTeacher(@PathVariable Long teacherId) {
        return salaryService.getSalariesByTeacher(teacherId);
    }
}
