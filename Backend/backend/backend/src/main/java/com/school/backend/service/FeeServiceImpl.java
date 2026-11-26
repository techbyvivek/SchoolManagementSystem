package com.school.backend.service;

import com.school.backend.entity.Fee;
import com.school.backend.entity.FeePayment;
import com.school.backend.repository.FeePaymentRepository;
import com.school.backend.repository.FeeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class FeeServiceImpl implements FeeService {

    private final FeeRepository feeRepository;
    private final FeePaymentRepository feePaymentRepository;

    public FeeServiceImpl(FeeRepository feeRepository, FeePaymentRepository feePaymentRepository) {
        this.feeRepository = feeRepository;
        this.feePaymentRepository = feePaymentRepository;
    }

    @Override
    public Fee createFee(Fee fee) {
        if (fee.getBalance() == null) {
            double total = fee.getTotalAmount() != null ? fee.getTotalAmount() : 0.0;
            double paid = fee.getPaidAmount() != null ? fee.getPaidAmount() : 0.0;
            fee.setBalance(Math.max(0, total - paid));
        }
        return feeRepository.save(fee);
    }

    @Override
    public List<Fee> getAllFees() {
        return feeRepository.findAll();
    }

    @Override
    public List<Fee> getFeesByStudent(Long studentId) {
        return feeRepository.findByStudentId(studentId);
    }

    @Override
    public FeePayment recordPayment(FeePayment payment) {
        if (payment.getReceiptNumber() == null || payment.getReceiptNumber().isEmpty()) {
            payment.setReceiptNumber("REC-" + System.currentTimeMillis());
        }
        if (payment.getPaymentDate() == null || payment.getPaymentDate().isEmpty()) {
            payment.setPaymentDate(LocalDate.now().toString());
        }
        return feePaymentRepository.save(payment);
    }

    @Override
    public List<FeePayment> getAllPayments() {
        return feePaymentRepository.findAll();
    }

    @Override
    public List<FeePayment> getPaymentsByStudent(Long studentId) {
        return feePaymentRepository.findByStudentId(studentId);
    }
}
