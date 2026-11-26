package com.school.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "books")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String author;

    @Column(unique = true)
    private String isbn;

    private String category; // Science, Mathematics, Literature, History, Computer Science
    private String edition;
    private Integer copiesTotal = 5;
    private Integer copiesAvailable = 5;
    private String shelfLocation;
    private String status = "Available"; // Available, Out of Stock

    private LocalDateTime createdAt = LocalDateTime.now();
}
