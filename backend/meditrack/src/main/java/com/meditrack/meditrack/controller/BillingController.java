package com.meditrack.meditrack.controller;

import com.meditrack.meditrack.entity.Billing;
import com.meditrack.meditrack.repository.BillingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/billing")
public class BillingController {

    @Autowired
    private BillingRepository billingRepository;

    // Get all billing records
    @GetMapping
    public List<Billing> getAllBilling() {
        return billingRepository.findAll();
    }

    // Get billing by ID
    @GetMapping("/{id}")
    public Billing getBillingById(@PathVariable Integer id) {
        return billingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Billing record not found with id " + id));
    }

    // Get billing records by appointment ID
    @GetMapping("/appointment")
    public List<Billing> getBillingByAppointmentId(@RequestParam Integer appointmentId) {
        return billingRepository.findByAppointmentId(appointmentId);
    }

    // Add a new billing record (track createdBy)
    @PostMapping
    public Billing addBilling(@RequestBody Billing billing, @RequestParam String createdBy) {
        billing.setCreatedBy(createdBy);
        return billingRepository.save(billing);
    }

    // Update a billing record (track updatedBy)
    @PutMapping("/{id}")
    public Billing updateBilling(@PathVariable Integer id,
                                 @RequestBody Billing billingDetails,
                                 @RequestParam String updatedBy) {
        Billing billing = billingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Billing record not found with id " + id));

        billing.setAppointmentId(billingDetails.getAppointmentId());
        billing.setAmount(billingDetails.getAmount());
        billing.setPaymentStatus(billingDetails.getPaymentStatus());
        billing.setUpdatedBy(updatedBy);

        return billingRepository.save(billing);
    }

    // Soft delete a billing record (track deletedBy)
    @DeleteMapping("/{id}")
    public String deleteBilling(@PathVariable Integer id,
                                @RequestParam String deletedBy) {
        Billing billing = billingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Billing record not found with id " + id));

        billing.setDeletedBy(deletedBy);
        billingRepository.save(billing); // save deletedBy info
        // Optionally: actually delete after saving
        // billingRepository.deleteById(id);

        return "Billing record marked as deleted by " + deletedBy;
    }
}
