package com.school.backend.repository;

import com.school.backend.entity.Salary;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SalaryRepository extends JpaRepository<Salary, Long> {
    List<Salary> findByTeacherId(Long teacherId);
    List<Salary> findByMonthAndYear(String month, Integer year);
}
