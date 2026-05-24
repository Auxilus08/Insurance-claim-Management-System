package com.insurance.payment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insurance.payment.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

}