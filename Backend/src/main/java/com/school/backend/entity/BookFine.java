package com.school.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "book_fines")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookFine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long issueId;
    private String borrowerId;
    private String borrowerName;
    private Double amount;
    private String reason; // Late Return, Damaged Book, Lost Book
    private String status = "Unpaid"; // Paid, Unpaid
    private String paidDate;

    private LocalDateTime createdAt = LocalDateTime.now();
}
