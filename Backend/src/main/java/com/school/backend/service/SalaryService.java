package com.school.backend.service;

import com.school.backend.entity.Salary;
import java.util.List;

public interface SalaryService {
    Salary recordSalary(Salary salary);
    List<Salary> getAllSalaries();
    List<Salary> getSalariesByTeacher(Long teacherId);
}
