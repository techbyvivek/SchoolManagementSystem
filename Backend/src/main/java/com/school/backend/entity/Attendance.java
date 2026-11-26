package com.school.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "attendance")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String date; // YYYY-MM-DD

    @Column(nullable = false)
    private String className;

    private Long studentId;
    private String studentName;
    private String rollNumber;

    @Column(nullable = false)
    private String status; // Present, Absent, Late, Half-Day

    private String remarks;
    private String markedBy;

    private LocalDateTime createdAt = LocalDateTime.now();
}
