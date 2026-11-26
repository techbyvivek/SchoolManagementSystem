package com.school.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "fees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Fee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long studentId;
    private String studentName;
    private String admissionNumber;
    private String className;
    private String feeType; // Tuition Fee, Transport Fee, Exam Fee, Sports Fee, Library Fee

    private Double totalAmount;
    private Double paidAmount = 0.0;
    private Double balance;
    private String dueDate;
    private String status = "Pending"; // Paid, Pending, Partial, Overdue

    private LocalDateTime createdAt = LocalDateTime.now();
}
