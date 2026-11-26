package com.school.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "subjects")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String subjectName; // e.g. "Mathematics"

    @Column(unique = true)
    private String subjectCode; // e.g. "MATH101"

    private String className; // e.g. "10-A"
    private String teacherName;
    private String type = "Theory"; // Theory, Practical
    private Integer totalMarks = 100;
    private Integer passingMarks = 33;

    private LocalDateTime createdAt = LocalDateTime.now();
}
