package com.school.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "book_issues")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookIssue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long bookId;
    private String bookTitle;
    private String isbn;

    private String borrowerType; // Student, Teacher
    private String borrowerId; // Admission No or Employee ID
    private String borrowerName;

    private String issueDate;
    private String dueDate;
    private String returnDate;

    private String status = "Issued"; // Issued, Returned, Overdue
    private Double fineAmount = 0.0;

    private LocalDateTime createdAt = LocalDateTime.now();
}
