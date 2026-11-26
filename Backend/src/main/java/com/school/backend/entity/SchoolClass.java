package com.school.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "classes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SchoolClass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String className; // e.g. "10-A"

    private String grade; // e.g. "10"
    private String section; // e.g. "A"
    private String classTeacher; // Teacher name
    private String roomNumber;
    private Integer capacity = 40;
    private Integer studentCount = 0;
    private String status = "active";

    private LocalDateTime createdAt = LocalDateTime.now();
}
