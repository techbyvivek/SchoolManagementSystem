package com.school.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "exam_results")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExamResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String examName; // Mid-Term Exam, Final Exam, Unit Test

    private Long studentId;
    private String studentName;
    private String rollNumber;
    private String className;
    private String academicYear;

    private String subject;
    private Double marksObtained;
    private Double maxMarks;
    private Double percentage;
    private String grade;
    private String status = "Passed"; // Passed, Failed
    private String remarks;

    private LocalDateTime createdAt = LocalDateTime.now();
}
