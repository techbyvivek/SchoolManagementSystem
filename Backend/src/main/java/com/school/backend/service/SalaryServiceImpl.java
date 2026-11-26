package com.school.backend.service;

import com.school.backend.entity.Salary;
import com.school.backend.repository.SalaryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalaryServiceImpl implements SalaryService {

    private final SalaryRepository salaryRepository;

    public SalaryServiceImpl(SalaryRepository salaryRepository) {
        this.salaryRepository = salaryRepository;
    }

    @Override
    public Salary recordSalary(Salary salary) {
        if (salary.getNetSalary() == null) {
            double basic = salary.getBasicSalary() != null ? salary.getBasicSalary() : 0.0;
            double allow = salary.getAllowances() != null ? salary.getAllowances() : 0.0;
            double ded = salary.getDeductions() != null ? salary.getDeductions() : 0.0;
            salary.setNetSalary(basic + allow - ded);
        }
        return salaryRepository.save(salary);
    }

    @Override
    public List<Salary> getAllSalaries() {
        return salaryRepository.findAll();
    }

    @Override
    public List<Salary> getSalariesByTeacher(Long teacherId) {
        return salaryRepository.findByTeacherId(teacherId);
    }
}
