package com.school.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "homework")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Homework {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    private String subject;
    private String className;
    private String teacherName;
    private String assignedDate;
    private String dueDate;
    private String status = "Active"; // Active, Completed, Submitted

    private LocalDateTime createdAt = LocalDateTime.now();
}
