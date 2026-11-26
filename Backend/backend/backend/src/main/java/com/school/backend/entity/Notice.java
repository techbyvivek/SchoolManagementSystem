package com.school.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Notice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 3000, nullable = false)
    private String content;

    private String category = "General"; // Academic, Event, Holiday, General, Urgent
    private String targetAudience = "All"; // All, Students, Teachers, Parents, Staff
    private String publishDate;
    private String expiryDate;
    private String postedBy = "Admin";
    private String status = "Published"; // Published, Draft, Archived

    private LocalDateTime createdAt = LocalDateTime.now();
}
