package com.school.backend.controller;

import com.school.backend.entity.Fee;
import com.school.backend.entity.FeePayment;
import com.school.backend.service.FeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fees")
@CrossOrigin(origins = "*")
public class FeeController {

    private final FeeService feeService;

    public FeeController(FeeService feeService) {
        this.feeService = feeService;
    }

    @PostMapping
    public Fee createFee(@RequestBody Fee fee) {
        return feeService.createFee(fee);
    }

    @GetMapping
    public List<Fee> getAllFees() {
        return feeService.getAllFees();
    }

    @GetMapping("/student/{studentId}")
    public List<Fee> getFeesByStudent(@PathVariable Long studentId) {
        return feeService.getFeesByStudent(studentId);
    }

    @PostMapping("/pay")
    public FeePayment recordPayment(@RequestBody FeePayment payment) {
        return feeService.recordPayment(payment);
    }

    @GetMapping("/payments")
    public List<FeePayment> getAllPayments() {
        return feeService.getAllPayments();
    }

    @GetMapping("/payments/student/{studentId}")
    public List<FeePayment> getPaymentsByStudent(@PathVariable Long studentId) {
        return feeService.getPaymentsByStudent(studentId);
    }
}
