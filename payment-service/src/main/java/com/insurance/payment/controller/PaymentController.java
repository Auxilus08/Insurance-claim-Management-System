package com.insurance.payment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.insurance.payment.entity.Payment;
import com.insurance.payment.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService service;

    @PostMapping
    public Payment addPayment(@RequestBody Payment payment) {
        return service.savePayment(payment);
    }

    @GetMapping
    public List<Payment> getPayments() {
        return service.getPayments();
    }
}