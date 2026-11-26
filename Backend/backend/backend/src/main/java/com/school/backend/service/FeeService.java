package com.school.backend.service;

import com.school.backend.entity.Fee;
import com.school.backend.entity.FeePayment;
import java.util.List;

public interface FeeService {
    Fee createFee(Fee fee);
    List<Fee> getAllFees();
    List<Fee> getFeesByStudent(Long studentId);
    FeePayment recordPayment(FeePayment payment);
    List<FeePayment> getAllPayments();
    List<FeePayment> getPaymentsByStudent(Long studentId);
}
