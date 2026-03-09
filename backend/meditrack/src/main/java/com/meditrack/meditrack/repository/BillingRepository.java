package com.meditrack.meditrack.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.meditrack.meditrack.entity.Billing;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BillingRepository extends JpaRepository<Billing, Integer> {

    // Get billing records by appointment ID
    List<Billing> findByAppointmentId(int appointmentId);

    // Optional: get billing records by payment status
    List<Billing> findByPaymentStatusContainingIgnoreCase(String paymentStatus);
}