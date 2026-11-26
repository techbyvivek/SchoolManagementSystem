package com.school.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "salaries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Salary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long teacherId;
    private String teacherName;
    private String employeeId;
    private String month; // e.g. "October"
    private Integer year = 2026;

    private Double basicSalary;
    private Double allowances = 0.0;
    private Double deductions = 0.0;
    private Double netSalary;

    private String paymentDate;
    private String paymentMode = "Bank Transfer";
    private String status = "Paid"; // Paid, Pending

    private LocalDateTime createdAt = LocalDateTime.now();
}
