package com.school.backend.repository;

import com.school.backend.entity.FeePayment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface FeePaymentRepository extends JpaRepository<FeePayment, Long> {
    Optional<FeePayment> findByReceiptNumber(String receiptNumber);
    List<FeePayment> findByStudentId(Long studentId);
}
