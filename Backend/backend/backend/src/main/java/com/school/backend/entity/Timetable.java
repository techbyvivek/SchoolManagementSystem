package com.school.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "timetable")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Timetable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String className; // e.g. "10-A"

    @Column(nullable = false)
    private String dayOfWeek; // Monday, Tuesday, Wednesday, Thursday, Friday, Saturday

    private Integer periodNumber;
    private String startTime; // e.g. "09:00 AM"
    private String endTime;   // e.g. "09:45 AM"
    private String subject;
    private String teacherName;
    private String roomNumber;

    private LocalDateTime createdAt = LocalDateTime.now();
}
