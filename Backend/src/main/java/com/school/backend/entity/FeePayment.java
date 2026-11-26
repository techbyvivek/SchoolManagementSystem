package com.school.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "fee_payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FeePayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String receiptNumber;

    private Long studentId;
    private String studentName;
    private String className;
    private String feeType;
    private Double amountPaid;
    private String paymentMode; // Cash, Online / UPI, Cheque, Card, Net Banking
    private String paymentDate;
    private String status = "Paid";
    private String transactionId;

    private LocalDateTime createdAt = LocalDateTime.now();
}
