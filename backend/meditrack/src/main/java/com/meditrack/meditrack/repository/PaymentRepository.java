package com.meditrack.meditrack.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.meditrack.meditrack.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {
}